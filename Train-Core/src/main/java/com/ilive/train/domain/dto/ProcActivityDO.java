package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 统一活动主表，管理项目下所有活动
 * @author somnuscy
 * @since 2026/05/18
 */
@Data
@ApiModel(value = "ProcActivity数据对象", description = "统一活动主表，管理项目下所有活动")
public class ProcActivityDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目ID，关联conf_project_material.id
     */
    @ApiModelProperty("项目ID，关联conf_project_material.id")
    private Long materialId;
    /**
     * 项目过程ID，关联proc_project_material_process.id
     */
    @ApiModelProperty("项目过程ID，关联proc_project_material_process.id")
    private Long materialProcessId;
    /**
     * 活动名称
     */
    @ApiModelProperty("活动名称")
    private String name;
    /**
     * 活动类型：1签到，2分组活动，3测评，4投票 等
     */
    @ApiModelProperty("活动类型：1签到，2分组活动，3测评，4投票 等")
    private Integer type;
    /**
     * 开始时间
     */
    @ApiModelProperty("开始时间")
    private LocalDateTime startTime;
    /**
     * 结束时间
     */
    @ApiModelProperty("结束时间")
    private LocalDateTime endTime;
    /**
     * 活动持续天
     */
    @ApiModelProperty("活动持续天")
    private Integer durationDays;
    /**
     * 活动持续小时
     */
    @ApiModelProperty("活动持续小时")
    private Integer durationHours;
    /**
     * 活动持续分
     */
    @ApiModelProperty("活动持续分")
    private Integer durationMinutes;
    /**
     * 定时执行时间
     */
    @ApiModelProperty("定时执行时间")
    private LocalDateTime timingExecuteTime;
    /**
     * 是否手动结束：0否 1是
     */
    @ApiModelProperty("是否手动结束：0否 1是")
    private Byte isManualEnd;
    /**
     * 签到运行状态：0未开始，100进行中，1已结束
     */
    @ApiModelProperty("签到运行状态：0未开始，100进行中，1已结束")
    private Integer activityStatus;
    /**
     * 缺勤是否已结算：0未结算，1已结算
     */
    @ApiModelProperty("缺勤是否已结算：0未结算，1已结算")
    private Byte absenceCountedFlag;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 机构名称
     */
    @ApiModelProperty("机构名称")
    private String orgName;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 平台编码
     */
    @ApiModelProperty("平台编码")
    private String platformCode;

}
