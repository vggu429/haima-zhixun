package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 项目素材子流程状态流转表实体
 * @author zhachang
 * @since 2026/06/03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_project_material_process")
@ApiModel(value = "ProcProjectMaterialProcess实体对象", description = "项目素材子流程状态流转表")
public class ProcProjectMaterialProcess extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 项目素材ID,关联conf_project_material.id
     */
    @ApiModelProperty("项目素材ID,关联conf_project_material.id")
    @TableField("material_id")
    private Long materialId;

    /**
     * 项目过程状态,字典:0实施中、1实施完成、2待结项、3已驳回、4结项中、5已结项
     */
    @ApiModelProperty("项目过程状态,字典:0实施中、1实施完成、2待结项、3已驳回、4结项中、5已结项")
    @TableField("process_status")
    private String processStatus;

    /**
     * 项目评价评分,范围0.0-5.0,如4.0
     */
    @ApiModelProperty("项目评价评分,范围0.0-5.0,如4.0")
    @TableField("evaluation_score")
    private BigDecimal evaluationScore;

    /**
     * 评价与建议内容,最多500字
     */
    @ApiModelProperty("评价与建议内容,最多500字")
    @TableField("evaluation_content")
    private String evaluationContent;

    /**
     * 评价人用户ID
     */
    @ApiModelProperty("评价人用户ID")
    @TableField("evaluation_user_id")
    private String evaluationUserId;

    /**
     * 评价人姓名
     */
    @ApiModelProperty("评价人姓名")
    @TableField("evaluation_user_name")
    private String evaluationUserName;

    /**
     * 评价时间
     */
    @ApiModelProperty("评价时间")
    @TableField("evaluation_time")
    private LocalDateTime evaluationTime;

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
}
