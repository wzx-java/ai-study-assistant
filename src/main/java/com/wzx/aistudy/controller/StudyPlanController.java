package com.wzx.aistudy.controller;

import com.wzx.aistudy.common.Result;
import com.wzx.aistudy.dto.StudyPlanDTO;
import com.wzx.aistudy.service.StudyPlanService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.wzx.aistudy.vo.StudyPlanVO;
import com.wzx.aistudy.dto.StudyPlanUpdateDTO;
import com.wzx.aistudy.common.PageResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

@Tag(
        name = "学习计划模块",
        description = "学习计划创建、查询、修改、删除"
)
@RestController
@RequestMapping("/api/study-plan")
public class StudyPlanController {


    private final StudyPlanService studyPlanService;


    public StudyPlanController(StudyPlanService studyPlanService) {

        this.studyPlanService = studyPlanService;

    }

    @Operation(
            summary = "创建学习计划"
    )
    @PostMapping
    public Result<Long> createPlan(
            @Valid @RequestBody StudyPlanDTO dto) {


        Long id =
                studyPlanService.createPlan(dto);


        return Result.success(id);

    }

    @Operation(
            summary = "查询我的学习计划"
    )
    @GetMapping("/my")
    public Result<PageResult<StudyPlanVO>> getMyPlans(

            @RequestParam(required = false)
            @Parameter(
                    description = "计划状态：1进行中，2已完成，3已取消",
                    example = "1"
            )
            Integer status,

            @RequestParam(defaultValue = "0")
            @Parameter(
                    description = "页码，从0开始",
                    example = "0"
            )
            int page,

            @RequestParam(defaultValue = "10")
            @Parameter(
                    description = "每页数量",
                    example = "10"
            )
            int size

    ) {


        return Result.success(
                studyPlanService.getMyPlans(
                        status,
                        page,
                        size
                )
        );

    }

    @Operation(
            summary = "修改学习计划"
    )
    @PutMapping("/{id}")
    public Result<Void> updatePlan(
            @PathVariable("id")
            @Parameter(
                    description = "学习计划ID",
                    example = "1"
            )
            Long id,
            @Valid @RequestBody StudyPlanUpdateDTO dto) {


        studyPlanService.updatePlan(id, dto);


        return Result.success(null);

    }
    @Operation(
            summary = "删除学习计划"
    )
    @DeleteMapping("/{id}")
    public Result<Void> deletePlan(
            @PathVariable("id")
            @Parameter(
                    description = "学习计划ID",
                    example = "1"
            )
            Long id)
    {

        studyPlanService.deletePlan(id);


        return Result.success(null);

    }
}