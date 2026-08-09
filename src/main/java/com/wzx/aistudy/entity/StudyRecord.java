package com.wzx.aistudy.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;


@Data
@Entity
@Table(
        name = "study_record",
        indexes = {

                @Index(
                        name = "idx_record_user_id",
                        columnList = "user_id"
                ),

                @Index(
                        name = "idx_record_user_date",
                        columnList = "user_id,record_date"
                ),

                @Index(
                        name = "idx_record_plan_user",
                        columnList = "plan_id,user_id"
                )

        }
)
public class StudyRecord extends BaseEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    /**
     * 用户ID
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;



    /**
     * 学习计划ID
     */
    @Column(name = "plan_id")
    private Long planId;



    /**
     * 学习任务ID
     */
    @Column(name = "task_id")
    private Long taskId;



    /**
     * 学习标题
     */
    @Column(nullable = false, length = 100)
    private String title;



    /**
     * 学习内容总结
     */
    @Column(columnDefinition = "TEXT")
    private String content;



    /**
     * 学习时长（分钟）
     */
    @Column(nullable = false)
    private Integer duration;



    /**
     * 学习日期
     */
    @Column(name = "record_date", nullable = false)
    private LocalDate recordDate;


}