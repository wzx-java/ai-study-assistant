package com.wzx.aistudy.enums;


public enum StudyPlanStatusEnum {


    RUNNING(1, "进行中"),


    COMPLETED(2, "已完成"),


    CANCELLED(3, "已取消");



    private final Integer code;


    private final String desc;



    StudyPlanStatusEnum(
            Integer code,
            String desc) {

        this.code = code;

        this.desc = desc;

    }



    public Integer getCode() {

        return code;

    }



    public String getDesc() {

        return desc;

    }

    public static boolean contains(Integer code) {

        for (StudyPlanStatusEnum status :
                StudyPlanStatusEnum.values()) {

            if (status.getCode().equals(code)) {

                return true;

            }

        }

        return false;

    }

}