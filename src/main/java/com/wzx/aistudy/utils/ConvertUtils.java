package com.wzx.aistudy.utils;


import com.wzx.aistudy.entity.StudyPlan;
import com.wzx.aistudy.entity.StudyTask;
import com.wzx.aistudy.entity.User;
import com.wzx.aistudy.vo.StudyPlanVO;
import com.wzx.aistudy.vo.StudyTaskVO;
import com.wzx.aistudy.vo.UserInfoVO;
import com.wzx.aistudy.entity.StudyRecord;
import com.wzx.aistudy.vo.StudyRecordVO;

public class ConvertUtils {


    /**
     * StudyPlan实体转换为VO
     */
    public static StudyPlanVO toStudyPlanVO(
            StudyPlan plan) {


        StudyPlanVO vo = new StudyPlanVO();


        vo.setId(plan.getId());

        vo.setTitle(plan.getTitle());

        vo.setDescription(plan.getDescription());

        vo.setStartDate(plan.getStartDate());

        vo.setEndDate(plan.getEndDate());

        vo.setStatus(plan.getStatus());


        return vo;

    }



    /**
     * StudyTask实体转换为VO
     */
    public static StudyTaskVO toStudyTaskVO(
            StudyTask task) {


        StudyTaskVO vo = new StudyTaskVO();


        vo.setId(task.getId());

        vo.setTitle(task.getTitle());

        vo.setDescription(task.getDescription());

        vo.setDeadline(task.getDeadline());

        vo.setStatus(task.getStatus());


        return vo;

    }



    /**
     * User实体转换为UserInfoVO
     */
    public static UserInfoVO toUserInfoVO(
            User user) {


        UserInfoVO vo = new UserInfoVO();


        vo.setId(user.getId());

        vo.setUsername(user.getUsername());

        vo.setNickname(user.getNickname());

        vo.setEmail(user.getEmail());

        vo.setAvatar(user.getAvatar());


        return vo;

    }

    /**
     * StudyRecord实体转换为VO
     */
    public static StudyRecordVO toStudyRecordVO(
            StudyRecord record) {


        StudyRecordVO vo =
                new StudyRecordVO();


        vo.setId(
                record.getId()
        );


        vo.setPlanId(
                record.getPlanId()
        );


        vo.setTaskId(
                record.getTaskId()
        );


        vo.setContent(
                record.getContent()
        );


        vo.setDuration(
                record.getDuration()
        );


        vo.setRecordDate(
                record.getRecordDate()
        );


        return vo;

    }
}