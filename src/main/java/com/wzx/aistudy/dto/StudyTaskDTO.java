package com.wzx.aistudy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;


import java.time.LocalDate;

@Data
public class StudyTaskDTO {


    @Schema(
            description = "任务标题",
            example = "学习JWT认证"
    )
    @NotBlank(message = "任务标题不能为空")
    private String title;



    @Schema(
            description = "任务描述",
            example = "完成JWT登录认证模块"
    )
    private String description;



    @Schema(
            description = "所属学习计划ID",
            example = "1"
    )
    @NotNull(message = "所属学习计划不能为空")
    private Long planId;



    @Schema(
            description = "任务截止日期",
            example = "2026-09-01"
    )
    private LocalDate deadline;


}