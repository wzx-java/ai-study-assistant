package com.wzx.aistudy.vo;

import lombok.Data;

import java.time.LocalDate;

@Data
public class StudyPlanVO {


    private Long id;


    private String title;


    private String description;


    private LocalDate startDate;


    private LocalDate endDate;


    private Integer status;

}