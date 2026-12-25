package com.ilive.train.entity;

import com.ilive.train.domain.validate.AddGroupPosition;
import com.ilive.train.domain.validate.UpdateGroupPosition;
import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import javax.validation.constraints.*;
import java.time.LocalDate;

/**
 * 岗位信息表实体
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_job_position")
@ApiModel(value = "ConfMaterialJobPosition实体对象", description = "岗位信息表")
public class ConfMaterialJobPosition extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 所属企业ID
    */
    @ApiModelProperty("所属企业ID")
    @TableField("enterprise_id")
    private Long enterpriseId;
    /**
    * 所属项目ID
    */
    @ApiModelProperty("所属项目ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 岗位名称，如：产品经理、全栈工程师、测试工程师
    */
    @NotBlank(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, message = "岗位名称不能为空")
    @TableField("position_name")
    private String positionName;
    /**
    * 岗位职责
    */
    @ApiModelProperty("岗位职责")
    @TableField("position_duty")
    private String positionDuty;
    /**
    * 任职要求
    */
    @ApiModelProperty("任职要求")
    @TableField("job_requirement")
    private String jobRequirement;
    /**
    * 需求数量（单位：个），如：5
    */
    @ApiModelProperty("需求数量（单位：个），如：5")
    @TableField("demand_quantity")
    private Integer demandQuantity;
    /**
    * 发布时间，年-月-日
    */
    @ApiModelProperty("发布时间，年-月-日")
    @TableField("publish_date")
    private LocalDate publishDate;
    /**
    * 截止时间，年-月-日
    */
    @ApiModelProperty("截止时间，年-月-日")
    @TableField("deadline_date")
    private LocalDate deadlineDate;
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
