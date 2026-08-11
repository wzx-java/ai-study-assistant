package com.wzx.aistudy.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


@Data
@Schema(
        description = "用户个人信息返回对象"
)
public class UserInfoVO {



    @Schema(
            description = "用户ID",
            example = "7"
    )
    private Long id;



    @Schema(
            description = "用户名",
            example = "test"
    )
    private String username;



    @Schema(
            description = "用户昵称",
            example = "测试用户"
    )
    private String nickname;



    @Schema(
            description = "邮箱地址",
            example = "test@example.com"
    )
    private String email;



    @Schema(
            description = "头像地址",
            example = "https://example.com/avatar.png"
    )
    private String avatar;


}