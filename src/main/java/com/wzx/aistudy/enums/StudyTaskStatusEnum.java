package com.wzx.aistudy.enums;


public enum StudyTaskStatusEnum {


    TODO(1, "未完成"),


    DONE(2, "已完成");



    private final Integer code;


    private final String desc;



    StudyTaskStatusEnum(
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


        for (StudyTaskStatusEnum status :
                StudyTaskStatusEnum.values()) {


            if (status.getCode().equals(code)) {

                return true;

            }

        }


        return false;

    }

}