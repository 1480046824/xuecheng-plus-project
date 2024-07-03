package com.xuecheng.content.model;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 *
 * </P>
 *
 * @author BxSmecta
 * @since 2024/6/22
 */
@Data
@TableName("course_audit")
public class CourseAudit {
    private Long id;
    private Long courseId;
    private String auditMind;
    private String auditStatus;
    private String auditPeople;
    private LocalDateTime auditDate;

}
