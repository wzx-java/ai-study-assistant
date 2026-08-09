package com.wzx.aistudy.exception;

import com.wzx.aistudy.constant.ErrorCode;


/**
 * AI模块异常
 */
public class AiException extends BusinessException {


    public AiException(String message) {

        super(
                ErrorCode.AI_ERROR,
                message
        );

    }


    /**
     * AI模块异常，保留底层异常原因
     */
    public AiException(
            String message,
            Throwable cause) {

        super(
                ErrorCode.AI_ERROR,
                message
        );

        initCause(cause);

    }

}