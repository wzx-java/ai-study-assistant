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
        description = "AI智能对话、学习计划生成以及AI计划保存接口"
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



    @Operation(
            summary = "AI智能对话",
            description = """
                    调用DeepSeek大模型进行智能问答。
                    
                    用户输入学习相关问题，
                    系统调用AI服务并返回模型生成结果。
                    """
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




    @Operation(
            summary = "AI生成学习计划",
            description = """
                    根据用户输入的学习目标，
                    调用DeepSeek大模型生成结构化学习计划。
                    
                    生成内容包括：
                    - 学习计划标题
                    - 学习计划描述
                    - 学习任务列表
                    
                    系统会对AI返回结果进行格式解析和数据校验。
                    """
    )
    @PostMapping("/plan/generate")
    public Result<AiGeneratePlanVO> generatePlan(
            @Valid @RequestBody AiPlanGenerateDTO dto) {


        return Result.success(
                aiPlanService.generatePlan(dto)
        );

    }




    @Operation(
            summary = "保存AI生成学习计划",
            description = """
                    将AI生成的学习计划保存到系统数据库。
                    
                    保存内容包括：
                    - 学习计划
                    - 关联学习任务
                    
                    保存后返回学习计划ID。
                    """
    )
    @PostMapping("/plan/save")
    public Result<Long> savePlan(
            @Valid @RequestBody AiPlanSaveDTO dto) {


        Long planId =
                aiPlanService.savePlan(dto);


        return Result.success(planId);

    }

}