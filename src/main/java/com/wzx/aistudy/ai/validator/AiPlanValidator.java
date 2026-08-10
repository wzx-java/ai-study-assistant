package com.wzx.aistudy.ai.validator;


import com.wzx.aistudy.ai.vo.AiGeneratePlanVO;
import com.wzx.aistudy.ai.vo.AiTaskVO;
import com.wzx.aistudy.exception.AiException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;


/**
 * AI生成学习计划结果校验器
 *
 * 用于校验大模型返回的数据是否合法
 */
@Component
public class AiPlanValidator {


    /**
     * 校验AI生成学习计划
     *
     * @param plan AI生成结果
     */
    public void validate(AiGeneratePlanVO plan) {


        if (plan == null) {

            throw new AiException(
                    "AI生成计划为空"
            );

        }


        /*
         * 校验标题
         */
        if (isBlank(plan.getTitle())) {

            throw new AiException(
                    "AI生成计划标题为空"
            );

        }


        /*
         * 校验描述
         */
        if (isBlank(plan.getDescription())) {

            throw new AiException(
                    "AI生成计划描述为空"
            );

        }


        /*
         * 校验日期
         */
        LocalDate startDate =
                plan.getStartDate();

        LocalDate endDate =
                plan.getEndDate();


        if (startDate == null
                || endDate == null) {


            throw new AiException(
                    "AI生成计划日期为空"
            );

        }


        if (startDate.isAfter(endDate)) {


            throw new AiException(
                    "AI生成计划日期不合法"
            );

        }


        /*
         * 校验任务
         */
        if (plan.getTasks() == null
                || plan.getTasks().isEmpty()) {


            throw new AiException(
                    "AI生成计划没有任务"
            );

        }


        for (AiTaskVO task :
                plan.getTasks()) {


            if (task == null) {

                throw new AiException(
                        "AI生成任务为空"
                );

            }


            /*
             * 校验任务标题
             */
            if (isBlank(task.getTitle())) {


                throw new AiException(
                        "AI生成任务标题为空"
                );

            }


            /*
             * 校验任务截止日期
             *
             * 任务截止日期必须位于
             * 学习计划开始日期和结束日期之间
             */
            LocalDate deadline =
                    task.getDeadline();


            if (deadline != null
                    && (deadline.isBefore(startDate)
                    || deadline.isAfter(endDate))) {


                throw new AiException(
                        "AI生成任务截止日期超出学习计划范围"
                );

            }

        }


    }


    /**
     * 判断字符串为空
     */
    private boolean isBlank(String str) {


        return str == null
                || str.isBlank();

    }

}