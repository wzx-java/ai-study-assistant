package com.wzx.aistudy.ai.dto;

import com.wzx.aistudy.ai.vo.AiTaskVO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class AiPlanSaveDTO {

    @NotBlank(message = "学习计划标题不能为空")
    private String title;

    @NotBlank(message = "学习计划描述不能为空")
    private String description;

    @NotNull(message = "开始日期不能为空")
    private LocalDate startDate;

    @NotNull(message = "结束日期不能为空")
    private LocalDate endDate;

    @Valid
    private List<AiTaskVO> tasks;
}