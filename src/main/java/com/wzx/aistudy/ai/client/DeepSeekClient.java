package com.wzx.aistudy.ai.client;


import com.wzx.aistudy.ai.config.AiConfig;
import com.wzx.aistudy.ai.dto.DeepSeekRequestDTO;
import com.wzx.aistudy.ai.vo.DeepSeekResponseVO;
import com.wzx.aistudy.exception.AiException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;


/**
 * AI客户端
 *
 * 负责调用DeepSeek接口
 */
@Component
public class DeepSeekClient {


    private static final Logger log =
            LoggerFactory.getLogger(
                    DeepSeekClient.class
            );


    private final RestClient restClient;


    private final AiConfig aiConfig;


    public DeepSeekClient(
            RestClient restClient,
            AiConfig aiConfig) {

        this.restClient = restClient;

        this.aiConfig = aiConfig;

    }


    /**
     * 调用AI
     *
     * @param prompt 提示词
     * @return AI返回内容
     */
    public String chat(String prompt) {


        long startTime =
                System.currentTimeMillis();


        log.info(
                "开始调用AI，model={}",
                aiConfig.getModel()
        );


        /*
         * 开发模式
         * 未开启真实AI时返回模拟数据
         */
        if(!aiConfig.isEnabled()) {


            return mockResponse();

        }


        try {


            /*
             * 1. 构造AI请求
             */
            DeepSeekRequestDTO request =
                    new DeepSeekRequestDTO();


            request.setModel(
                    aiConfig.getModel()
            );


            request.setMessages(
                    java.util.List.of(
                            new DeepSeekRequestDTO.Message(
                                    "user",
                                    prompt
                            )
                    )
            );


            /*
             * 2. 调用DeepSeek接口
             */
            DeepSeekResponseVO response =
                    restClient.post()
                            .uri(
                                    "/chat/completions"
                            )
                            .body(request)
                            .retrieve()
                            .body(
                                    DeepSeekResponseVO.class
                            );


            /*
             * 3. 校验AI返回结果
             */
            if(response == null
                    || response.getChoices() == null
                    || response.getChoices().isEmpty()
                    || response.getChoices().get(0) == null
                    || response.getChoices().get(0).getMessage() == null
                    || response.getChoices().get(0).getMessage().getContent() == null
                    || response.getChoices().get(0).getMessage().getContent().isBlank()) {


                throw new AiException(
                        "AI返回结果为空"
                );

            }


            /*
             * 4. 获取AI生成内容
             */
            String content =
                    response
                            .getChoices()
                            .get(0)
                            .getMessage()
                            .getContent();


            log.info(
                    "AI调用成功，耗时={}ms，contentLength={}",
                    System.currentTimeMillis() - startTime,
                    content.length()
            );


            /*
             * 5. 返回AI生成内容
             */
            return content;


        } catch (AiException e) {


            /*
             * 已经是AI异常，直接向上抛出
             */
            throw e;


        } catch (Exception e) {


            /*
             * 底层HTTP、网络、JSON解析等异常
             * 统一转换为AI模块异常，同时保留原始异常
             */
            log.error(
                    "AI调用失败，耗时={}ms",
                    System.currentTimeMillis() - startTime,
                    e
            );


            throw new AiException(
                    "AI调用失败",
                    e
            );

        }

    }


    /**
     * 模拟AI返回
     * 开发环境使用
     */
    private String mockResponse() {


        return """
                {
                  "title":"Java后端30天学习计划",
                  "description":"系统学习Java后端开发技术",
                  "startDate":"2026-08-10",
                  "endDate":"2026-09-10",
                  "tasks":[
                    {
                      "title":"学习SpringBoot",
                      "description":"完成SpringBoot基础和企业开发",
                      "deadline":"2026-08-20"
                    },
                    {
                      "title":"学习MySQL",
                      "description":"掌握数据库设计和SQL优化",
                      "deadline":"2026-08-30"
                    }
                  ]
                }
                """;

    }

}