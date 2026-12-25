package com.ilive.train.entity;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;
import lombok.experimental.SuperBuilder;

/**
 * 能力技能点配置表实体
 * @author zhachang
 * @since 2025/09/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_skill_point")
@ApiModel(value = "ConfSkillPoint实体对象", description = "能力技能点配置表")
public class ConfSkillPoint extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId("id")
    private String id;
    @ApiModelProperty("技能点名称")
    @TableField("name")
    private String name;
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    @ApiModelProperty("租户ID")
    @TableField("saas_id")
    private Long saasId;
    @ApiModelProperty("逻辑平台编码")
    @TableField("platform_code")
    private String platformCode;

}
