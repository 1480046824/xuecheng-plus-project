package com.xuecheng.auth.util;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.DataSourceConfig;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;

import java.util.*;

/**
 * @CLassName :   CodeGenerator
 * @description : mp代码生成器
 * @Date :  2024/6/2 1:21
 * @Created BxSmecta
 */
public class CodeGenerator  {
    public static void main(String[] args) {
        // dataSourceConfig数据源
        String password = "021028bx";
        String username = "root";
        String url = "jdbc:mysql://localhost:3306/xcplus_users?useUnicode=true&characterEncoding=utf-8&serverTimezone=UTC&zeroDateTimeBehavior=convertToNull";
        DataSourceConfig.Builder dataSourceConfig = new DataSourceConfig.Builder(url, username, password);
        //String finalProjectPath = System.getProperty("user.dir"); //当前项目根目录
        String finalProjectPath = Objects.requireNonNull(CodeGenerator.class.getClassLoader().getResource(""))
                .getPath().replace("/target/classes/", "");
        List<String> tableList = new ArrayList<>();
//        tableList.add("user");// 生成全部table注释add掉就好

        FastAutoGenerator.create(dataSourceConfig)
                // 全局代码配置类
                .globalConfig(builder -> {
                    builder.author("LiBoxing") // 设置作者
//          .enableSwagger() // 开启 swagger 模式
                            .fileOverride() // 覆盖已生成文件
                            .disableOpenDir() //禁止打开输出目录
                            .outputDir(finalProjectPath + "/src/main/java"); // 指定输出目录
                })
                // 包配置
                .packageConfig(builder -> {
                    builder.parent("com.xuecheng.auth") // 设置父包名
                            .entity("model") //设置entity包名
                            .controller("controller")
                            .mapper("mapper")
                            .service("service")
                            .serviceImpl("service.impl")
                            .other("other")
                            .pathInfo(Collections.singletonMap(OutputFile.xml, finalProjectPath + "/src/main/resources/mapper")); // 设置mapperXml生成路径

                })
                // 策略配置
                .strategyConfig(builder -> {

                    if (!CollectionUtils.isEmpty(tableList)) {
                        builder.addInclude(tableList);
                    }

//                    builder.addTablePrefix("wms_");// 设置过滤表前缀

                    builder.entityBuilder() // entity配置
                            .enableRemoveIsPrefix()
                            .enableTableFieldAnnotation()
                            .enableLombok();

                    builder.controllerBuilder() // controller配置
                            .enableRestStyle();

                    builder.serviceBuilder() // service配置
                            .formatServiceFileName("%sService")
                            .formatServiceImplFileName("%sServiceImpl")
                            .fileOverride();

                    builder.mapperBuilder() // mapper配置
                            .enableBaseResultMap()
                            .enableMapperAnnotation()
                            .formatMapperFileName("%sMapper")
                            .formatXmlFileName("%sMapper")
                            .enableBaseColumnList();
                    if (Boolean.FALSE) {//Boolean.TRUE确定覆盖之前的策略配置；Boolean.FALSE不覆盖之前的策略配置
                        builder.entityBuilder()// entity配置
                                .enableLombok()
                                .fileOverride();
                        builder.controllerBuilder() // controller配置
                                .fileOverride();
                        builder.serviceBuilder() // service配置
                                .fileOverride();
                        builder.mapperBuilder() // mapper配置
                                .fileOverride();
                    }
                })
                // 自定义模版引擎
                .injectionConfig(consumer -> {
                    Map<String, String> customFile = new HashMap<>();
                    // DTO
//        customFile.put("DTO.java", "/templates/entityDTO.java.ftl"); //自定义模版引擎
                    consumer.customFile(customFile);
                })
                // 选择模板引擎
                .templateEngine(new VelocityTemplateEngine())
                .templateConfig(builder -> builder.controller(""))//设置不生成controller
                // 执行
                .execute();
    }
}
