package com.wzx.aistudy.controller;


import com.wzx.aistudy.common.PageResult;
import com.wzx.aistudy.common.Result;
import com.wzx.aistudy.dto.StudyRecordDTO;
import com.wzx.aistudy.service.StudyRecordService;
import com.wzx.aistudy.vo.StudyRecordVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/study-record")
@Tag(
        name = "学习记录模块",
        description = "学习记录创建、查询接口"
)
public class StudyRecordController {


    private final StudyRecordService studyRecordService;


    public StudyRecordController(
            StudyRecordService studyRecordService) {

        this.studyRecordService = studyRecordService;

    }



    @Operation(
            summary = "创建学习记录",
            description = "记录用户学习行为，包括学习内容和学习时长"
    )
    @PostMapping
    public Result<Void> createRecord(
            @Valid
            @RequestBody
            StudyRecordDTO dto) {


        studyRecordService.createRecord(dto);


        return Result.success(null);

    }




    @Operation(
            summary = "查询我的学习记录",
            description = "分页查询当前用户所有学习记录"
    )
    @GetMapping("/my")
    public Result<PageResult<StudyRecordVO>> getMyRecords(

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

                studyRecordService.getMyRecords(
                        page,
                        size
                )

        );

    }





    @Operation(
            summary = "查询学习计划学习记录",
            description = "根据学习计划ID查询对应学习记录，并校验用户权限"
    )
    @GetMapping("/plan/{planId}")
    public Result<PageResult<StudyRecordVO>> getRecordsByPlanId(

            @PathVariable
            @Parameter(
                    description = "学习计划ID",
                    example = "1"
            )
            Long planId,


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

                studyRecordService.getRecordsByPlanId(
                        planId,
                        page,
                        size
                )

        );

    }

}