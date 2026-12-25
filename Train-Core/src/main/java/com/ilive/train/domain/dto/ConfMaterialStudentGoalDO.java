package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 项目训练目标表
 * @author somnuscy
 * @since 2026/09/03
 */
@Data
@ApiModel(value = "ConfMaterialStudentGoal数据对象", description = "项目训练目标表")
public class ConfMaterialStudentGoalDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long materialId;
    /**
     * 项目名称，如：海浪智学系统研发
     */
    @ApiModelProperty("项目名称，如：海浪智学系统研发")
    private String materialName;
    /**
     * 设计ID
     */
    @ApiModelProperty("设计ID")
    private Long designId;
    /**
     * 学生ID
     */
    @ApiModelProperty("学生ID")
    private Long studentId;
    /**
     * 学生关系ID,conf_material_student_relation.id
     */
    @ApiModelProperty("学生关系ID,conf_material_student_relation.id")
    private Long relationId;
    /**
     * 训练目标内容
     */
    @ApiModelProperty("训练目标内容")
    private String goalContent;
    /**
     * 训练目标得分
     */
    @ApiModelProperty("训练目标得分")
    private String score;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;
    /**
     * 排序字段
     */
    @ApiModelProperty("排序字段")
    private Integer sortOrder;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 权限机构名称
     */
    @ApiModelProperty("权限机构名称")
    private String orgName;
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

}
