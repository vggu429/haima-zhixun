package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 导师评分历史表
 * @author somnuscy
 * @since 2026/06/04
 */
@Data
@ApiModel(value = "ConfMaterialMentorComment数据对象", description = "导师评分历史表")
public class ConfMaterialMentorCommentDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 学生关联表ID
     */
    @ApiModelProperty("学生关联表ID")
    private Long studentRelationId;
    /**
     * 项目素材ID
     */
    @ApiModelProperty("项目素材ID")
    private Long materialId;
    /**
     * 学生ID
     */
    @ApiModelProperty("学生ID")
    private Long studentId;
    /**
     * 学生姓名
     */
    @ApiModelProperty("学生姓名")
    private String studentName;
    /**
     * 导师ID
     */
    @ApiModelProperty("导师ID")
    private Long mentorId;
    /**
     * 导师姓名
     */
    @ApiModelProperty("导师姓名")
    private String mentorName;
    /**
     * 导师类型：校内导师、企业导师
     */
    @ApiModelProperty("导师类型：校内导师、企业导师")
    private String mentorType;
    /**
     * 导师评语
     */
    @ApiModelProperty("导师评语")
    private String comment;
    /**
     * 版本号
     */
    @ApiModelProperty("版本号")
    private Integer version;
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
    /**
     * conf_material_student_relation.id
     */
    @ApiModelProperty("conf_material_student_relation.id")
    private Integer materialStudentRelationId;

}
