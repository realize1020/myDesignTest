package com.example.design.设计模式大全.策略模式.springStrage2;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;


/**
 * @title: 异常上报
 * @Author 管理员
 * @Date: 2025-07-01
 * @Version 1.0
 */
@Data
@TableName("eam_c_ques_notice")
public class EamCQuesNotice implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId
    private Long fid;
    /**
     * 异常单号
     */
    @TableField(value = "fques_code")
    private String fquesCode;
    /**
     * 异常描述
     */
    @TableField(value = "fques_descr")
    private String fquesDescr;
    /**
     * 异常部位
     */
    @TableField(value = "fpart_name")
    private String fpartName;
    /**
     * 异常状态
     */
    @TableField(value = "fques_status")
    private String fquesStatus;
    /**
     * 异常等级
     */
    @TableField(value = "fques_level")
    private String fquesLevel;
    /**
     * 异常来源功能标识
     */
    @TableField(value = "fsource_fun_flag")
    private String fsourceFunFlag;
    /**
     * 异常来源数据id;唯一性标识
     */
    @TableField(value = "fsource_data_id")
    private String fsourceDataId;
    /**
     * 处理方式
     */
    @TableField(value = "fdeal_type")
    private String fdealType;
    /**
     * 发生次数
     */
    @TableField(value = "fhappen_count")
    private Integer fhappenCount;
    /**
     * 首次发生时间
     */
    @TableField(value = "fhappen_time")
    private LocalDateTime fhappenTime;
    /**
     * 最后一次发生时间
     */
    @TableField(value = "flast_happen_time")
    private LocalDateTime flastHappenTime;
    /**
     * 异常处理完成时间
     */
    @TableField(value = "fdeal_end_time")
    private LocalDateTime fdealEndTime;
    /**
     * 检修作业区id
     */
    @TableField(value = "frepair_dept_id")
    private Long frepairDeptId;
    /**
     * 检修作业区名称
     */
    @TableField(value = "frepair_dept_name")
    private String frepairDeptName;
    /**
     * 检修负责人id
     */
    @TableField(value = "frepair_charge_user_id")
    private Long frepairChargeUserId;
}
