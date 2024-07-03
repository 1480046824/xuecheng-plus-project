package com.xuecheng.search.model.dto;

import lombok.Data;
import lombok.ToString;

/**
 * <p>
 *搜索课程参数dtl
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/2
 */
@Data
@ToString
public class SearchCourseParamDto {
    //关键字
    private String keywords;

    //大分类
    private String mt;

    //小分类
    private String st;
    //难度等级
    private String grade;
}
