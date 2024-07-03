package com.xuecheng.content.service;

import com.xuecheng.content.model.CoursePublish;
import com.xuecheng.content.model.CoursePublishPre;
import com.xuecheng.content.model.dto.CoursePreviewDto;

import java.io.File;
import java.util.List;

public interface CoursePublishService {
    /**
    *  获取课程预览信息
    * @param courseId
    * @return com.xuecheng.content.model.dto.CoursePreviewDto
    */
    CoursePreviewDto getCoursePreviewInfo(Long courseId);

    /**
    * 课程审核
    * @param companyId 机构id
	* @param courseId 课程id
    * @return boolean
    */
    boolean commitAudit(Long companyId, Long courseId);

    /**
    * 课程发布
    * @param companyId 机构id
	* @param courseId 课程id
    * @return boolean
    */
    boolean publish(Long companyId, Long courseId);

    /**
    *查询课程预发布信息
    * @param shardIndex 执行器序号
	* @param shardTotal 执行器总数
	* @param pageSize 分页条数
    * @param auditStatus 审核状态
    * @return java.util.List<com.xuecheng.content.model.CoursePublishPre>
    */
    List<CoursePublishPre> getCoursePhulishPreList(int shardIndex, int shardTotal, int pageSize,String auditStatus);

    /**
     * @description 课程静态化
     * @param courseId  课程id
     * @return File 静态化文件
     * @author Mr.M
     * @date 2022/9/23 16:59
     */
    public File generateCourseHtml(Long courseId);
    /**
     * @description 上传课程静态化页面
     * @param file  静态化文件
     * @return void
     * @author Mr.M
     * @date 2022/9/23 16:59
     */
    public void  uploadCourseHtml(Long courseId, File file);

    /**
     * 根据课程 id查询课程发布信息
     * @param courseId
     * @return
     */
    public CoursePublish getCoursePublish(Long courseId);
}
