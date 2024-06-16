package com.xuecheng.media.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author LiBoxing
 * @since 2024-06-02
 */
@Getter
@Setter
@TableName("mq_message")
public class MqMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 消息id
     */
    @TableId("id")
    private String id;

    /**
     * 消息类型代码
     */
    @TableField("message_type")
    private String messageType;

    /**
     * 关联业务信息
     */
    @TableField("business_key1")
    private String businessKey1;

    /**
     * 关联业务信息
     */
    @TableField("business_key2")
    private String businessKey2;

    /**
     * 关联业务信息
     */
    @TableField("business_key3")
    private String businessKey3;

    /**
     * 消息队列主机
     */
    @TableField("mq_host")
    private String mqHost;

    /**
     * 消息队列端口
     */
    @TableField("mq_port")
    private Integer mqPort;

    /**
     * 消息队列虚拟主机
     */
    @TableField("mq_virtualhost")
    private String mqVirtualhost;

    /**
     * 队列名称
     */
    @TableField("mq_queue")
    private String mqQueue;

    /**
     * 通知次数
     */
    @TableField("inform_num")
    private Integer informNum;

    /**
     * 处理状态，0:初始，1:成功
     */
    @TableField("state")
    private String state;

    /**
     * 回复失败时间
     */
    @TableField("returnfailure_date")
    private LocalDateTime returnfailureDate;

    /**
     * 回复成功时间
     */
    @TableField("returnsuccess_date")
    private LocalDateTime returnsuccessDate;

    /**
     * 回复失败内容
     */
    @TableField("returnfailure_msg")
    private String returnfailureMsg;

    /**
     * 最近通知时间
     */
    @TableField("inform_date")
    private LocalDateTime informDate;

    /**
     * 阶段1处理状态, 0:初始，1:成功
     */
    @TableField("stage_state1")
    private String stageState1;

    /**
     * 阶段2处理状态, 0:初始，1:成功
     */
    @TableField("stage_state2")
    private String stageState2;

    /**
     * 阶段3处理状态, 0:初始，1:成功
     */
    @TableField("stage_state3")
    private String stageState3;

    /**
     * 阶段4处理状态, 0:初始，1:成功
     */
    @TableField("stage_state4")
    private String stageState4;


}
