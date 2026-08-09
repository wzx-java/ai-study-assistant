package com.wzx.aistudy.utils;


import com.wzx.aistudy.constant.ErrorCode;
import com.wzx.aistudy.exception.BusinessException;



public class UserContext {


    private static final ThreadLocal<Long> USER_HOLDER =
            new ThreadLocal<>();



    /**
     * 保存当前用户ID
     */
    public static void setUserId(Long userId){

        USER_HOLDER.set(userId);

    }



    /**
     * 获取当前用户ID
     */
    public static Long getUserId(){


        Long userId = USER_HOLDER.get();


        if(userId == null){

            throw new BusinessException(
                    ErrorCode.UNAUTHORIZED,
                    "用户未登录"
            );

        }


        return userId;

    }



    /**
     * 清理ThreadLocal
     */
    public static void remove(){

        USER_HOLDER.remove();

    }

}