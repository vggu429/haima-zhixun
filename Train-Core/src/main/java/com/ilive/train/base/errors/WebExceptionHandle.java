package com.ilive.train.base.errors;

import com.ilive.common.core.domain.OutVo;
import com.ilive.common.core.enums.ResultCode;
import com.ilive.common.core.exception.BizException;
import com.ilive.common.core.exception.WebException;
import com.ilive.common.core.utils.RequestUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.Iterator;
import java.util.stream.Collectors;

/**
 * Controller全局异常处理类
 */
@ControllerAdvice
@ResponseBody
public class WebExceptionHandle {

    private static Logger logger = LoggerFactory.getLogger(WebExceptionHandle.class);

    @Autowired
    private WebException webException;

    /**
     * 业务异常处理
     */
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(BizException.class)
    public OutVo handleBizException(BizException e) {
        logger.error("业务异常处理："+e.getMessage());
        return webException.packReturn(e.getResultCode(), e.getMessage());
    }

    /**
     * 400 - Bad Request
     */
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public OutVo handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        logger.error("参数解析失败" , e);
        return webException.packReturn(ResultCode.MSG_NOT_READABLE, e.getMessage());
    }

    /**
     * 405 - Method Not Allowed
     */
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public OutVo handleHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e) {
        logger.error("不支持当前请求方法" , e);
        return webException.packReturn(ResultCode.METHOD_NOT_SUPPORTED, e.getMessage());
    }

    /**
     * 415 - Unsupported Media Type
     */
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public OutVo handleHttpMediaTypeNotSupportedException(Exception e) {
        logger.error("不支持当前媒体类型" , e);
        return webException.packReturn(ResultCode.MEDIA_TYPE_NOT_SUPPORTED, e.getMessage());
    }

    /**
     * 处理Get请求中 使用@Valid 验证路径中请求实体校验失败后抛出的异常
     *
     * @param e
     * @return
     */
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(BindException.class)
    public OutVo handleBindException(BindException e) {
        String message = e.getBindingResult().getAllErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).collect(Collectors.joining());
        return webException.packReturn(ResultCode.PARAM_BIND_ERROR, message);
    }

    /**
     * 处理POST请求中 使用@Valid 验证路径中请求实体校验失败后抛出的异常
     *
     * @param e
     * @return
     */
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public OutVo handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getAllErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).collect(Collectors.joining());
        return webException.packReturn(ResultCode.PARAM_VALID_ERROR, message);
    }

    /**
     * 处理请求参数格式错误 @RequestParam上validate失败后抛出的异常是javax.validation.ConstraintViolationException
     */
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(ConstraintViolationException.class)
    public OutVo handleConstraintViolationException(ConstraintViolationException e) {
        e.printStackTrace();
        Iterator<ConstraintViolation<?>> it = e.getConstraintViolations().iterator();
        StringBuffer buffer = new StringBuffer("");
        while (it.hasNext()) {
            ConstraintViolation violation = it.next();
            buffer.append(violation.getMessage());
        }
        return webException.packReturn(ResultCode.PARAM_TYPE_ERROR, buffer.toString());
    }

    /**
     * 500 - Internal Server Error
     */
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(Exception.class)
    public OutVo handleException(Exception e) {
        logger.error(RequestUtil.getReqId() + "服务接口异常" , e.getLocalizedMessage());
        e.printStackTrace();
        return webException.packReturn(ResultCode.INTERNAL_SERVER_ERROR, e.getMessage());
    }

}
