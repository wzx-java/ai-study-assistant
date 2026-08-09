package com.wzx.aistudy.service;

import com.wzx.aistudy.common.PageResult;
import com.wzx.aistudy.dto.StudyTaskDTO;
import com.wzx.aistudy.dto.StudyTaskStatusDTO;
import com.wzx.aistudy.vo.StudyTaskVO;


public interface StudyTaskService {


    Long createTask(StudyTaskDTO dto);


    PageResult<StudyTaskVO> getTasksByPlanId(
            Long planId,
            Integer status,
            int page,
            int size
    );


    void updateStatus(
            Long id,
            StudyTaskStatusDTO dto
    );


    void deleteTask(Long id);


}