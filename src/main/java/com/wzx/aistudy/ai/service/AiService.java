package com.wzx.aistudy.ai.service;


/**
 * AI服务接口
 *
 * 负责AI相关业务处理
 */
public interface AiService {


    /**
     * AI对话
     *
     * @param prompt 用户输入内容
     * @return AI回复内容
     */
    String chat(String prompt);


}