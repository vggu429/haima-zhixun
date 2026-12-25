package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 班级项目顶部阶段表实体
 * @author zhachang
 * @since 2025/10/23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_class_module")
@ApiModel(value = "ProcClassModule实体对象", description = "班级项目顶部阶段表")
public class ProcClassModule extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId("id")
    private String id;
    /**
    * 项目id
    */
    @ApiModelProperty("项目id")
    @TableField("class_info_id")
    private String classInfoId;
    /**
    * 项目安排关联id
    */
    @ApiModelProperty("项目安排关联id")
    @TableField("arr_info_id")
    private String arrInfoId;
    /**
    * 阶段id
    */
    @ApiModelProperty("阶段id")
    @TableField("top_id")
    private String topId;
    /**
    * 排序字段
    */
    @ApiModelProperty("排序字段")
    @TableField("sort_order")
    private Integer sortOrder;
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
    @TableField(value ="platform_code", fill = FieldFill.INSERT)
    private String platformCode;

}
