package com.ilive.train.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.ilive.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 常态事项配置主表实体
 * @author somnuscy
 * @since 2025/10/20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("config_routine_task")
@ApiModel(value = "ConfigRoutineTask实体对象", description = "常态事项配置主表")
public class ConfigRoutineTask extends BaseEntity {

    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 班级信息ID
     */
    @ApiModelProperty("班级信息ID")
    @TableField("class_info_id")
    private String classInfoId;

    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
    /**
     * 事项名称，如“项目周报”
     */
    @ApiModelProperty("事项名称，如“项目周报”")
    @TableField("name")
    private String name;
    /**
     * 事项描述或说明
     */
    @ApiModelProperty("事项描述或说明")
    @TableField("description")
    private String description;
    /**
     * 重复周期类型：按天/周/月
     */
    @ApiModelProperty("重复周期类型：按0不重复 1天 2周 3月")
    @TableField("cycle_type")
    private String cycleType;
    /**
     * 任务开始日期（可为空）
     */
    @ApiModelProperty("任务开始日期（可为空）")
    @TableField("start_date")
    private LocalDate startDate;
    /**
     * 任务结束日期（可为空）
     */
    @ApiModelProperty("任务结束日期（可为空）")
    @TableField("end_date")
    private LocalDate endDate;
    /**
     * 指定提交时间，仅 cycle_type=0时有效
     */
    @ApiModelProperty("指定提交时间，仅 cycle_type=0时有效")
    @TableField("submit_date")
    private LocalDate submitDate;
    /**
     * 指定星期几提交（1=周一, 7=周日），仅 cycle_type=2 时有效
     */
    @ApiModelProperty("指定星期几提交（1=周一, 7=周日），仅 cycle_type=2 时有效")
    @TableField("submit_day_of_week")
    private Integer submitDayOfWeek;
    /**
     * 指定每月几号提交（1-31），仅 cycle_type=3 时有效
     */
    @ApiModelProperty("指定每月几号提交（1-31），仅 cycle_type=3 时有效")
    @TableField("submit_day_of_month")
    private Integer submitDayOfMonth;
    /**
     * 提醒时间：提前多少小时提醒学生
     */
    @ApiModelProperty("提醒时间：提前多少小时提醒学生")
    @TableField("reminder_hours_before")
    private Integer reminderHoursBefore;
    /**
     * 关联实训资料表 task_templates.id
     */
    @ApiModelProperty("关联实训资料表 task_templates.id")
    @TableField("template_id")
    private Long templateId;
    /**
     * 排序字段
     */
    @ApiModelProperty("排序字段")
    @TableField("sort_order")
    private Integer sortOrder;

    /**
     * 最后执行时间
     */
    @ApiModelProperty("最后执行时间")
    @TableField("last_executed_date")
    private LocalDateTime lastExecutedDate;

}
