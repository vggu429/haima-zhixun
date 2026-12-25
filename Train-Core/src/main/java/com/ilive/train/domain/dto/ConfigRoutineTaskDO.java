package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 常态事项配置主表
 * @author somnuscy
 * @since 2025/10/20
 */
@Data
@ApiModel(value = "ConfigRoutineTask数据对象", description = "常态事项配置主表")
public class ConfigRoutineTaskDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 班级项目主表ID
     */
    @ApiModelProperty("班级项目主表ID")
    private String classInfoId;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;
    /**
     * 事项名称，如“项目周报”
     */
    @ApiModelProperty("事项名称，如“项目周报”")
    private String name;
    /**
     * 事项描述或说明
     */
    @ApiModelProperty("事项描述或说明")
    @Size(max = 100, message = "事项描述不能超过100个字符")
    private String description;
    /**
     * 重复周期类型：按天/周/月
     */
    @ApiModelProperty("重复周期类型：按0不重复 1天 2周 3月")
    private String cycleType;
    /**
     * 任务开始日期（可为空）
     */
    @ApiModelProperty("任务开始日期（可为空）")
    private LocalDate startDate;
    /**
     * 任务结束日期（可为空）
     */
    @ApiModelProperty("任务结束日期（可为空）")
    private LocalDate endDate;
    /**
     * 指定提交时间，仅 cycle_type=0时有效
     */
    @ApiModelProperty("指定提交时间，仅 cycle_type=0时有效")
    private LocalDate submitDate;
    /**
     * 指定星期几提交（1=周一, 7=周日），仅 cycle_type=2 时有效
     */
    @ApiModelProperty("指定星期几提交（1=周一, 7=周日），仅 cycle_type=2 时有效")
    private Integer submitDayOfWeek;
    /**
     * 指定每月几号提交（1-31），仅 cycle_type=3 时有效
     */
    @ApiModelProperty("指定每月几号提交（1-31），仅 cycle_type=3 时有效")
    private Integer submitDayOfMonth;
    /**
     * 提醒时间：提前多少小时提醒学生
     */
    @ApiModelProperty("提醒时间：提前多少小时提醒学生")
    private Integer reminderHoursBefore;
    /**
     * 关联实训资料表 task_templates.id
     */
    @ApiModelProperty("关联实训资料表 task_templates.id")
    private Long templateId;
    /**
     * 排序字段
     */
    @ApiModelProperty("排序字段")
    private Integer sortOrder;
    /**
     * 最后执行时间
     */
    @ApiModelProperty("最后执行时间")
    private LocalDateTime lastExecutedDate;
}
