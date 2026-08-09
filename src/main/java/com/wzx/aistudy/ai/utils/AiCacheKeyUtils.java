package com.wzx.aistudy.ai.utils;


import com.wzx.aistudy.ai.dto.AiPlanGenerateDTO;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;


/**
 * AI缓存Key生成工具
 */
public class AiCacheKeyUtils {


    private static final String PREFIX =
            "ai:plan:";



    /**
     * 根据AI生成参数生成Redis Key
     */
    public static String generatePlanKey(
            AiPlanGenerateDTO dto) {


        String content =
                dto.getGoal()
                        + "-"
                        + dto.getDays()
                        + "-"
                        + dto.getDailyHours()
                        + "-"
                        + dto.getLevel()
                        + "-"
                        + dto.getRequirement();



        return PREFIX + md5(content);

    }



    private static String md5(
            String value) {


        try {


            MessageDigest md =
                    MessageDigest.getInstance(
                            "MD5"
                    );


            byte[] bytes =
                    md.digest(
                            value.getBytes(
                                    StandardCharsets.UTF_8
                            )
                    );


            StringBuilder sb =
                    new StringBuilder();



            for(byte b : bytes){


                sb.append(
                        String.format(
                                "%02x",
                                b
                        )
                );

            }


            return sb.toString();



        } catch (Exception e) {


            throw new RuntimeException(
                    "生成缓存Key失败"
            );

        }

    }

}