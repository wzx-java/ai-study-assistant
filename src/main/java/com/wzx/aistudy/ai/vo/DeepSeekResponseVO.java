package com.wzx.aistudy.ai.vo;


import lombok.Data;

import java.util.List;


@Data
public class DeepSeekResponseVO {


    private List<Choice> choices;



    @Data
    public static class Choice {


        private Message message;


    }



    @Data
    public static class Message {


        private String content;


    }

}