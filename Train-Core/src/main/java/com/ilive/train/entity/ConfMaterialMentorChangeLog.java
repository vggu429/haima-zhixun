package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 导师项目变更记录表实体
 * @author somnuscy
 * @since 2026/08/03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_mentor_change_log")
@ApiModel(value = "ConfMaterialMentorChangeLog实体对象", description = "导师项目变更记录表")
public class ConfMaterialMentorChangeLog extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 关联的关系表ID（conf_material_mentor_relation.id）
    */
    @ApiModelProperty("关联的关系表ID（conf_material_mentor_relation.id）")
    @TableField("relation_id")
    private Long relationId;
    /**
    * 所属项目ID
    */
    @ApiModelProperty("所属项目ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 所属导师ID
    */
    @ApiModelProperty("所属导师ID")
    @TableField("mentor_id")
    private Long mentorId;
    /**
    * 变更类型：1-入项，0-离项
    */
    @ApiModelProperty("变更类型：1-入项，0-离项")
    @TableField("change_type")
    private String changeType;
    /**
    * 变更日期
    */
    @ApiModelProperty("变更日期")
    @TableField("change_date")
    private LocalDate changeDate;
    /**
    * 操作人ID
    */
    @ApiModelProperty("操作人ID")
    @TableField("operator_id")
    private Long operatorId;
    /**
    * 操作人姓名
    */
    @ApiModelProperty("操作人姓名")
    @TableField("operator_name")
    private String operatorName;
    /**
    * 操作时间（精确到秒）
    */
    @ApiModelProperty("操作时间（精确到秒）")
    @TableField("operation_time")
    private LocalDateTime operationTime;
    /**
    * 备注说明（离项原因、入项说明等）
    */
    @ApiModelProperty("备注说明（离项原因、入项说明等）")
    @TableField("remark")
    private String remark;
    /**
    * 项目名称（冗余字段，便于查询）
    */
    @ApiModelProperty("项目名称（冗余字段，便于查询）")
    @TableField("materia_name")
    private String materiaName;
    /**
    * 导师名称（冗余字段，便于查询）
    */
    @ApiModelProperty("导师名称（冗余字段，便于查询）")
    @TableField("mentor_name")
    private String mentorName;
    /**
    * 导师工号（冗余字段，便于查询）
    */
    @ApiModelProperty("导师工号（冗余字段，便于查询）")
    @TableField("mentor_no")
    private String mentorNo;
    /**
    * 导师类型，字典：企业导师，校聘共用导师，双师型项目导师，双师型教师
    */
    @ApiModelProperty("导师类型，字典：企业导师，校聘共用导师，双师型项目导师，双师型教师")
    @TableField("mentor_type")
    private String mentorType;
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

}
