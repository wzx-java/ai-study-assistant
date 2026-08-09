package com.wzx.aistudy.repository;

import com.wzx.aistudy.entity.StudyTask;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudyTaskRepository
        extends JpaRepository<StudyTask, Long> {


    Page<StudyTask> findByPlanIdAndUserId(
            Long planId,
            Long userId,
            Pageable pageable
    );


    Page<StudyTask> findByPlanIdAndUserIdAndStatus(
            Long planId,
            Long userId,
            Integer status,
            Pageable pageable
    );


    List<StudyTask> findAllByPlanId(Long planId);

}