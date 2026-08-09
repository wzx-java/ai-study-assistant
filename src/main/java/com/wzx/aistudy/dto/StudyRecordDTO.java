package com.wzx.aistudy.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import lombok.Data;


@Data
public class StudyRecordDTO {


    @Schema(
            description = "所属学习计划ID",
            example = "1"
    )
    @NotNull(message = "学习计划不能为空")
    private Long planId;



    @Schema(
            description = "所属任务ID，可为空",
            example = "1"
    )
    private Long taskId;



    @Schema(
            description = "学习内容",
            example = "完成JWT认证模块开发"
    )
    @NotBlank(message = "学习内容不能为空")
    private String content;



    @Schema(
            description = "学习时长，单位分钟",
            example = "120"
    )
    @NotNull(message = "学习时长不能为空")
    @Min(
            value = 1,
            message = "学习时长必须大于0"
    )
    private Integer duration;


}