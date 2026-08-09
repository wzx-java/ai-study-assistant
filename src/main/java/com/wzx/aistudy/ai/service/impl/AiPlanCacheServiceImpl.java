package com.wzx.aistudy.ai.service.impl;


import tools.jackson.databind.ObjectMapper;

import com.wzx.aistudy.ai.config.AiConfig;
import com.wzx.aistudy.ai.service.AiPlanCacheService;
import com.wzx.aistudy.ai.vo.AiGeneratePlanVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;


@Service
public class AiPlanCacheServiceImpl
        implements AiPlanCacheService {


    private static final Logger log =
            LoggerFactory.getLogger(
                    AiPlanCacheServiceImpl.class
            );


    private final RedisTemplate<String, Object> redisTemplate;


    private final ObjectMapper objectMapper;


    private final AiConfig aiConfig;


    public AiPlanCacheServiceImpl(
            RedisTemplate<String, Object> redisTemplate,
            ObjectMapper objectMapper,
            AiConfig aiConfig) {


        this.redisTemplate = redisTemplate;

        this.objectMapper = objectMapper;

        this.aiConfig = aiConfig;

    }


    /**
     * 查询AI生成计划缓存
     */
    @Override
    public AiGeneratePlanVO getCache(
            String key) {


        try {


            Object value =
                    redisTemplate.opsForValue()
                            .get(key);


            if(value == null){


                log.info(
                        "AI计划缓存未命中，key={}",
                        key
                );


                return null;

            }


            AiGeneratePlanVO vo =
                    objectMapper.readValue(
                            value.toString(),
                            AiGeneratePlanVO.class
                    );


            log.info(
                    "AI计划缓存命中，key={}",
                    key
            );


            return vo;


        } catch(Exception e){


            /*
             * Redis异常或缓存解析异常
             * 不影响AI主流程
             */
            log.error(
                    "AI计划缓存查询失败，忽略缓存，key={}",
                    key,
                    e
            );


            return null;

        }

    }


    /**
     * 保存AI生成计划缓存
     */
    @Override
    public void saveCache(
            String key,
            AiGeneratePlanVO vo) {


        try {


            String json =
                    objectMapper.writeValueAsString(
                            vo
                    );


            long expireDays =
                    aiConfig
                            .getCache()
                            .getExpireDays();


            redisTemplate.opsForValue()
                    .set(
                            key,
                            json,
                            Duration.ofDays(
                                    expireDays
                            )
                    );


            log.info(
                    "AI计划缓存保存成功，key={}, expireDays={}",
                    key,
                    expireDays
            );


        } catch(Exception e){


            /*
             * Redis缓存失败不影响AI主流程
             */
            log.error(
                    "AI计划缓存保存失败，忽略缓存，key={}",
                    key,
                    e
            );

        }

    }

}