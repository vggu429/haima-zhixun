package com.ilive.train.entity;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;
import lombok.experimental.SuperBuilder;

/**
 * 任务类型配置表实体
 * @author zhachang
 * @since 2025/09/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_task_type")
@ApiModel(value = "ConfTaskType实体对象", description = "任务类型配置表")
public class ConfTaskType extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId("id")
    private String id;
    @ApiModelProperty("任务类型名称")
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
    @ApiModelProperty("描述")
    @TableField("remark")
    private String remark;
    @ApiModelProperty("任务分类")
    @TableField("type")
    private String type;
    @ApiModelProperty("院系名称")
    @TableField("org_name")
    private String orgName;

}
