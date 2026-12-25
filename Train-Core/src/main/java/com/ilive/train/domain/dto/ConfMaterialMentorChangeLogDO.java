package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 导师项目变更记录表
 * @author somnuscy
 * @since 2026/08/03
 */
@Data
@ApiModel(value = "ConfMaterialMentorChangeLog数据对象", description = "导师项目变更记录表")
public class ConfMaterialMentorChangeLogDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 关联的关系表ID（conf_material_mentor_relation.id）
     */
    @ApiModelProperty("关联的关系表ID（conf_material_mentor_relation.id）")
    private Long relationId;
    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long materialId;
    /**
     * 所属导师ID
     */
    @ApiModelProperty("所属导师ID")
    private Long mentorId;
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
     * 操作人ID
     */
    @ApiModelProperty("操作人ID")
    private Long operatorId;
    /**
     * 操作人姓名
     */
    @ApiModelProperty("操作人姓名")
    private String operatorName;
    /**
     * 操作时间（精确到秒）
     */
    @ApiModelProperty("操作时间（精确到秒）")
    private LocalDateTime operationTime;
    /**
     * 备注说明（离项原因、入项说明等）
     */
    @ApiModelProperty("备注说明（离项原因、入项说明等）")
    private String remark;
    /**
     * 项目名称（冗余字段，便于查询）
     */
    @ApiModelProperty("项目名称（冗余字段，便于查询）")
    private String materiaName;
    /**
     * 导师名称（冗余字段，便于查询）
     */
    @ApiModelProperty("导师名称（冗余字段，便于查询）")
    private String mentorName;
    /**
     * 导师工号（冗余字段，便于查询）
     */
    @ApiModelProperty("导师工号（冗余字段，便于查询）")
    private String mentorNo;
    /**
     * 导师类型，字典：企业导师，校聘共用导师，双师型项目导师，双师型教师
     */
    @ApiModelProperty("导师类型，字典：企业导师，校聘共用导师，双师型项目导师，双师型教师")
    private String mentorType;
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
