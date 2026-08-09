package com.wzx.aistudy.service.impl;


import com.wzx.aistudy.common.PageResult;
import com.wzx.aistudy.common.PageUtils;
import com.wzx.aistudy.constant.ErrorCode;
import com.wzx.aistudy.dto.StudyRecordDTO;
import com.wzx.aistudy.entity.StudyPlan;
import com.wzx.aistudy.entity.StudyRecord;
import com.wzx.aistudy.entity.StudyTask;
import com.wzx.aistudy.exception.BusinessException;
import com.wzx.aistudy.repository.StudyPlanRepository;
import com.wzx.aistudy.repository.StudyRecordRepository;
import com.wzx.aistudy.repository.StudyTaskRepository;
import com.wzx.aistudy.service.StudyRecordService;
import com.wzx.aistudy.utils.ConvertUtils;
import com.wzx.aistudy.utils.PermissionUtils;
import com.wzx.aistudy.utils.UserContext;
import com.wzx.aistudy.vo.StudyRecordVO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudyRecordServiceImpl
        implements StudyRecordService {


    private final StudyRecordRepository studyRecordRepository;

    private final StudyPlanRepository studyPlanRepository;

    private final StudyTaskRepository studyTaskRepository;



    public StudyRecordServiceImpl(
            StudyRecordRepository studyRecordRepository,
            StudyPlanRepository studyPlanRepository,
            StudyTaskRepository studyTaskRepository) {


        this.studyRecordRepository = studyRecordRepository;

        this.studyPlanRepository = studyPlanRepository;

        this.studyTaskRepository = studyTaskRepository;

    }



    @Transactional
    @Override
    public void createRecord(
            StudyRecordDTO dto) {


        Long userId =
                UserContext.getUserId();



        StudyPlan plan =
                studyPlanRepository.findById(
                                dto.getPlanId()
                        )
                        .orElseThrow(
                                () -> new BusinessException(
                                        ErrorCode.NOT_FOUND,
                                        "学习计划不存在"
                                )
                        );



        PermissionUtils.checkOwner(
                plan.getUserId(),
                "无权创建该学习记录"
        );



        if(dto.getTaskId()!=null){


            StudyTask task =
                    studyTaskRepository.findById(
                                    dto.getTaskId()
                            )
                            .orElseThrow(
                                    () -> new BusinessException(
                                            ErrorCode.NOT_FOUND,
                                            "学习任务不存在"
                                    )
                            );


            PermissionUtils.checkOwner(
                    task.getUserId(),
                    "无权操作该学习任务"
            );


            if(!task.getPlanId()
                    .equals(dto.getPlanId())){


                throw new BusinessException(
                        ErrorCode.PARAM_ERROR,
                        "任务不属于该学习计划"
                );

            }

        }



        StudyRecord record =
                new StudyRecord();


        record.setUserId(userId);

        record.setPlanId(
                dto.getPlanId()
        );

        record.setTaskId(
                dto.getTaskId()
        );

        record.setContent(
                dto.getContent()
        );

        record.setTitle(
                dto.getContent().length() > 20
                        ? dto.getContent().substring(0,20)
                        : dto.getContent()
        );

        record.setDuration(
                dto.getDuration()
        );


        record.setRecordDate(
                java.time.LocalDate.now()
        );



        studyRecordRepository.save(record);

    }


    @Override
    public PageResult<StudyRecordVO> getMyRecords(
            int page,
            int size) {


        Long userId =
                UserContext.getUserId();



        Pageable pageable =
                PageUtils.createPageWithSort(
                        page,
                        size,
                        "createTime"
                );



        Page<StudyRecord> recordPage =
                studyRecordRepository.findByUserId(
                        userId,
                        pageable
                );



        Page<StudyRecordVO> voPage =
                recordPage.map(
                        ConvertUtils::toStudyRecordVO
                );



        return new PageResult<>(
                voPage.getContent(),
                voPage.getTotalElements(),
                page,
                size
        );

    }




    @Override
    public PageResult<StudyRecordVO> getRecordsByPlanId(
            Long planId,
            int page,
            int size) {


        Long userId =
                UserContext.getUserId();



        StudyPlan plan =
                studyPlanRepository.findById(planId)
                        .orElseThrow(
                                () -> new BusinessException(
                                        ErrorCode.NOT_FOUND,
                                        "学习计划不存在"
                                )
                        );



        PermissionUtils.checkOwner(
                plan.getUserId(),
                "无权查看该学习计划记录"
        );



        Pageable pageable =
                PageUtils.createPageWithSort(
                        page,
                        size,
                        "createTime"
                );



        Page<StudyRecord> recordPage =
                studyRecordRepository.findByPlanIdAndUserId(
                        planId,
                        userId,
                        pageable
                );



        Page<StudyRecordVO> voPage =
                recordPage.map(
                        ConvertUtils::toStudyRecordVO
                );



        return new PageResult<>(
                voPage.getContent(),
                voPage.getTotalElements(),
                page,
                size
        );

    }

}
