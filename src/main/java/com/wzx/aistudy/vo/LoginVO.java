package com.wzx.aistudy.vo;


import io.swagger.v3.oas.annotations.media.Schema;


public class LoginVO {


    @Schema(
            description = "JWT认证Token",
            example = "eyJhbGciOiJIUzI1NiJ9.xxx"
    )
    private String token;



    @Schema(
            description = "用户ID",
            example = "7"
    )
    private Long userId;



    @Schema(
            description = "用户名",
            example = "test"
    )
    private String username;



    public LoginVO(
            String token,
            Long userId,
            String username
    ) {

        this.token = token;

        this.userId = userId;

        this.username = username;

    }



    public String getToken() {

        return token;

    }



    public Long getUserId() {

        return userId;

    }



    public String getUsername() {

        return username;

    }

}