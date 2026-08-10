package com.wzx.aistudy.ai.service.impl;


import tools.jackson.databind.ObjectMapper;

import com.wzx.aistudy.ai.client.DeepSeekClient;
import com.wzx.aistudy.ai.dto.AiPlanGenerateDTO;
import com.wzx.aistudy.ai.dto.AiPlanSaveDTO;
import com.wzx.aistudy.ai.service.AiPlanCacheService;
import com.wzx.aistudy.ai.service.AiPlanService;
import com.wzx.aistudy.ai.utils.AiCacheKeyUtils;
import com.wzx.aistudy.ai.vo.AiGeneratePlanVO;
import com.wzx.aistudy.ai.vo.AiTaskVO;
import com.wzx.aistudy.dto.StudyPlanDTO;
import com.wzx.aistudy.dto.StudyTaskDTO;
import com.wzx.aistudy.ai.validator.AiPlanValidator;
import com.wzx.aistudy.service.StudyPlanService;
import com.wzx.aistudy.service.StudyTaskService;
import com.wzx.aistudy.exception.AiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class AiPlanServiceImpl
        implements AiPlanService {


    private final DeepSeekClient deepSeekClient;


    private final StudyPlanService studyPlanService;


    private final StudyTaskService studyTaskService;


    private final ObjectMapper objectMapper;


    /**
     * AI计划缓存服务
     */
    private final AiPlanCacheService aiPlanCacheService;

    /**
     * AI计划结果校验器
     */
    private final AiPlanValidator aiPlanValidator;

    public AiPlanServiceImpl(
            DeepSeekClient deepSeekClient,
            StudyPlanService studyPlanService,
            StudyTaskService studyTaskService,
            ObjectMapper objectMapper,
            AiPlanCacheService aiPlanCacheService,
            AiPlanValidator aiPlanValidator
    ) {

        this.deepSeekClient = deepSeekClient;

        this.studyPlanService = studyPlanService;

        this.studyTaskService = studyTaskService;

        this.objectMapper = objectMapper;

        this.aiPlanCacheService = aiPlanCacheService;

        this.aiPlanValidator = aiPlanValidator;

    }


    /**
     * AI生成学习计划
     */
    @Override
    public AiGeneratePlanVO generatePlan(
            AiPlanGenerateDTO dto) {


        try {


            /*
             * 1. 根据请求参数生成Redis Key
             */
            String key =
                    AiCacheKeyUtils.generatePlanKey(dto);


            /*
             * 2. 查询Redis缓存
             */
            AiGeneratePlanVO cacheResult =
                    aiPlanCacheService.getCache(key);


            if(cacheResult != null) {


                return cacheResult;

            }


            /*
             * 3. Redis不存在，调用AI
             */
            String prompt =
                    buildPrompt(dto);


            String json =
                    deepSeekClient.chat(prompt);


            /*
             * 4. JSON转换为VO
             */
            AiGeneratePlanVO result =
                    objectMapper.readValue(
                            json,
                            AiGeneratePlanVO.class
                    );

            /*
             * 5.校验AI生成结果
             */
            aiPlanValidator.validate(result);

            /*
             * 6. 保存Redis缓存
             */
            aiPlanCacheService.saveCache(
                    key,
                    result
            );


            return result;


        } catch (AiException e) {


            /*
             * 已经是AI模块异常，直接向上抛出
             */
            throw e;


        } catch (Exception e) {


            /*
             * 其他异常统一转换为AI模块异常
             * 同时保留原始异常原因
             */
            throw new AiException(
                    "AI生成学习计划失败",
                    e
            );

        }

    }
    /**
     * 构造AI Prompt
     */
    private String buildPrompt(
            AiPlanGenerateDTO dto) {


        return """
                你是一名专业学习规划助手。

                请根据以下信息生成学习计划：

                学习目标：
                %s

                学习周期：
                %d天

                每日学习时间：
                %s小时

                当前水平：
                %s

                额外要求：
                %s


                请严格返回JSON格式：

                {
                  "title":"",
                  "description":"",
                  "startDate":"",
                  "endDate":"",
                  "tasks":[
                    {
                      "title":"",
                      "description":"",
                      "deadline":""
                    }
                  ]
                }

                不要返回Markdown。
                不要添加解释。
                """
                .formatted(
                        dto.getGoal(),
                        dto.getDays(),
                        dto.getDailyHours(),
                        dto.getLevel(),
                        dto.getRequirement()
                );

    }

    /**
     * 保存AI生成计划到数据库
     */
    @Override
    @Transactional
    public Long savePlan(AiPlanSaveDTO dto) {

        StudyPlanDTO planDTO =
                new StudyPlanDTO();

        planDTO.setTitle(
                dto.getTitle()
        );

        planDTO.setDescription(
                dto.getDescription()
        );

        planDTO.setStartDate(
                dto.getStartDate()
        );

        planDTO.setEndDate(
                dto.getEndDate()
        );

        Long planId =
                studyPlanService.createPlan(
                        planDTO
                );

        if (dto.getTasks() != null
                && !dto.getTasks().isEmpty()) {

            for (AiTaskVO taskVO :
                    dto.getTasks()) {

                StudyTaskDTO taskDTO =
                        new StudyTaskDTO();

                taskDTO.setTitle(
                        taskVO.getTitle()
                );

                taskDTO.setDescription(
                        taskVO.getDescription()
                );

                taskDTO.setDeadline(
                        taskVO.getDeadline()
                );

                taskDTO.setPlanId(
                        planId
                );

                studyTaskService.createTask(
                        taskDTO
                );
            }
        }

        return planId;
    }

}