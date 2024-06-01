package com.xuecheng.content.service;

import com.xuecheng.content.model.Teachplan;
import com.xuecheng.content.model.dto.SaveTeachplanDto;
import com.xuecheng.content.model.dto.TeachplanDto;

import java.util.List;

public interface TeachplanService {
    /**
     * @param courseId 课程id
     * @return java.util.List<com.xuecheng.content.model.dto.TeachplanDto>
     * @Description 查询课程计划树形结构
     */
    List<TeachplanDto> queryTreeNodes(Long courseId);

    /**
     * @param teachplanDto 课程计划dto类
     * @return void
     * @Description 课程计划创建或修改
     */
    void saveTeachplan(SaveTeachplanDto teachplanDto);

    /**
     * @param moveType 移动模式：上移、下移
     * @param id       课程计划id
     * @return void
     * @Description 课程计划排序变更
     */
    void moveTeachplan(String moveType, Long id);

    /**
    * @Description 删除课程计划
    * @param id  课程计划id
    * @return void
    */
    void removeTeachplan(Long id);

    /**
    * @Description 查询课程计划
    * @param  teachplanMediaId 课程计划绑定媒资id
    * @return com.xuecheng.content.model.Teachplan
    */
    Teachplan getTeachplan(Long teachplanMediaId);
}
