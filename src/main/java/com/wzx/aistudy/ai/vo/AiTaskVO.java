package com.wzx.aistudy.ai.vo;


import lombok.Data;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
public class AiTaskVO {

    @NotBlank(message = "任务标题不能为空")
    private String title;

    @NotBlank(message = "任务描述不能为空")
    private String description;

    @NotNull(message = "任务截止日期不能为空")
    private LocalDate deadline;
}