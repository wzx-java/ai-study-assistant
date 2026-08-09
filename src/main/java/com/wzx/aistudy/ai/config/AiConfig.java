package com.wzx.aistudy.ai.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


@Data
@Component
@ConfigurationProperties(prefix = "ai")
public class AiConfig {


    /**
     * 是否开启AI
     */
    private boolean enabled;


    /**
     * API Key
     */
    private String apiKey;


    /**
     * AI服务地址
     */
    private String baseUrl;


    /**
     * 模型名称
     */
    private String model;


    /**
     * AI缓存配置
     */
    private Cache cache = new Cache();



    @Data
    public static class Cache {


        /**
         * AI计划缓存过期时间，单位：天
         */
        private long expireDays = 30;

    }

}