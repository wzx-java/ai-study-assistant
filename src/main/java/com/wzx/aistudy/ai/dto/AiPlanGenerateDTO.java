package com.wzx.aistudy.ai.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


/**
 * AI生成学习计划请求参数
 */
@Data
public class AiPlanGenerateDTO {


    @Schema(
            description = "学习目标",
            example = "Java后端开发"
    )
    @NotBlank(message = "学习目标不能为空")
    private String goal;



    @Schema(
            description = "学习周期（天）",
            example = "30"
    )
    @NotNull(message = "学习周期不能为空")
    private Integer days;



    @Schema(
            description = "每天学习时间（小时）",
            example = "2"
    )
    private Integer dailyHours;



    @Schema(
            description = "当前学习水平",
            example = "Java基础"
    )
    private String level;



    @Schema(
            description = "额外学习要求",
            example = "重点学习SpringBoot和MySQL"
    )
    private String requirement;


}