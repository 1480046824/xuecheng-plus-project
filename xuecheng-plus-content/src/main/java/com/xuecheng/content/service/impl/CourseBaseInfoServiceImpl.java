package com.xuecheng.content.service.impl;

import com.xuecheng.base.exception.CommonError;
import com.xuecheng.base.exception.XueChengPlusException;
import com.xuecheng.base.model.PageParams;
import com.xuecheng.base.model.PageResult;
import com.xuecheng.content.mapper.*;
import com.xuecheng.content.model.CourseAudit;
import com.xuecheng.content.model.CourseBase;
import com.xuecheng.content.model.CourseCategory;
import com.xuecheng.content.model.CourseMarket;
import com.xuecheng.content.model.dto.AddCourseDto;
import com.xuecheng.content.model.dto.CourseBaseInfoDto;
import com.xuecheng.content.model.dto.EditCourseDto;
import com.xuecheng.content.model.dto.QueryCourseParamsDto;
import com.xuecheng.content.service.CourseBaseInfoService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * @CLassName :   CourseBaseInfoServiceImpl
 * @description :
 * @Date :  2024/5/19 20:20
 * @Created BxSmecta
 */
@Service
@Transactional
public class CourseBaseInfoServiceImpl implements CourseBaseInfoService {
    @Autowired
    private CourseBaseInfoMapper courseBaseInfoMapper;
    @Autowired
    private CourseMarketMapper courseMarketMapper;
    @Autowired
    private CourseCategoryMapper courseCategoryMapper;
    @Autowired
    private CourseTeacherMapper courseTeacherMapper;
    @Autowired
    private TeachplanMapper teachplanMapper;
    @Autowired
    private CourseAuditMapper courseAuditMapper;

    @Override
    @Transactional(propagation = Propagation.NOT_SUPPORTED)//NOT_SUPPORTED:以非事务方式运行，如果当前存在事务，则把当前事务挂起
    public PageResult<CourseBase> getList(Long companyId, PageParams pageParams, QueryCourseParamsDto queryCourseParamsDto) {
        PageResult<CourseBase> pageResult = new PageResult<>();
        pageResult.setPage(pageParams.getPageNo());
        //构建分页请求参数
        Long currentPageNo = (pageParams.getPageNo() - 1) * pageParams.getPageSize();
        pageParams.setPageNo(currentPageNo);
        List<CourseBase> resultItems = courseBaseInfoMapper.selectList(companyId, pageParams, queryCourseParamsDto);
        return pageResult.setPageSize(pageParams.getPageSize())
                .setCounts(courseBaseInfoMapper.selectCount(companyId, queryCourseParamsDto))
                .setItems(resultItems);
    }

    @Override
    public CourseBaseInfoDto addCourseBaseInfo(Long companyId,AddCourseDto addCourseDto) {
        CourseBase courseBase = new CourseBase();
        CourseMarket courseMarket = new CourseMarket();
        BeanUtils.copyProperties(addCourseDto, courseBase);
        courseBase.setCompanyId(companyId); //设置机构id
        courseBase.setAuditStatus("202002"); //设置默认审核状态
        courseBase.setStatus("203001");//设置默认发布状态
        courseBase.setCreateDate(LocalDateTime.now()); //设置添加时间
        courseBaseInfoMapper.insertCourse(courseBase);
        //完善营销信息
        Long id = courseBase.getId(); //获取该课程信息的id与营销信息一一对应
        BeanUtils.copyProperties(addCourseDto, courseMarket);
        courseMarket.setId(id);
        BeanUtils.copyProperties(addCourseDto, courseMarket);
        //判断是否选择消费方法
        System.err.println(courseMarket);
        String charge = courseMarket.getCharge();
        if (StringUtils.isEmpty(charge)) {
            throw new RuntimeException("消费方式为空！");
        }
        if (charge.equals("201001")) {
            System.err.println(courseMarket);
            Float price = courseMarket.getPrice();
            if ((Objects.isNull(price)) || (price.floatValue() <= 0)) {
                XueChengPlusException.cast("消费方式为收费但价格不合法！");
            }
        }
        //查询该课程是否存在营销信息
        CourseMarket courseMarket1 = courseMarketMapper.selectById(courseMarket.getId());
        if (courseMarket1 == null) {
            int i1 = courseMarketMapper.insertCourseMarket(courseMarket);
        } else {
            BeanUtils.copyProperties(courseMarket, courseMarket1);
            courseMarket1.setId(courseMarket.getId());
            //更新
            int i2 = courseMarketMapper.updateById(courseMarket1);
        }
        return queryCourseInfo(id);
    }

    //返回的信息整合方法（分别插入数据后再一并返回）
    @Override
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public CourseBaseInfoDto queryCourseInfo(Long id) {
        CourseBase courseBase = courseBaseInfoMapper.selectById(id);
        CourseMarket courseMarket = courseMarketMapper.selectById(id);
        if (courseBase == null || courseMarket == null) {
            XueChengPlusException.cast(CommonError.OBJECT_NULL);
        }
        CourseBaseInfoDto courseBaseInfoDto = new CourseBaseInfoDto();
        BeanUtils.copyProperties(courseBase, courseBaseInfoDto);
        BeanUtils.copyProperties(courseMarket, courseBaseInfoDto);
        //根据分类id填充分类的名称
        CourseCategory courseCategory1 = courseCategoryMapper.selectById(courseBaseInfoDto.getSt());
        courseBaseInfoDto.setStName(courseCategory1.getName());
        CourseCategory courseCategory2 = courseCategoryMapper.selectById(courseBaseInfoDto.getMt());
        courseBaseInfoDto.setMtName(courseCategory2.getName());
        return courseBaseInfoDto;
    }

    @Override
    public void saveAuditStatus(Long courseId, String auditStatus, String errorMsg) {
        //记录课程审核记录
        CourseAudit courseAudit = new CourseAudit();
        courseAudit.setCourseId(courseId);
        courseAudit.setAuditDate(LocalDateTime.now());
        courseAudit.setAuditMind(errorMsg);
        courseAudit.setAuditStatus(auditStatus);
        courseAuditMapper.insert(courseAudit);
        //更新课程审核状态
        CourseBase courseBase = new CourseBase();
        courseBase.setId(courseId);
        courseBase.setAuditStatus(auditStatus);
        courseBaseInfoMapper.updateById(courseBase);
    }

    @Override
    public CourseBaseInfoDto editCourseBaseInfo(Long companyId, EditCourseDto editCourseDto) {
        //只能修改本机构的课程
        CourseBase courseBaseOrigins = courseBaseInfoMapper.selectById(editCourseDto.getId());
        if (courseBaseOrigins == null || !(companyId.equals(courseBaseOrigins.getCompanyId()))) {
            XueChengPlusException.cast("只能修改自己机构的课程");
        }
        CourseBase courseBaseNew = new CourseBase();
        CourseMarket courseMarketNew = new CourseMarket();
        BeanUtils.copyProperties(editCourseDto,courseBaseNew);
        BeanUtils.copyProperties(editCourseDto,courseMarketNew);
        //修改课程基础信息
        courseBaseInfoMapper.updateById(courseBaseNew);
        //修改课程营销信息
        courseMarketMapper.updateById(courseMarketNew);
        return queryCourseInfo(editCourseDto.getId());
    }

    @Override
    public void removeCourseBaseInfo(Long companyId, Long[] ids) {
        //只能删除自己机构的课程
        List<Long> courseIds = courseBaseInfoMapper.selectIdByCompanyId(companyId);
        if(!courseIds.containsAll(Arrays.asList(ids))){
            XueChengPlusException.cast("只能删除自己机构的课程");
        }
        //删除课程基本信息
        courseBaseInfoMapper.deleteByIds(ids);
        //删除课程营销信息
        courseMarketMapper.deleteByIds(ids);
        //删除课程计划
        teachplanMapper.deleteByCourseIds(ids);
        //删除课程教师信息
        courseTeacherMapper.deleteByCourseIds(ids);
    }
}
