package com.wzx.aistudy.service;

import com.wzx.aistudy.dto.StudyPlanDTO;
import java.util.List;
import com.wzx.aistudy.vo.StudyPlanVO;
import com.wzx.aistudy.dto.StudyPlanUpdateDTO;
import org.springframework.data.domain.Page;
import com.wzx.aistudy.common.PageResult;



public interface StudyPlanService {


    Long createPlan(StudyPlanDTO dto);

    PageResult<StudyPlanVO> getMyPlans(
            Integer status,
            int page,
            int size
    );
    void updatePlan(Long id, StudyPlanUpdateDTO dto);
    void deletePlan(Long id);
}