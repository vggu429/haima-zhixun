package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * Dify智能体配置表实体
 * @author zhachang
 * @since 2025/11/26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_dify")
@ApiModel(value = "ConfDify实体对象", description = "Dify智能体配置表")
public class ConfDify extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 智能体名称
    */
    @ApiModelProperty("智能体名称")
    @TableField("name")
    private String name;
    /**
    * 智能体别名
    */
    @ApiModelProperty("智能体别名")
    @TableField("alias")
    private String alias;
    /**
    * 智能体代码
    */
    @ApiModelProperty("智能体代码")
    @TableField("code")
    private String code;
    /**
    * 智能体Key
    */
    @ApiModelProperty("智能体Key")
    @TableField("api_key")
    private String apiKey;
    /**
    * 智能体备注
    */
    @ApiModelProperty("智能体备注")
    @TableField("remark")
    private String remark;
    /**
    * 智能体URL
    */
    @ApiModelProperty("智能体URL")
    @TableField("url")
    private String url;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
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
