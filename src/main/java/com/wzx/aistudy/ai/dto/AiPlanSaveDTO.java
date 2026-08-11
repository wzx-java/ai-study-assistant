package com.wzx.aistudy.ai.dto;

import com.wzx.aistudy.ai.vo.AiTaskVO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;


@Data
@Schema(
        description = "保存AI生成学习计划请求参数"
)
public class AiPlanSaveDTO {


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
            description = "AI生成的任务列表"
    )
    @Valid
    private List<AiTaskVO> tasks;


}