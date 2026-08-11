package com.wzx.aistudy.controller;


import com.wzx.aistudy.common.Result;
import com.wzx.aistudy.dto.StudyTaskDTO;
import com.wzx.aistudy.dto.StudyTaskStatusDTO;
import com.wzx.aistudy.service.StudyTaskService;
import com.wzx.aistudy.vo.StudyTaskVO;
import com.wzx.aistudy.common.PageResult;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;



@Tag(
        name = "学习任务模块",
        description = "学习任务创建、查询、修改状态、删除接口"
)
@RestController
@RequestMapping("/api/study-task")
public class StudyTaskController {


    private final StudyTaskService studyTaskService;



    public StudyTaskController(
            StudyTaskService studyTaskService) {

        this.studyTaskService = studyTaskService;

    }



    @Operation(
            summary = "创建学习任务",
            description = "创建当前用户的学习任务，并返回任务ID"
    )
    @PostMapping
    public Result<Long> createTask(
            @Valid
            @RequestBody
            StudyTaskDTO dto) {


        Long id =
                studyTaskService.createTask(dto);


        return Result.success(id);

    }




    @Operation(
            summary = "查询学习计划任务",
            description = "根据学习计划ID分页查询任务列表，支持任务状态筛选"
    )
    @GetMapping("/plan/{planId}")
    public Result<PageResult<StudyTaskVO>> getTasksByPlanId(


            @PathVariable
            @Parameter(
                    description = "学习计划ID",
                    example = "1"
            )
            Long planId,



            @RequestParam(required = false)
            @Parameter(
                    description = "任务状态：1未完成，2已完成",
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

                studyTaskService.getTasksByPlanId(
                        planId,
                        status,
                        page,
                        size
                )

        );

    }




    @Operation(
            summary = "修改任务状态",
            description = "修改指定任务状态，例如完成、未完成"
    )
    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(


            @PathVariable
            @Parameter(
                    description = "任务ID",
                    example = "1"
            )
            Long id,



            @Valid
            @RequestBody
            StudyTaskStatusDTO dto

    ) {



        studyTaskService.updateStatus(
                id,
                dto
        );


        return Result.success(null);

    }





    @Operation(
            summary = "删除学习任务",
            description = "删除指定任务，删除前进行资源权限校验"
    )
    @DeleteMapping("/{id}")
    public Result<Void> deleteTask(


            @PathVariable
            @Parameter(
                    description = "任务ID",
                    example = "1"
            )
            Long id

    ) {



        studyTaskService.deleteTask(id);



        return Result.success(null);

    }

}