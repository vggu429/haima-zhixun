package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * 项目管理过程-任务进度操作记录表实体
 * @author zhachang
 * @since 2025/11/04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_phase_operation")
@ApiModel(value = "ProcPhaseOperation实体对象", description = "项目管理过程-任务进度操作记录表")
public class ProcPhaseOperation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * student_info_id
    */
    @ApiModelProperty("student_info_id")
    @TableField("student_info_id")
    private Long studentInfoId;
    /**
    * group_info_id
    */
    @ApiModelProperty("group_info_id")
    @TableField("group_info_id")
    private Long groupInfoId;
    /**
    * 分组任务id
    */
    @ApiModelProperty("分组任务id")
    @TableField("group_phase_id")
    private Long groupPhaseId;
    /**
    * 学生任务id
    */
    @ApiModelProperty("学生任务id")
    @TableField("student_phase_id")
    private Long studentPhaseId;
    /**
    * 班级任务id
    */
    @ApiModelProperty("班级任务id")
    @TableField("class_info_id")
    private String classInfoId;
    /**
    * 审核意见
    */
    @ApiModelProperty("审核意见")
    @TableField("opinion")
    private String opinion;
    /**
    * 操作描述
    */
    @ApiModelProperty("操作描述")
    @TableField("operator_status")
    private String operatorStatus;
    /**
    * 处理截至时间
    */
    @ApiModelProperty("处理截至时间")
    @TableField("overdue_time")
    private LocalDateTime overdueTime;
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
    * 操作人
    */
    @ApiModelProperty("操作人")
    @TableField("created_name")
    private String createdName;
    /**
    * 附件（提交时是成果物）
    */
    @ApiModelProperty("附件（提交时是成果物）")
    @TableField("file")
    private String file;

}
