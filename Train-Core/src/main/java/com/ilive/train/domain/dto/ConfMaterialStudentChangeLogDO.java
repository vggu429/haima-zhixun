package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 项目学生人员变更记录表
 * @author somnuscy
 * @since 2026/08/31
 */
@Data
@ApiModel(value = "ConfMaterialStudentChangeLog数据对象", description = "项目学生人员变更记录表")
public class ConfMaterialStudentChangeLogDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long projectId;
    /**
     * 项目名称
     */
    @ApiModelProperty("项目名称")
    private String projectName;
    /**
     * 所属学生ID
     */
    @ApiModelProperty("所属学生ID")
    private Long studentId;
    /**
     * 学生学号
     */
    @ApiModelProperty("学生学号")
    private String studentNo;
    /**
     * 学生名称
     */
    @ApiModelProperty("学生名称")
    private String studentName;
    /**
     * 变更类型：1-入项，0-离项
     */
    @ApiModelProperty("变更类型：1-入项，0-离项")
    private String changeType;
    /**
     * 变更日期
     */
    @ApiModelProperty("变更日期")
    private LocalDate changeDate;
    /**
     * 关联的conf_material_student_relation表ID
     */
    @ApiModelProperty("关联的conf_material_student_relation表ID")
    private Long relationId;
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
