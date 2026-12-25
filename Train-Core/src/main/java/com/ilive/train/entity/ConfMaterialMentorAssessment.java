package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 项目导师能力测评表实体
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_mentor_assessment")
@ApiModel(value = "ConfMaterialMentorAssessment实体对象", description = "项目导师能力测评表")
public class ConfMaterialMentorAssessment extends BaseEntity {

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
    * 所属导师ID
    */
    @ApiModelProperty("所属导师ID")
    @TableField("mentor_id")
    private Long mentorId;
    /**
    * 导师类型，字典：企业导师、校聘共用导师、双师型项目导师、双师型教师
    */
    @ApiModelProperty("导师类型，字典：企业导师、校聘共用导师、双师型项目导师、双师型教师")
    @TableField("mentor_type")
    private String mentorType;
    /**
    * 评分，企业发起对老师的测评结果
    */
    @ApiModelProperty("评分，企业发起对老师的测评结果")
    @TableField("score")
    private Integer score;
    /**
    * 测评结果，企业发起对老师的测评结果
    */
    @ApiModelProperty("测评结果，企业发起对老师的测评结果")
    @TableField("assessment_result")
    private String assessmentResult;
    /**
    * 评语，企业发起对老师的测评结果
    */
    @ApiModelProperty("评语，企业发起对老师的测评结果")
    @TableField("comment")
    private String comment;
    /**
    * 备注
    */
    @ApiModelProperty("备注")
    @TableField("remark")
    private String remark;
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
