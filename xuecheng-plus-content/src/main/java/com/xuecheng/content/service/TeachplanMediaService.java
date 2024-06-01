package com.xuecheng.content.service;

import com.xuecheng.content.model.dto.BindTeachplanMediaDto;

public interface TeachplanMediaService {
    /**
    * @Description 课程计划与媒资信息绑定
    * @param bindTeachplanMediaDto 课程计划-媒资绑定DTO
    * @return void
    */
    void associationMedia(BindTeachplanMediaDto bindTeachplanMediaDto);
}
