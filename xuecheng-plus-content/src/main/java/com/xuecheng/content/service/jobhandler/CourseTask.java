package com.xuecheng.content.service.jobhandler;

import com.xuecheng.base.exception.XueChengPlusException;
import com.xuecheng.base.feign.CourseModerationService;
import com.xuecheng.content.feignclient.SearchServiceClient;
import com.xuecheng.content.mapper.CoursePublishMapper;
import com.xuecheng.content.model.CourseIndex;
import com.xuecheng.content.model.CoursePublish;
import com.xuecheng.content.model.CoursePublishPre;
import com.xuecheng.content.service.CourseBaseInfoService;
import com.xuecheng.content.service.CoursePublishService;
import com.xuecheng.messagesdk.model.po.MqMessage;
import com.xuecheng.messagesdk.service.MessageProcessAbstract;
import com.xuecheng.messagesdk.service.MqMessageService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * <p>
 * 课程审核任务
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/18
 */
@Slf4j
@Component
@RefreshScope//开启动态刷新
public class CourseTask extends MessageProcessAbstract {

    @Autowired
    private CourseBaseInfoService courseBaseInfoService;
    @Autowired
    private CoursePublishService coursePublishService;
    @Autowired
    private CourseModerationService courseModerationService;
    @Autowired
    private MqMessageService mqMessageService;
    @Autowired
    private SearchServiceClient searchServiceClient;
    @Autowired
    private CoursePublishMapper coursePublishMapper;
    @Autowired
    private RedisTemplate<String,Object> redisTemplate;
    /**
     * 课程审核任务
     *
     * @param
     * @return void
     */
    @XxlJob("courseAuditJobHandler")
    public void courseAuditJobHandler() throws InterruptedException {
        // 分片参数
        int shardIndex = XxlJobHelper.getShardIndex();//执行器的序号，从0开始
        int shardTotal = XxlJobHelper.getShardTotal();//执行器总数
        //确定cpu的核心数
        int processors = Runtime.getRuntime().availableProcessors();
        //查询待审核视频
        List<CoursePublishPre> coursePhulishPreList = coursePublishService.getCoursePhulishPreList(shardIndex, shardTotal, processors, "202003");
        //多线程执行任务
        int size = coursePhulishPreList.size();
        log.debug("取到课程审核处理任务数:" + size);
        if (size == 0) {
            return;
        }
        ExecutorService executorService = Executors.newFixedThreadPool(size);
        CountDownLatch countDownLatch = new CountDownLatch(size);
        coursePhulishPreList.forEach(coursePublishPre -> {
            executorService.execute(() -> {
                try {
                    Long courseId = coursePublishPre.getId();
                    //保证幂等性
                    if ("202004".equals(coursePublishPre.getStatus())) {
                        return;
                    }
                    //审核课程
                    if (!"true".equals(courseModerationService.courseModeration(1L))) {
                        log.debug("课程自动审核失败,课程id:{}", courseId);
                        return;
                    }
                    //更新处理结果
                    courseBaseInfoService.saveAuditStatus(courseId, "202004", null);
                } finally {
                    //计算器减去1
                    countDownLatch.countDown();
                }


            });
        });
        //阻塞,指定最大限制的等待时间，阻塞最多等待一定的时间后就解除阻塞
        countDownLatch.await(30, TimeUnit.MINUTES);
    }

    /**
     * 课程发布任务
     *
     * @param
     * @return void
     */
    @XxlJob("CoursePublishJobHandler")
    public void coursePublishJobHandler() throws Exception {
        // 分片参数
        int shardIndex = XxlJobHelper.getShardIndex();//执行器的序号，从0开始
        int shardTotal = XxlJobHelper.getShardTotal();//执行器总数
        //确定cpu的核心数
        int processors = Runtime.getRuntime().availableProcessors();
        process(shardIndex, shardTotal, "course_publish", processors, 1800);
    }

    @Override
    public boolean execute(MqMessage mqMessage) {
        //获取消息相关的业务信息
        String businessKey1 = mqMessage.getBusinessKey1();
        long courseId = Integer.parseInt(businessKey1);
        //课程静态化上传到minio
        generateCourseHtml(mqMessage,courseId);
        //课程索引
        saveCourseIndex(mqMessage,courseId);
        //课程缓存
        saveCourseCache(mqMessage,courseId);
        return true;
    }
    //添加缓存
    private void saveCourseCache(MqMessage mqMessage, long courseId) {
        //做任务幂等性处理
        Long taskId = mqMessage.getId();
        if(mqMessageService.getStageThree(taskId) > 0){
            log.debug("课程缓存已写入，无需执行...");
            return;
        }
        //添加课程缓存
        redisTemplate.opsForValue().set("course_publish_"+courseId,coursePublishService.getCoursePublish(courseId));
        //完成本阶段的任务
        mqMessageService.completedStageThree(taskId);
    }

    //添加课程索引
    private void saveCourseIndex(MqMessage mqMessage, long courseId) {
        //做任务幂等性处理
        Long taskId = mqMessage.getId();
        if(mqMessageService.getStageTwo(taskId) > 0){
            log.debug("课程索引信息已写入，无需执行...");
            return;
        }
        //查询课程信息，调用搜索服务添加索引接口
        //从课程发布表查询课程信息
        CoursePublish coursePublish = coursePublishMapper.selectById(courseId);
        CourseIndex courseIndex = new CourseIndex();
        BeanUtils.copyProperties(coursePublish,courseIndex);
        //远程调用
        Boolean add = searchServiceClient.add(courseIndex).getResult();
        if(!add){
            XueChengPlusException.cast("远程调用搜索服务添加课程索引失败");
        }

        //完成本阶段的任务
        mqMessageService.completedStageTwo(taskId);
    }

    //生成课程静态化页面并上传至文件系统
    private void generateCourseHtml(MqMessage mqMessage, long courseId) {
        //做任务幂等性处理
        Long taskId = mqMessage.getId();
        if(mqMessageService.getStageOne(taskId) > 0){
            log.debug("课程静态化页已经处理完成，courseId: {}",courseId);
            return;
        }
        //开始进行课程静态化 生成html页面
        File file = coursePublishService.generateCourseHtml(courseId);
        if(file == null){
            XueChengPlusException.cast("生成的静态页面为空");
        }
        coursePublishService.uploadCourseHtml(courseId,file);
        //任务处理完成写任务状态为完成
        mqMessageService.completedStageOne(taskId);
    }
}
