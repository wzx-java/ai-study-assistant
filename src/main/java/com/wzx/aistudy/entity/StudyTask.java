package com.wzx.aistudy.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;


@Data
@Entity
@Table(
        name = "study_task",
        indexes = {

                @Index(
                        name = "idx_task_plan_user",
                        columnList = "plan_id,user_id"
                )

        }
)
public class StudyTask extends BaseEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "plan_id", nullable = false)
    private Long planId;


    @Column(name = "user_id", nullable = false)
    private Long userId;


    @Column(nullable = false, length = 100)
    private String title;


    @Column(columnDefinition = "TEXT")
    private String description;


    @Column(nullable = false)
    private Integer status;


    private LocalDate deadline;


}