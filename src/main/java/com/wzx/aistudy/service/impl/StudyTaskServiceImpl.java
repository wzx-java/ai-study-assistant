package com.wzx.aistudy.service.impl;

import com.wzx.aistudy.dto.StudyTaskDTO;
import com.wzx.aistudy.entity.StudyTask;
import com.wzx.aistudy.repository.StudyTaskRepository;
import com.wzx.aistudy.service.StudyTaskService;
import com.wzx.aistudy.utils.UserContext;
import org.springframework.stereotype.Service;
import com.wzx.aistudy.vo.StudyTaskVO;
import com.wzx.aistudy.dto.StudyTaskStatusDTO;
import com.wzx.aistudy.exception.BusinessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.wzx.aistudy.common.PageResult;
import com.wzx.aistudy.entity.StudyPlan;
import com.wzx.aistudy.repository.StudyPlanRepository;
import com.wzx.aistudy.common.PageUtils;
import com.wzx.aistudy.constant.ErrorCode;
import com.wzx.aistudy.enums.StudyTaskStatusEnum;
import com.wzx.aistudy.enums.StudyPlanStatusEnum;
import com.wzx.aistudy.utils.PermissionUtils;
import org.springframework.transaction.annotation.Transactional;
import com.wzx.aistudy.utils.ConvertUtils;



@Service
public class StudyTaskServiceImpl implements StudyTaskService {


    private final StudyTaskRepository studyTaskRepository;

    private final StudyPlanRepository studyPlanRepository;


    public StudyTaskServiceImpl(
            StudyTaskRepository studyTaskRepository,
            StudyPlanRepository studyPlanRepository) {

        this.studyTaskRepository = studyTaskRepository;
        this.studyPlanRepository = studyPlanRepository;

    }


    @Transactional
    @Override
    public Long createTask(StudyTaskDTO dto) {


        Long userId = UserContext.getUserId();

        if (dto.getDeadline() != null
                && dto.getDeadline()
                .isBefore(java.time.LocalDate.now())) {

            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "任务截止日期不能早于当前日期"
            );

        }

        StudyPlan studyPlan =
                studyPlanRepository.findById(dto.getPlanId())
                        .orElseThrow(
                                () -> new BusinessException(
                                        ErrorCode.NOT_FOUND,
                                        "学习计划不存在"
                                )
                        );


        PermissionUtils.checkOwner(
                studyPlan.getUserId(),
                "无权创建该计划下的任务"
        );


        if (!StudyPlanStatusEnum.RUNNING.getCode()
                .equals(studyPlan.getStatus())) {


            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "当前学习计划已结束，无法创建任务"
            );

        }


        StudyTask task = new StudyTask();


        task.setPlanId(dto.getPlanId());

        task.setUserId(userId);

        task.setTitle(dto.getTitle());

        task.setDescription(dto.getDescription());

        task.setDeadline(dto.getDeadline());


        task.setStatus(
                StudyTaskStatusEnum.TODO.getCode()
        );

        StudyTask saveTask =
                studyTaskRepository.save(task);

        return saveTask.getId();

    }

    @Override
    public PageResult<StudyTaskVO> getTasksByPlanId(
            Long planId,
            Integer status,
            int page,
            int size) {

        if(status != null
                && !StudyTaskStatusEnum.contains(status)){

            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "任务状态不合法"
            );

        }

        Long userId = UserContext.getUserId();



        StudyPlan studyPlan =
                studyPlanRepository.findById(planId)
                        .orElseThrow(
                                () -> new BusinessException(
                                        ErrorCode.NOT_FOUND,
                                        "学习计划不存在"
                                )
                        );


        PermissionUtils.checkOwner(
                studyPlan.getUserId(),
                "无权查看该学习计划任务"
        );


        Pageable pageable =
                PageUtils.createPageWithSort(
                        page,
                        size,
                        "createTime"
                );


        Page<StudyTask> taskPage;


        if (status == null) {


            taskPage =
                    studyTaskRepository.findByPlanIdAndUserId(
                            planId,
                            userId,
                            pageable
                    );


        } else {


            taskPage =
                    studyTaskRepository.findByPlanIdAndUserIdAndStatus(
                            planId,
                            userId,
                            status,
                            pageable
                    );

        }


        Page<StudyTaskVO> voPage =
                taskPage.map(
                        ConvertUtils::toStudyTaskVO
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
    public void updateStatus(Long id, StudyTaskStatusDTO dto) {


        if (!StudyTaskStatusEnum.contains(dto.getStatus())) {


            throw new BusinessException(
                    ErrorCode.PARAM_ERROR,
                    "任务状态不合法"
            );

        }

        StudyTask task = studyTaskRepository.findById(id)
                .orElseThrow(
                        () -> new BusinessException(
                                ErrorCode.NOT_FOUND,
                                "任务不存在"
                        )
                );


        PermissionUtils.checkOwner(
                task.getUserId(),
                "无权修改该任务"
        );

        StudyPlan studyPlan =
                studyPlanRepository.findById(task.getPlanId())
                        .orElseThrow(
                                () -> new BusinessException(
                                        ErrorCode.NOT_FOUND,
                                        "所属学习计划不存在"
                                )
                        );


        PermissionUtils.checkOwner(
                studyPlan.getUserId(),
                "无权修改该任务所属计划"
        );

        task.setStatus(dto.getStatus());

        studyTaskRepository.save(task);

    }
    @Transactional
    @Override
    public void deleteTask(Long id) {


        StudyTask task = studyTaskRepository.findById(id)
                .orElseThrow(
                        () -> new BusinessException(
                                ErrorCode.NOT_FOUND,
                                "任务不存在"
                        )
                );


        PermissionUtils.checkOwner(
                task.getUserId(),
                "无权删除该任务"
        );


        StudyPlan studyPlan =
                studyPlanRepository.findById(task.getPlanId())
                        .orElseThrow(
                                () -> new BusinessException(
                                        ErrorCode.NOT_FOUND,
                                        "所属学习计划不存在"
                                )
                        );

        PermissionUtils.checkOwner(
                studyPlan.getUserId(),
                "无权删除该任务所属计划"
        );


        studyTaskRepository.delete(task);

    }
}