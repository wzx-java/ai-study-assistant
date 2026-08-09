package com.wzx.aistudy.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;


@Data
public class LoginDTO {


    @Schema(
            description = "登录用户名",
            example = "admin"
    )
    @NotBlank(message = "用户名不能为空")
    private String username;



    @Schema(
            description = "登录密码",
            example = "123456"
    )
    @NotBlank(message = "密码不能为空")
    private String password;


}