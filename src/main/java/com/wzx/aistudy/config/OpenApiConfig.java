package com.wzx.aistudy.config;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class OpenApiConfig {


    @Bean
    public OpenAPI customOpenAPI() {


        return new OpenAPI()

                .info(
                        new Info()
                                .title("AI学习助手后台接口")
                                .version("1.0.0")
                                .description("""
                                        AI Study Assistant 后台系统接口文档。

                                        系统基于 Spring Boot 构建，
                                        集成 JWT 用户认证、MySQL 数据管理、
                                        Redis缓存以及 DeepSeek AI 学习计划生成能力。

                                        主要包含：
                                        - 用户认证模块
                                        - 学习计划管理模块
                                        - 学习任务管理模块
                                        - 学习记录模块
                                        - AI智能生成模块
                                        """)
                )


                .addSecurityItem(
                        new SecurityRequirement()
                                .addList("Authorization")
                )


                .components(
                        new Components()
                                .addSecuritySchemes(
                                        "Authorization",
                                        new SecurityScheme()
                                                .name("Authorization")
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                )
                );

    }

}