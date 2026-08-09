package com.wzx.aistudy.common;


import com.wzx.aistudy.constant.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> {


    private Integer code;


    private String message;


    private T data;


    private LocalDateTime timestamp;



    public static <T> Result<T> success(T data) {


        return new Result<>(
                ErrorCode.SUCCESS,
                "操作成功",
                data,
                LocalDateTime.now()
        );

    }



    public static <T> Result<T> error(
            Integer code,
            String message) {


        return new Result<>(
                code,
                message,
                null,
                LocalDateTime.now()
        );

    }

}