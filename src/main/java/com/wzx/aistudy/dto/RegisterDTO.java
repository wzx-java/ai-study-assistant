package com.wzx.aistudy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
@Schema(
        description = "用户注册请求参数"
)
public class RegisterDTO {


    @Schema(
            description = "注册用户名",
            example = "test"
    )
    @NotBlank(message = "用户名不能为空")
    @Size(
            min = 4,
            max = 20,
            message = "用户名长度必须为4-20位"
    )
    private String username;



    @Schema(
            description = "注册密码",
            example = "123456"
    )
    @NotBlank(message = "密码不能为空")
    @Size(
            min = 6,
            max = 20,
            message = "密码长度必须为6-20位"
    )
    private String password;


}