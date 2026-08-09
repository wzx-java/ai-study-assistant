package com.wzx.aistudy.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;


@Data
public class StudyTaskStatusDTO {


    @Schema(
            description = "任务状态：1未完成，2已完成",
            example = "2"
    )
    @NotNull(message = "状态不能为空")
    private Integer status;


}