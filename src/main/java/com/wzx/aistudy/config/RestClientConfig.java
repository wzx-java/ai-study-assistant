package com.wzx.aistudy.config;


import com.wzx.aistudy.ai.config.AiConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;


@Configuration
public class RestClientConfig {


    /**
     * 创建AI服务RestClient
     */
    @Bean
    public RestClient restClient(
            AiConfig aiConfig) {


        return RestClient.builder()

                /*
                 * AI服务基础地址
                 */
                .baseUrl(
                        aiConfig.getBaseUrl()
                )

                /*
                 * 统一设置请求头
                 */
                .defaultHeader(
                        HttpHeaders.CONTENT_TYPE,
                        MediaType.APPLICATION_JSON_VALUE
                )

                /*
                 * API Key认证
                 *
                 * 当前开发环境没有真实API Key，
                 * 因此只有配置了Key才添加Authorization。
                 */
                .requestInitializer(request -> {

                    String apiKey =
                            aiConfig.getApiKey();

                    if(apiKey != null
                            && !apiKey.isBlank()) {

                        request.getHeaders()
                                .setBearerAuth(
                                        apiKey
                                );

                    }

                })

                .build();

    }

}