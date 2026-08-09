package com.wzx.aistudy.config;

import com.wzx.aistudy.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class WebConfig implements WebMvcConfigurer {


    private final LoginInterceptor loginInterceptor;


    public WebConfig(LoginInterceptor loginInterceptor) {

        this.loginInterceptor = loginInterceptor;

    }


    @Override
    public void addInterceptors(
            InterceptorRegistry registry) {


        registry.addInterceptor(loginInterceptor)

                .addPathPatterns("/**")

                .excludePathPatterns(

                        // 登录注册接口放行
                        "/api/user/login",
                        "/api/user/register",


                        // Swagger接口放行
                        "/swagger-ui/**",
                        "/v3/api-docs/**",
                        "/swagger-resources/**",
                        "/webjars/**"

                );

    }

}