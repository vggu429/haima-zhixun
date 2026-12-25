package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDate;

/**
 * 项目学生人员变更记录表实体
 * @author somnuscy
 * @since 2026/08/31
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_student_change_log")
@ApiModel(value = "ConfMaterialStudentChangeLog实体对象", description = "项目学生人员变更记录表")
public class ConfMaterialStudentChangeLog extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 所属项目ID
    */
    @ApiModelProperty("所属项目ID")
    @TableField("project_id")
    private Long projectId;
    /**
    * 项目名称
    */
    @ApiModelProperty("项目名称")
    @TableField("project_name")
    private String projectName;
    /**
    * 所属学生ID
    */
    @ApiModelProperty("所属学生ID")
    @TableField("student_id")
    private Long studentId;
    /**
    * 学生学号
    */
    @ApiModelProperty("学生学号")
    @TableField("student_no")
    private String studentNo;
    /**
    * 学生名称
    */
    @ApiModelProperty("学生名称")
    @TableField("student_name")
    private String studentName;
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
    * 关联的conf_material_student_relation表ID
    */
    @ApiModelProperty("关联的conf_material_student_relation表ID")
    @TableField("relation_id")
    private Long relationId;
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
    * 备注
    */
    @ApiModelProperty("备注")
    @TableField("remark")
    private String remark;

}
