package com.wzx.aistudy.ai.controller;


import com.wzx.aistudy.ai.dto.AiChatDTO;
import com.wzx.aistudy.ai.dto.AiPlanGenerateDTO;
import com.wzx.aistudy.ai.dto.AiPlanSaveDTO;
import com.wzx.aistudy.ai.service.AiPlanService;
import com.wzx.aistudy.ai.service.AiService;
import com.wzx.aistudy.ai.vo.AiChatVO;
import com.wzx.aistudy.ai.vo.AiGeneratePlanVO;
import com.wzx.aistudy.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


/**
 * AI能力接口
 */
@RestController
@RequestMapping("/api/ai")
@Tag(
        name = "AI模块",
        description = "AI对话、AI学习计划生成接口"
)
public class AiController {


    private final AiService aiService;


    private final AiPlanService aiPlanService;



    public AiController(
            AiService aiService,
            AiPlanService aiPlanService) {

        this.aiService = aiService;

        this.aiPlanService = aiPlanService;

    }



    /**
     * AI普通对话
     */
    @Operation(
            summary = "AI对话"
    )
    @PostMapping("/chat")
    public Result<AiChatVO> chat(
            @Valid @RequestBody AiChatDTO dto) {


        String content =
                aiService.chat(
                        dto.getPrompt()
                );


        return Result.success(
                new AiChatVO(content)
        );

    }



    /**
     * AI生成学习计划
     */
    @Operation(
            summary = "AI生成学习计划"
    )
    @PostMapping("/plan/generate")
    public Result<AiGeneratePlanVO> generatePlan(
            @Valid @RequestBody AiPlanGenerateDTO dto) {


        return Result.success(
                aiPlanService.generatePlan(dto)
        );

    }



    /**
     * 保存AI生成学习计划
     */
    @Operation(
            summary = "保存AI生成学习计划"
    )
    @PostMapping("/plan/save")
    public Result<Long> savePlan(
            @Valid @RequestBody AiPlanSaveDTO dto) {

        Long planId =
                aiPlanService.savePlan(dto);

        return Result.success(planId);
    }

}