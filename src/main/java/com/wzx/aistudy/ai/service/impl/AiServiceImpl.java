package com.wzx.aistudy.ai.service.impl;


import com.wzx.aistudy.ai.client.DeepSeekClient;
import com.wzx.aistudy.ai.service.AiService;
import org.springframework.stereotype.Service;


/**
 * AI业务实现类
 */
@Service
public class AiServiceImpl implements AiService {


    private final DeepSeekClient deepSeekClient;


    public AiServiceImpl(
            DeepSeekClient deepSeekClient) {

        this.deepSeekClient = deepSeekClient;

    }


    @Override
    public String chat(String prompt) {


        return deepSeekClient.chat(prompt);

    }


}