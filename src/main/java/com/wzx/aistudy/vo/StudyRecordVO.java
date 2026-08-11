package com.wzx.aistudy.vo;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;


@Data
@Schema(
        description = "学习记录返回对象"
)
public class StudyRecordVO {



    @Schema(
            description = "学习记录ID",
            example = "1"
    )
    private Long id;



    @Schema(
            description = "所属学习计划ID",
            example = "13"
    )
    private Long planId;



    @Schema(
            description = "所属任务ID",
            example = "16"
    )
    private Long taskId;



    @Schema(
            description = "学习内容",
            example = "完成JWT认证模块开发"
    )
    private String content;



    @Schema(
            description = "学习时长，单位分钟",
            example = "120"
    )
    private Integer duration;



    @Schema(
            description = "学习日期",
            example = "2026-08-11"
    )
    private LocalDate recordDate;


}