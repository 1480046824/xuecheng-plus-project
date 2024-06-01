package com.xuecheng.base.exception;

import lombok.Data;

/**
 * @CLassName :   XueChengPlusException
 * @description :
 * @Date :  2024/5/20 21:58
 * @Created BxSmecta
 */
@Data
public class XueChengPlusException extends RuntimeException{
    private String errMessage;

    public XueChengPlusException() {
        super();
    }

    public XueChengPlusException(String errMessage) {
        super(errMessage);
        this.errMessage = errMessage;
    }

    public static void cast(CommonError commonError){
        throw new XueChengPlusException(commonError.getErrMessage());
    }

    public static void cast(String errMessage){
        throw new XueChengPlusException(errMessage);
    }
}
