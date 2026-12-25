package com.ilive.train.entity;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;
import lombok.experimental.SuperBuilder;

/**
 * 阶段角色配置表实体
 * @author zhachang
 * @since 2025/09/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_phase_role")
@ApiModel(value = "ConfPhaseRole实体对象", description = "阶段角色配置表")
public class ConfPhaseRole extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId("id")
    private String id;
    @ApiModelProperty("角色名称")
    @TableField("name")
    private String name;
    @ApiModelProperty("院系名称")
    @TableField("org_name")
    private String orgName;
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    @ApiModelProperty("描述")
    @TableField("remark")
    private String remark;
    @ApiModelProperty("形象照")
    @TableField("image")
    private String image;
    @ApiModelProperty("图标")
    @TableField("icon")
    private String icon;
    @ApiModelProperty("租户ID")
    @TableField("saas_id")
    private Long saasId;
    @ApiModelProperty("逻辑平台编码")
    @TableField("platform_code")
    private String platformCode;

}
