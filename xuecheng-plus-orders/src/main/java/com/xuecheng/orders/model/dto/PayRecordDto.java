package com.xuecheng.orders.model.dto;

import com.xuecheng.orders.model.XcPayRecord;
import lombok.Data;
import lombok.ToString;

/**
 * <p>
 *支付记录dto
 * </P>
 *
 * @author BxSmecta
 * @since 2024/7/21
 */
@Data
@ToString
public class PayRecordDto extends XcPayRecord {

    //二维码
    private String qrcode;

}
