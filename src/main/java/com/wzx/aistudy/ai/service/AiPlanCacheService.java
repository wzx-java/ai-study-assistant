package com.wzx.aistudy.ai.service;


import com.wzx.aistudy.ai.vo.AiGeneratePlanVO;


/**
 * AI学习计划缓存服务
 */
public interface AiPlanCacheService {


    /**
     * 查询缓存
     */
    AiGeneratePlanVO getCache(
            String key
    );



    /**
     * 保存缓存
     */
    void saveCache(
            String key,
            AiGeneratePlanVO vo
    );



}