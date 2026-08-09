package com.wzx.aistudy.interceptor;


import tools.jackson.databind.ObjectMapper;
import com.wzx.aistudy.common.Result;
import com.wzx.aistudy.constant.ErrorCode;
import com.wzx.aistudy.utils.JwtUtils;
import com.wzx.aistudy.utils.UserContext;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;



@Component
public class LoginInterceptor implements HandlerInterceptor {


    private final JwtUtils jwtUtils;


    private final ObjectMapper objectMapper;



    public LoginInterceptor(
            JwtUtils jwtUtils,
            ObjectMapper objectMapper) {

        this.jwtUtils = jwtUtils;

        this.objectMapper = objectMapper;

    }



    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) {


        String token =
                request.getHeader("Authorization");


        if (token != null
                && token.startsWith("Bearer ")) {

            token = token.substring(7);

        }



        if (token == null || token.isBlank()) {


            writeErrorResponse(
                    response,
                    ErrorCode.UNAUTHORIZED,
                    "请先登录"
            );


            return false;

        }



        try {


            Claims claims =
                    jwtUtils.parseToken(token);



            Long userId =
                    ((Number) claims.get("userId"))
                            .longValue();



            UserContext.setUserId(userId);



            return true;


        } catch (Exception e) {


            writeErrorResponse(
                    response,
                    ErrorCode.UNAUTHORIZED,
                    "Token 无效或已过期"
            );


            return false;

        }

    }



    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex) {


        UserContext.remove();

    }




    private void writeErrorResponse(
            HttpServletResponse response,
            Integer code,
            String message) {


        try {


            response.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );


            response.setCharacterEncoding(
                    "UTF-8"
            );


            response.setContentType(
                    "application/json;charset=UTF-8"
            );


            response.getWriter()
                    .write(
                            objectMapper.writeValueAsString(
                                    Result.error(
                                            code,
                                            message
                                    )
                            )
                    );


        } catch (Exception e) {


            e.printStackTrace();

        }

    }

}