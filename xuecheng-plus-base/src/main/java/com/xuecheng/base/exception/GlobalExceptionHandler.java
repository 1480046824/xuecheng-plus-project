package com.xuecheng.base.exception;

import com.xuecheng.base.model.RestResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @CLassName :   GlobalExceptionHandler
 * @description : 全局异常处理类
 * @Date :  2024/5/21 23:37
 * @Created BxSmecta
 */

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * 处理数据校验异常
     * @param e
     * @return
     */
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)//返回给前端的状态码
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public RestResponse<String> exception(MethodArgumentNotValidException e){
        BindingResult result = e.getBindingResult();
        // 获取校验结果，遍历获取捕获到的每个校验结果
        List<FieldError> fieldErrors = result.getFieldErrors();
        StringBuffer list =  new StringBuffer();
        for (FieldError fieldError : fieldErrors) {
            list.append(fieldError.getDefaultMessage()+";");
        }
        log.error("【数据校验异常】{}",e.getMessage(),e);
        return RestResponse.validfail(list.toString());
    }
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public RestResponse<String> exception(ConstraintViolationException e){
        Set<ConstraintViolation<?>> violations = e.getConstraintViolations();
        String message = violations.stream().map(ConstraintViolation::getMessage).collect(Collectors.joining(";"));
        log.error("【数据校验异常】{}",e.getMessage(),e);
        return RestResponse.validfail(message);
    }

    /**
     * 处理业务异常
     */
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(XueChengPlusException.class)
    public RestResponse<String> exception(XueChengPlusException e){
        log.error("【业务异常】{}",e.getErrMessage(),e);
        return RestResponse.validfail(e.getErrMessage());
    }

    /**
     * 未知异常处理
     * @param e
     * @return
     */
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public RestResponse<String>  exception(RuntimeException e){
        log.error("【系统异常】{}",e.getMessage(),e);
        if (e.getMessage().equals("不允许访问")){
            return RestResponse.validfail("你没有执行该功能的权限!");
        }
        return RestResponse.validfail(CommonError.UNKOWN_ERROR.getErrMessage());
    }
}
