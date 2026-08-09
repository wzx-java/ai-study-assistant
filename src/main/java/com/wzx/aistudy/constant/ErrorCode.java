package com.wzx.aistudy.constant;


public class ErrorCode {


    /**
     * 成功
     */
    public static final Integer SUCCESS = 200;



    /**
     * 请求参数错误
     */
    public static final Integer PARAM_ERROR = 400;



    /**
     * 未登录
     */
    public static final Integer UNAUTHORIZED = 401;



    /**
     * 无权限
     */
    public static final Integer FORBIDDEN = 403;



    /**
     * 数据不存在
     */
    public static final Integer NOT_FOUND = 404;



    /**
     * 系统异常
     */
    public static final Integer SYSTEM_ERROR = 500;

    /**
     * AI服务异常
     */
    public static final Integer AI_ERROR = 5001;

}