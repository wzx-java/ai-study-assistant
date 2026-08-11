package com.wzx.aistudy.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;


@Data
@Schema(
        description = "学习任务返回对象"
)
public class StudyTaskVO {


    @Schema(
            description = "任务ID",
            example = "16"
    )
    private Long id;



    @Schema(
            description = "任务标题",
            example = "学习Spring Boot"
    )
    private String title;



    @Schema(
            description = "任务描述",
            example = "掌握Spring Boot核心开发"
    )
    private String description;



    @Schema(
            description = "任务截止日期",
            example = "2026-08-20"
    )
    private LocalDate deadline;



    @Schema(
            description = "任务状态：1未完成，2已完成",
            example = "1"
    )
    private Integer status;


}