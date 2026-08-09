package com.wzx.aistudy.vo;

import lombok.Data;

import java.time.LocalDate;


@Data
public class StudyTaskVO {


    private Long id;


    private String title;


    private String description;


    private LocalDate deadline;


    private Integer status;

}