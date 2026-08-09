package com.wzx.aistudy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;


@Data
public class StudyPlanUpdateDTO {


    @Schema(
            description = "学习计划标题",
            example = "学习SpringBoot进阶"
    )
    @NotBlank(message = "计划标题不能为空")
    private String title;



    @Schema(
            description = "计划描述",
            example = "完成SpringBoot源码学习"
    )
    private String description;



    @Schema(
            description = "开始日期",
            example = "2026-08-10"
    )
    private LocalDate startDate;



    @Schema(
            description = "结束日期",
            example = "2026-09-10"
    )
    private LocalDate endDate;



    @Schema(
            description = "计划状态：1进行中，2已完成，3已取消",
            example = "1"
    )
    private Integer status;

}