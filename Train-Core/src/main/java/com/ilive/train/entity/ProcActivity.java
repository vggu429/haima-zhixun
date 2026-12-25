package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * 统一活动主表，管理项目下所有活动实体
 * @author somnuscy
 * @since 2026/05/18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_activity")
@ApiModel(value = "ProcActivity实体对象", description = "统一活动主表，管理项目下所有活动")
public class ProcActivity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 项目ID，关联conf_project_material.id
    */
    @ApiModelProperty("项目ID，关联conf_project_material.id")
    @TableField("material_id")
    private Long materialId;
    /**
    * 项目过程ID，关联proc_project_material_process.id
    */
    @ApiModelProperty("项目过程ID，关联proc_project_material_process.id")
    @TableField("material_process_id")
    private Long materialProcessId;
    /**
    * 活动名称
    */
    @ApiModelProperty("活动名称")
    @TableField("name")
    private String name;
    /**
    * 活动类型：1签到，2分组活动，3测评，4投票 等
    */
    @ApiModelProperty("活动类型：1签到，2分组活动，3测评，4投票 等")
    @TableField("type")
    private Integer type;
    /**
    * 开始时间
    */
    @ApiModelProperty("开始时间")
    @TableField("start_time")
    private LocalDateTime startTime;
    /**
    * 结束时间
    */
    @ApiModelProperty("结束时间")
    @TableField("end_time")
    private LocalDateTime endTime;
    /**
    * 活动持续天
    */
    @ApiModelProperty("活动持续天")
    @TableField("duration_days")
    private Integer durationDays;
    /**
    * 活动持续小时
    */
    @ApiModelProperty("活动持续小时")
    @TableField("duration_hours")
    private Integer durationHours;
    /**
    * 活动持续分
    */
    @ApiModelProperty("活动持续分")
    @TableField("duration_minutes")
    private Integer durationMinutes;
    /**
    * 定时执行时间
    */
    @ApiModelProperty("定时执行时间")
    @TableField("timing_execute_time")
    private LocalDateTime timingExecuteTime;
    /**
    * 是否手动结束：0否 1是
    */
    @ApiModelProperty("是否手动结束：0否 1是")
    @TableField("is_manual_end")
    private Byte isManualEnd;
    /**
    * 签到运行状态：0未开始，100进行中，1已结束
    */
    @ApiModelProperty("签到运行状态：0未开始，100进行中，1已结束")
    @TableField("activity_status")
    private Integer activityStatus;
    /**
    * 缺勤是否已结算：0未结算，1已结算
    */
    @ApiModelProperty("缺勤是否已结算：0未结算，1已结算")
    @TableField("absence_counted_flag")
    private Byte absenceCountedFlag;
    /**
    * 备注
    */
    @ApiModelProperty("备注")
    @TableField("remark")
    private String remark;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 机构名称
    */
    @ApiModelProperty("机构名称")
    @TableField("org_name")
    private String orgName;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
    * 平台编码
    */
    @ApiModelProperty("平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;

}
