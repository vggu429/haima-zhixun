package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDate;

/**
 * 定阶任务表实体
 * @author zhachang
 * @since 2026/04/29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_material_task")
@ApiModel(value = "ProcMaterialTask实体对象", description = "定阶任务表")
public class ProcMaterialTask extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 任务名称（2-50字）
    */
    @ApiModelProperty("任务名称（2-50字）")
    @TableField("task_name")
    private String taskName;
    /**
    * 任务描述（500字以内）
    */
    @ApiModelProperty("任务描述（500字以内）")
    @TableField("task_desc")
    private String taskDesc;
    /**
     * 校历周周数
     */
    @ApiModelProperty("校历周周数")
    @TableField("week_num")
    private String weekNum;
    /**
    * 起始时间
    */
    @ApiModelProperty("起始时间")
    @TableField("start_time")
    private LocalDate startTime;
    /**
    * 截止时间
    */
    @ApiModelProperty("截止时间")
    @TableField("end_time")
    private LocalDate endTime;
    /**
    * 任务类型（1-定阶任务-每周一次）
    */
    @ApiModelProperty("任务类型（1-定阶任务-每周一次）")
    @TableField("task_type")
    private Byte taskType;
    /**
    * 所属实战项目ID
    */
    @ApiModelProperty("所属实战项目ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 实战项目子流程ID
    */
    @ApiModelProperty("实战项目子流程ID")
    @TableField("material_process_id")
    private Long materialProcessId;
    /**
    * 项目状态（未发布、进行中、已结束）
    */
    @ApiModelProperty("项目状态（未发布、进行中、已结束）")
    @TableField("task_status")
    private String taskStatus;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 权限机构名称
    */
    @ApiModelProperty("权限机构名称")
    @TableField("org_name")
    private String orgName;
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
    * 建立任务的教师id
    */
    @ApiModelProperty("建立任务的教师id")
    @TableField("teacher_id")
    private Long teacherId;
    /**
    * 建立任务的教师名字
    */
    @ApiModelProperty("建立任务的教师名字")
    @TableField("teacher_name")
    private String teacherName;

}
