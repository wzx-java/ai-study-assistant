package com.wzx.aistudy.service;


import com.wzx.aistudy.common.PageResult;
import com.wzx.aistudy.dto.StudyRecordDTO;
import com.wzx.aistudy.vo.StudyRecordVO;



public interface StudyRecordService {


    /**
     * 创建学习记录
     */
    void createRecord(
            StudyRecordDTO dto
    );



    /**
     * 查询我的学习记录
     */
    PageResult<StudyRecordVO> getMyRecords(
            int page,
            int size
    );



    /**
     * 查询某计划下学习记录
     */
    PageResult<StudyRecordVO> getRecordsByPlanId(
            Long planId,
            int page,
            int size
    );


}