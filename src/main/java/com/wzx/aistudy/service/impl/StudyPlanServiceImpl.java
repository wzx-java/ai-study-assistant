package com.wzx.aistudy.service.impl;

import com.wzx.aistudy.dto.StudyPlanDTO;
import com.wzx.aistudy.entity.StudyPlan;
import com.wzx.aistudy.repository.StudyPlanRepository;
import com.wzx.aistudy.service.StudyPlanService;
import com.wzx.aistudy.utils.UserContext;
import org.springframework.stereotype.Service;
import com.wzx.aistudy.vo.StudyPlanVO;
import com.wzx.aistudy.exception.BusinessException;
import com.wzx.aistudy.dto.StudyPlanUpdateDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.wzx.aistudy.common.PageResult;
import com.wzx.aistudy.repository.StudyTaskRepository;
import com.wzx.aistudy.entity.StudyTask;
import java.util.List;
import com.wzx.aistudy.common.PageUtils;
import com.wzx.aistudy.constant.ErrorCode;
import com.wzx.aistudy.enums.StudyPlanStatusEnum;
import com.wzx.aistudy.utils.PermissionUtils;
import org.springframework.transaction.annotation.Transactional;
import com.wzx.aistudy.utils.ConvertUtils;



@Service
public class StudyPlanServiceImpl implements StudyPlanService {


    private final StudyPlanRepository studyPlanRepository;

    private final StudyTaskRepository studyTaskRepository;


    public StudyPlanServiceImpl(
            StudyPlanRepository studyPlanRepository,
            StudyTaskRepository studyTaskRepository) {

        this.studyPlanRepository = studyPlanRepository;
        this.studyTaskRepository = studyTaskRepository;

    }


    @Transactional
    @Override
    public Long createPlan(StudyPlanDTO dto) {


        Long userId = UserContext.getUserId();

        if (dto.getStartDate() != null
                && dto.getEndDate() != null
                && dto.getStartDate().isAfter(dto.getEndDate())) {

            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "开始日期不能晚于结束日期"
            );

        }

        StudyPlan studyPlan = new StudyPlan();


        studyPlan.setUserId(userId);

        studyPlan.setTitle(dto.getTitle());

        studyPlan.setDescription(dto.getDescription());

        studyPlan.setStartDate(dto.getStartDate());

        studyPlan.setEndDate(dto.getEndDate());


        studyPlan.setStatus(
                StudyPlanStatusEnum.RUNNING.getCode()
        );

        StudyPlan savePlan =
                studyPlanRepository.save(studyPlan);

        return savePlan.getId();

    }

    @Override
    public PageResult<StudyPlanVO> getMyPlans(
            Integer status,
            int page,
            int size)
    {

        if(status != null
                && !StudyPlanStatusEnum.contains(status)){

            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "学习计划状态不合法"
            );

        }

        Long userId = UserContext.getUserId();


        Pageable pageable =
            PageUtils.createPageWithSort(
                    page,
                    size,
                    "createTime"
            );


        Page<StudyPlan> planPage;


        if(status == null){

            planPage =
                    studyPlanRepository.findByUserId(
                            userId,
                            pageable
                    );

        }else{


            planPage =
                    studyPlanRepository.findByUserIdAndStatus(
                            userId,
                            status,
                            pageable
                    );

        }


        Page<StudyPlanVO> voPage =
                planPage.map(
                        ConvertUtils::toStudyPlanVO
                );


        return new PageResult<>(
                voPage.getContent(),
                voPage.getTotalElements(),
                page,
                size
        );

    }

    @Transactional
    @Override
    public void updatePlan(Long id, StudyPlanUpdateDTO dto){


        if (dto.getStatus() != null
                && !StudyPlanStatusEnum.contains(dto.getStatus())) {


            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "学习计划状态不合法"
            );

        }

        if (dto.getStartDate() != null
                && dto.getEndDate() != null
                && dto.getStartDate()
                .isAfter(dto.getEndDate())) {

            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "开始日期不能晚于结束日期"
            );

        }


        StudyPlan studyPlan =
                studyPlanRepository.findById(id)
                        .orElseThrow(
                                () -> new BusinessException(
                                        ErrorCode.NOT_FOUND,
                                        "学习计划不存在"
                                )
                        );


        PermissionUtils.checkOwner(
                studyPlan.getUserId(),
                "无权修改该学习计划"
        );


        studyPlan.setTitle(dto.getTitle());

        studyPlan.setDescription(dto.getDescription());

        studyPlan.setStartDate(dto.getStartDate());

        studyPlan.setEndDate(dto.getEndDate());

        if (dto.getStatus() != null) {

            studyPlan.setStatus(
                    dto.getStatus()
            );

        }

        studyPlanRepository.save(studyPlan);

    }

    @Transactional
    @Override
    public void deletePlan(Long id) {



        StudyPlan studyPlan =
                studyPlanRepository.findById(id)
                        .orElseThrow(
                                () -> new BusinessException(
                                        ErrorCode.NOT_FOUND,
                                        "学习计划不存在"
                                )
                        );

        PermissionUtils.checkOwner(
                studyPlan.getUserId(),
                "无权删除该学习计划"
        );


        List<StudyTask> tasks =
                studyTaskRepository.findAllByPlanId(id);


        if (!tasks.isEmpty()) {

            studyTaskRepository.deleteAll(tasks);

        }


        studyPlanRepository.delete(studyPlan);

    }
}