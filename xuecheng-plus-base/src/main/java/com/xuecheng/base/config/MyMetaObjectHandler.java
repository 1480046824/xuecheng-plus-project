package com.xuecheng.base.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @CLassName :   MyMetaObjectHandler
 * @description : mp自动填充处理类
 * @Date :  2024/6/1 18:58
 * @Created BxSmecta
 */
@Component
public class MyMetaObjectHandler implements MetaObjectHandler{
    @Override
    public void insertFill(MetaObject metaObject) {
        this.setFieldValByName("createDate", LocalDateTime.now(),metaObject);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        this.setFieldValByName("changeDate", LocalDateTime.now(),metaObject);
    }
}
