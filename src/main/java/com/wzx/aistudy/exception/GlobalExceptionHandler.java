package com.wzx.aistudy.exception;


import com.wzx.aistudy.common.Result;
import com.wzx.aistudy.constant.ErrorCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;


@RestControllerAdvice
public class GlobalExceptionHandler {


    private static final Logger log =
            LoggerFactory.getLogger(
                    GlobalExceptionHandler.class
            );



    /**
     * 参数校验异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<String> handleValidationException(
            MethodArgumentNotValidException e) {


        String message =
                e.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .findFirst()
                        .map(error -> error.getDefaultMessage())
                        .orElse("参数校验失败");


        log.warn(
                "参数校验失败：{}",
                message
        );


        return Result.error(
                ErrorCode.PARAM_ERROR,
                message
        );

    }

    /**
     * AI服务异常
     */
    @ExceptionHandler(AiException.class)
    public Result<Void> handleAiException(
            AiException e) {


        log.warn(
                "AI异常：{}",
                e.getMessage()
        );


        return Result.error(
                ErrorCode.AI_ERROR,
                e.getMessage()
        );

    }

    /**
     * 业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(
            BusinessException e) {


        log.warn(
                "业务异常：{}",
                e.getMessage()
        );


        return Result.error(
                e.getCode(),
                e.getMessage()
        );

    }


    /**
     * 参数类型错误
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public Result<Void> handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException e) {


        log.warn(
                "参数类型错误：{}",
                e.getMessage()
        );


        return Result.error(
                ErrorCode.PARAM_ERROR,
                "参数类型错误"
        );

    }



    /**
     * JSON格式错误
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result<Void> handleHttpMessageNotReadableException(
            HttpMessageNotReadableException e) {


        log.warn(
                "请求参数格式错误：{}",
                e.getMessage()
        );


        return Result.error(
                ErrorCode.PARAM_ERROR,
                "请求参数格式错误"
        );

    }



    /**
     * 未知系统异常
     */
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(
            Exception e) {


        log.error(
                "系统异常",
                e
        );


        return Result.error(
                ErrorCode.SYSTEM_ERROR,
                "服务器内部错误"
        );

    }

}