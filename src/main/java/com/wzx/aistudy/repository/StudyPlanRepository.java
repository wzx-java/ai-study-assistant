package com.wzx.aistudy.repository;

import com.wzx.aistudy.entity.StudyPlan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudyPlanRepository
        extends JpaRepository<StudyPlan, Long> {


    Page<StudyPlan> findByUserId(
            Long userId,
            Pageable pageable
    );


    Page<StudyPlan> findByUserIdAndStatus(
            Long userId,
            Integer status,
            Pageable pageable
    );

}