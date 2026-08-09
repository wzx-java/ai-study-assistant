package com.wzx.aistudy.repository;


import com.wzx.aistudy.entity.StudyRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


import java.time.LocalDate;


public interface StudyRecordRepository
        extends JpaRepository<StudyRecord, Long> {



    /**
     * 查询用户全部学习记录
     */
    Page<StudyRecord> findByUserId(
            Long userId,
            Pageable pageable
    );



    /**
     * 查询用户某一天学习记录
     */
    Page<StudyRecord> findByUserIdAndRecordDate(
            Long userId,
            LocalDate recordDate,
            Pageable pageable
    );



    /**
     * 查询某个学习计划下的记录
     */
    Page<StudyRecord> findByPlanIdAndUserId(
            Long planId,
            Long userId,
            Pageable pageable
    );


}