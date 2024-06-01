package com.xuecheng.content.controller;

import com.xuecheng.base.model.RestResponse;
import com.xuecheng.content.model.Teachplan;
import com.xuecheng.content.model.dto.BindTeachplanMediaDto;
import com.xuecheng.content.model.dto.SaveTeachplanDto;
import com.xuecheng.content.model.dto.TeachplanDto;
import com.xuecheng.content.service.TeachplanMediaService;
import com.xuecheng.content.service.TeachplanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @CLassName :   TeachplanController
 * @description : 课程计划接口类
 * @Date :  2024/5/22 22:23
 * @Created BxSmecta
 */
@RestController
@RequestMapping("/teachplan")
public class TeachplanController {

    @Autowired
    private TeachplanService teachplanService;
    @Autowired
    private TeachplanMediaService teachplanMediaService;
    /**
     * @param courseId 课程id
     * @return com.xuecheng.base.model.RestResponse<java.util.List < com.xuecheng.content.model.dto.TeachplanDto>>
     * @Description 查询课程计划树形结构
     */
    @GetMapping("/{courseId}/tree-nodes")
    public RestResponse<List<TeachplanDto>> queryTreeNodes(@PathVariable Long courseId) {
        return RestResponse.success(teachplanService.queryTreeNodes(courseId));
    }

    /**
     * @param teachplanDto 课程计划dto类
     * @return com.xuecheng.base.model.RestResponse
     * @Description 课程计划创建或修改
     */
    @PostMapping
    public RestResponse saveTeachplan(@RequestBody SaveTeachplanDto teachplanDto) {
        teachplanService.saveTeachplan(teachplanDto);
        return RestResponse.success(null);
    }

    /**
    * @Description  课程计划排序变更
    * @param moveType 移动模式：上移、下移
	* @param id 课程计划id
    * @return com.xuecheng.base.model.RestResponse
    */
    @PostMapping("/{moveType}/{id}")
    public RestResponse moveTeachplan(@PathVariable String moveType, @PathVariable Long id) {
        teachplanService.moveTeachplan(moveType, id);
        return RestResponse.success(null);
    }

    /**
    * @Description 删除课程计划
    * @param id 课程计划id
    * @return com.xuecheng.base.model.RestResponse
    */
    @DeleteMapping("/{id}")
    public RestResponse removeTeachplan(@PathVariable Long id) {
        teachplanService.removeTeachplan(id);
        return RestResponse.success(null);
    }

    /**
    * @Description 课程计划与媒资信息绑定
    * @param bindTeachplanMediaDto
    * @return com.xuecheng.base.model.RestResponse
    */
    @PostMapping("/association/media")
    public RestResponse associationMedia(@RequestBody BindTeachplanMediaDto bindTeachplanMediaDto) {
        teachplanMediaService.associationMedia(bindTeachplanMediaDto);
        return RestResponse.success(null);
    }

    /**
    * @Description  查询课程计划
    * @param teachplanMediaId 课程计划绑定媒资id
    * @return com.xuecheng.base.model.RestResponse<com.xuecheng.content.model.Teachplan>
    */
    @GetMapping
    public RestResponse<Teachplan> queryTeachplan(Long teachplanMediaId){
        return RestResponse.success(teachplanService.getTeachplan(teachplanMediaId));
    }
}
