package com.wzx.aistudy.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;



import java.time.LocalDate;

@Data
public class StudyPlanDTO {


    @Schema(
            description = "学习计划标题",
            example = "学习SpringBoot"
    )
    @NotBlank(message = "计划标题不能为空")
    private String title;



    @Schema(
            description = "计划描述",
            example = "完成SpringBoot企业项目开发"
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


}