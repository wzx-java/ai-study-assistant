package com.wzx.aistudy.ai.service;

import com.wzx.aistudy.ai.dto.AiPlanGenerateDTO;
import com.wzx.aistudy.ai.vo.AiGeneratePlanVO;
import com.wzx.aistudy.ai.dto.AiPlanSaveDTO;

public interface AiPlanService {


    /**
     * AI生成学习计划
     */
    AiGeneratePlanVO generatePlan(
            AiPlanGenerateDTO dto
    );


    /**
     * 保存AI生成计划
     */
    Long savePlan(AiPlanSaveDTO dto);

}