package com.wzx.aistudy.ai.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


/**
 * AI对话请求参数
 */
@Data
public class AiChatDTO {


    @Schema(
            description = "用户输入内容",
            example = "帮我制定一个30天Java后端学习计划"
    )
    @NotBlank(message = "提问内容不能为空")
    private String prompt;


}