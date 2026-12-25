package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * 项目管理过程-班级任务结项记录实体
 * @author zhachang
 * @since 2025/11/11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_class_operation")
@ApiModel(value = "ProcClassOperation实体对象", description = "项目管理过程-班级任务结项记录")
public class ProcClassOperation extends BaseEntity {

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
    * 附件（上传结项资料）
    */
    @ApiModelProperty("附件（上传结项资料）")
    @TableField("file")
    private String file;

}
