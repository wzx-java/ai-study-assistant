package com.wzx.aistudy.vo;


import lombok.Data;

import java.time.LocalDate;


@Data
public class StudyRecordVO {


    /**
     * 学习记录ID
     */
    private Long id;



    /**
     * 所属学习计划ID
     */
    private Long planId;



    /**
     * 所属任务ID
     */
    private Long taskId;



    /**
     * 学习内容
     */
    private String content;



    /**
     * 学习时长（分钟）
     */
    private Integer duration;



    /**
     * 学习日期
     */
    private LocalDate recordDate;


}