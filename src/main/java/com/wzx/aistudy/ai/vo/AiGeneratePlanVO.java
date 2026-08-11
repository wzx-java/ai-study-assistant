package com.wzx.aistudy.ai.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Data
@Schema(
        description = "AI生成学习计划返回对象"
)
public class AiGeneratePlanVO {


    @Schema(
            description = "学习计划标题",
            example = "Java后端30天学习计划"
    )
    @NotBlank(message = "学习计划标题不能为空")
    private String title;



    @Schema(
            description = "学习计划描述",
            example = "系统学习Java后端开发技术"
    )
    @NotBlank(message = "学习计划描述不能为空")
    private String description;



    @Schema(
            description = "开始日期",
            example = "2026-08-11"
    )
    @NotNull(message = "开始日期不能为空")
    private LocalDate startDate;



    @Schema(
            description = "结束日期",
            example = "2026-09-10"
    )
    @NotNull(message = "结束日期不能为空")
    private LocalDate endDate;



    @Schema(
            description = "AI生成任务列表"
    )
    @Valid
    private List<AiTaskVO> tasks;


}