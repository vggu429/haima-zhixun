package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 常用评语配置表实体
 * @author somnuscy
 * @since 2026/06/04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_common_phrase")
@ApiModel(value = "ConfCommonPhrase实体对象", description = "常用评语配置表")
public class ConfCommonPhrase extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 评语内容
    */
    @ApiModelProperty("评语内容")
    @TableField("phrase_content")
    private String phraseContent;
    /**
    * 分类（
    */
    @ApiModelProperty("分类（")
    @TableField("category")
    private String category;
    /**
    * 排序号
    */
    @ApiModelProperty("排序号")
    @TableField("sort_order")
    private Integer sortOrder;
    /**
    * 是否系统预设（1系统预设/0用户自定义）
    */
    @ApiModelProperty("是否系统预设（1系统预设/0用户自定义）")
    @TableField("is_system")
    private String isSystem;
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
