package com.wzx.aistudy.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;



@Data
@Entity
@Table(
        name = "study_plan",
        indexes = {
                @Index(
                        name = "idx_plan_user_id",
                        columnList = "user_id"
                )
        }
)
public class StudyPlan extends BaseEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "user_id", nullable = false)
    private Long userId;


    @Column(nullable = false, length = 100)
    private String title;


    @Column(columnDefinition = "TEXT")
    private String description;


    @Column(name = "start_date")
    private LocalDate startDate;


    @Column(name = "end_date")
    private LocalDate endDate;


    @Column(nullable = false)
    private Integer status;



}