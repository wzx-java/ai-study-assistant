package com.wzx.aistudy.utils;


import com.wzx.aistudy.constant.ErrorCode;
import com.wzx.aistudy.exception.BusinessException;


public class PermissionUtils {


    public static void checkOwner(
            Long resourceUserId,
            String message) {


        Long currentUserId =
                UserContext.getUserId();


        if (!resourceUserId.equals(currentUserId)) {


            throw new BusinessException(
                    ErrorCode.FORBIDDEN,
                    message
            );

        }

    }

}