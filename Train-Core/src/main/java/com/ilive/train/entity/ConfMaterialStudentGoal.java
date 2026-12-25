package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 项目训练目标表实体
 * @author somnuscy
 * @since 2026/09/03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_student_goal")
@ApiModel(value = "ConfMaterialStudentGoal实体对象", description = "项目训练目标表")
public class ConfMaterialStudentGoal extends BaseEntity {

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
    @TableField("material_id")
    private Long materialId;
    /**
    * 项目名称，如：海浪智学系统研发
    */
    @ApiModelProperty("项目名称，如：海浪智学系统研发")
    @TableField("material_name")
    private String materialName;
    /**
    * 设计ID
    */
    @ApiModelProperty("设计ID")
    @TableField("design_id")
    private Long designId;
    /**
    * 学生ID
    */
    @ApiModelProperty("学生ID")
    @TableField("student_id")
    private Long studentId;
    /**
    * 学生关系ID,conf_material_student_relation.id
    */
    @ApiModelProperty("学生关系ID,conf_material_student_relation.id")
    @TableField("relation_id")
    private Long relationId;
    /**
    * 训练目标内容
    */
    @ApiModelProperty("训练目标内容")
    @TableField("goal_content")
    private String goalContent;
    /**
    * 训练目标得分
    */
    @ApiModelProperty("训练目标得分")
    @TableField("score")
    private String score;
    /**
    * 备注
    */
    @ApiModelProperty("备注")
    @TableField("remark")
    private String remark;
    /**
    * 排序字段
    */
    @ApiModelProperty("排序字段")
    @TableField("sort_order")
    private Integer sortOrder;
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
