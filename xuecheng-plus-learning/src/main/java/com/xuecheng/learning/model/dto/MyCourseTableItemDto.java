package com.xuecheng.learning.model.dto;

import com.xuecheng.learning.model.XcCourseTables;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/19
 */
@Data
public class MyCourseTableItemDto  extends XcCourseTables {

    /**
     * 最近学习时间
     */
    private LocalDateTime learnDate;

    /**
     * 学习时长
     */
    private Long learnLength;

    /**
     * 章节id
     */
    private Long teachplanId;

    /**
     * 章节名称
     */
    private String teachplanName;
}
