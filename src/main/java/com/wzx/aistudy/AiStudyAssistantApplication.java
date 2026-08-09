package com.wzx.aistudy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;


@EnableJpaAuditing
@SpringBootApplication
public class AiStudyAssistantApplication {


    public static void main(String[] args) {

        SpringApplication.run(
                AiStudyAssistantApplication.class,
                args
        );

    }

}