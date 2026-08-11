package com.wzx.aistudy.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;


@Data
@Schema(
        description = "学习计划返回对象"
)
public class StudyPlanVO {



    @Schema(
            description = "学习计划ID",
            example = "13"
    )
    private Long id;



    @Schema(
            description = "学习计划标题",
            example = "Java后端学习计划"
    )
    private String title;



    @Schema(
            description = "学习计划描述",
            example = "学习SpringBoot和MySQL"
    )
    private String description;



    @Schema(
            description = "开始日期",
            example = "2026-08-11"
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