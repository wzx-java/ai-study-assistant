package com.wzx.aistudy.ai.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Data
@Schema(
        description = "AI生成任务返回对象"
)
public class AiTaskVO {


    @Schema(
            description = "任务标题",
            example = "学习Spring Boot"
    )
    @NotBlank(message = "任务标题不能为空")
    private String title;



    @Schema(
            description = "任务描述",
            example = "掌握Spring Boot核心开发"
    )
    @NotBlank(message = "任务描述不能为空")
    private String description;



    @Schema(
            description = "任务截止日期",
            example = "2026-08-20"
    )
    @NotNull(message = "任务截止日期不能为空")
    private LocalDate deadline;


}