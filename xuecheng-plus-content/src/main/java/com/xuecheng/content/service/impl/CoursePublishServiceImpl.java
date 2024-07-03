package com.xuecheng.content.service.impl;


import com.alibaba.fastjson.JSON;
import com.xuecheng.content.config.MultipartSupportConfig;
import com.xuecheng.base.exception.CommonError;
import com.xuecheng.base.exception.XueChengPlusException;
import com.xuecheng.content.feignclient.MediaServiceClient;
import com.xuecheng.content.mapper.CourseBaseInfoMapper;
import com.xuecheng.content.mapper.CourseMarketMapper;
import com.xuecheng.content.mapper.CoursePublishMapper;
import com.xuecheng.content.mapper.CoursePublishPreMapper;
import com.xuecheng.content.model.*;
import com.xuecheng.content.model.dto.CourseBaseInfoDto;
import com.xuecheng.content.model.dto.CoursePreviewDto;
import com.xuecheng.content.model.dto.TeachplanDto;
import com.xuecheng.content.service.CourseBaseInfoService;
import com.xuecheng.content.service.CoursePublishService;
import com.xuecheng.content.service.CourseTeacherService;
import com.xuecheng.content.service.TeachplanService;
import com.xuecheng.messagesdk.model.po.MqMessage;
import com.xuecheng.messagesdk.service.MqMessageService;
import freemarker.cache.ClassTemplateLoader;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/17
 */
@Service
@Slf4j
public class CoursePublishServiceImpl implements CoursePublishService {

    @Autowired
    private CourseBaseInfoMapper courseBaseInfoMapper;
    @Autowired
    private CourseMarketMapper courseMarketMapper;
    @Autowired
    private CourseBaseInfoService courseBaseInfoService;
    @Autowired
    private CourseTeacherService courseTeacherService;
    @Autowired
    private TeachplanService teachplanService;
    @Autowired
    private CoursePublishPreMapper coursePublishPreMapper;
    @Autowired
    private CoursePublishMapper coursePublishMapper;
    @Autowired
    private MqMessageService mqMessageService;
    @Autowired
    private MediaServiceClient mediaServiceClient;

    @Override
    public CoursePreviewDto getCoursePreviewInfo(Long courseId) {
        //查询课程基础信息和营销信息
        CourseBaseInfoDto courseBaseInfoDto = courseBaseInfoService.queryCourseInfo(courseId);
        //查询师资信息
        CourseTeacher courseTeacher = courseTeacherService.queryCourseTeacherByCourseId(courseId);
        //查询课程计划
        List<TeachplanDto> teachplanDtos = teachplanService.queryTreeNodes(courseId);
        return new CoursePreviewDto().setCourseBase(courseBaseInfoDto).setTeachplans(teachplanDtos).setCourseTeacher(courseTeacher);
    }

    @Override
    @Transactional
    public boolean commitAudit(Long companyId, Long courseId) {
        CourseBaseInfoDto courseBaseInfoDto = courseBaseInfoService.queryCourseInfo(courseId);
        if(courseBaseInfoDto == null){
            XueChengPlusException.cast("课程找不到");
        }
        //如果课程的审核状态为已提交则不允许提交
        if("202003".equals(courseBaseInfoDto.getAuditStatus())){
            XueChengPlusException.cast("课程已提交请等待审核");
        }
        //只允许提交本机构的课程
        if(courseBaseInfoDto.getCompanyId() == null || !courseBaseInfoDto.getCompanyId().equals(companyId)){
            XueChengPlusException.cast("只允许提交本机构的课程");
        }
        //课程的图片、计划信息没有填写也不允许提交
        String pic = courseBaseInfoDto.getPic();
        List<TeachplanDto> teachplanDtos = teachplanService.queryTreeNodes(courseId);
        if (StringUtils.isEmpty(pic) || CollectionUtils.isEmpty(teachplanDtos)) {
            XueChengPlusException.cast("请求上传课程图片和课程计划");
        }

        //查询预发布表，如果有记录则更新，没有则插入
        CoursePublishPre coursePublishPre = new CoursePublishPre();
        BeanUtils.copyProperties(courseBaseInfoDto,coursePublishPre);
        //设置机构id
        coursePublishPre.setCompanyId(companyId);
        //营销信息
        CourseMarket courseMarket = courseMarketMapper.selectById(courseId);
        //转json
        String courseMarketJson = JSON.toJSONString(courseMarket);
        coursePublishPre.setMarket(courseMarketJson);
        //课程计划转JSON
        String teachplanJson = JSON.toJSONString(teachplanDtos);
        coursePublishPre.setTeachplan(teachplanJson);
        //师资信息转Json
        courseTeacherService.queryCourseTeacherByCourseId(courseId);
        CoursePublishPre coursePublishPreObj = coursePublishPreMapper.selectById(courseId);
        if(coursePublishPreObj == null){
            //插入
            coursePublishPreMapper.insert(coursePublishPre);
        }else{
            //更新
            coursePublishPreMapper.updateById(coursePublishPre);
            //更新课程基本信息表的审核状态为已提交
            CourseBase courseBase = courseBaseInfoMapper.selectById(courseId);
            courseBase.setAuditStatus("202003");//审核状态为已提交
            courseBaseInfoMapper.updateById(courseBase);
        }
        return true;
    }
    @Transactional
    @Override
    public boolean publish(Long companyId, Long courseId) {
        CoursePublishPre coursePublishPre = coursePublishPreMapper.selectById(courseId);
        //课程必须审核通过
        if(coursePublishPre == null || !"202004".equals(coursePublishPre.getStatus())){
            XueChengPlusException.cast("课程必须审核通过才能发布");
        }//只能发布本机构的课程
        if(coursePublishPre.getCompanyId() == null || !coursePublishPre.getCompanyId().equals(companyId)){
            XueChengPlusException.cast("只能发布本机构的课程");
        }
        //添加课程发布信息
        CoursePublish coursePublish = new CoursePublish();
        BeanUtils.copyProperties(coursePublishPre,coursePublish);
        coursePublish.setStatus("203002");//设置状态为课程已发布
        coursePublishMapper.insert(coursePublish);
        //更新课程基础信息发布状态为已发布
        CourseBase courseBase = new CourseBase();
        courseBase.setId(courseId).setAuditStatus("203002");
        courseBaseInfoMapper.updateById(courseBase);
        //同步数据（redis、minio、es）
        saveCoursePublishMessage(courseId);
        //删除课程预发布表
        coursePublishPreMapper.deleteById(coursePublishPre);
        return false;
    }

    //保存消息表
    private void saveCoursePublishMessage(Long courseId) {
        MqMessage mqMessage = mqMessageService.addMessage("course_publish", String.valueOf(courseId), null, null);
        if(mqMessage==null){
            XueChengPlusException.cast(CommonError.UNKOWN_ERROR);
        }

    }

    @Override
    public List<CoursePublishPre> getCoursePhulishPreList(int shardIndex, int shardTotal, int pageSize, String auditStatus) {
        return coursePublishPreMapper.selectList(shardIndex,shardTotal,pageSize,auditStatus);
    }

    @Override
    public File generateCourseHtml(Long courseId) {
        //配置freemarker
        Configuration configuration = new Configuration(Configuration.getVersion());
        //最终的静态文件
        File htmlFile = null;
        try{
            //指定模板的目录
            configuration.setTemplateLoader(new ClassTemplateLoader(this.getClass().getClassLoader(), "/templates"));
            //指定编码
            configuration.setDefaultEncoding("utf-8");
            //得到模板
            Template template = configuration.getTemplate("course_template.ftl");
            //查询课程预览信息
            CoursePreviewDto coursePreviewInfo = getCoursePreviewInfo(courseId);
            HashMap<String, Object> map = new HashMap<>();
            map.put("model", coursePreviewInfo);
            //Template template 模板, Object model 数据
            String html = FreeMarkerTemplateUtils.processTemplateIntoString(template, map);
            //输入流
            InputStream inputStream = IOUtils.toInputStream(html, "utf-8");
            htmlFile = File.createTempFile("coursepublish", ".html");
            //输出文件
            FileOutputStream outputStream = new FileOutputStream(htmlFile);
            //使用流将html写入文件
            IOUtils.copy(inputStream, outputStream);
        }catch (Exception ex){
            log.error("页面静态化出现问题,课程id:{}", courseId, ex);
            ex.printStackTrace();
        }
        return htmlFile;
    }

    @Override
    public void uploadCourseHtml(Long courseId, File file) {
        try {
            //将file转成MultipartFile
            MultipartFile multipartFile = MultipartSupportConfig.getMultipartFile(file);
            //上传课程详情页面到minio
            mediaServiceClient.uploadFile(multipartFile,"course/" + courseId + ".html");
        } catch (IOException e) {
            log.error("远程调用走降级逻辑得到上传的结果为null,课程id:{}", courseId);
            XueChengPlusException.cast("上传静态文件过程中存在异常");
        }
    }

    @Override
    public CoursePublish getCoursePublish(Long courseId) {
        return coursePublishMapper.selectById(courseId);
    }
}
