package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * 项目过程记录表实体
 * @author zhachang
 * @since 2026/04/20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_process_record")
@ApiModel(value = "ConfMaterialProcessRecord实体对象", description = "项目过程记录表")
public class ConfMaterialProcessRecord extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 项目ID
    */
    @ApiModelProperty("项目ID")
    @TableField("material_id")
    private Long materialId;
    /**
    * 处理时间
    */
    @ApiModelProperty("处理时间")
    @TableField("handler_time")
    private LocalDateTime handlerTime;
    /**
    * 处理阶段(项目申请/课程化设计/项目审批/项目安排)
    */
    @ApiModelProperty("处理阶段(项目申请/课程化设计/项目审批/项目安排)")
    @TableField("process_name")
    private String processName;
    /**
    * 操作
    */
    @ApiModelProperty("操作")
    @TableField("operation_type")
    private String operationType;
    /**
    * 处理人姓名
    */
    @ApiModelProperty("处理人姓名")
    @TableField("handler_name")
    private String handlerName;
    /**
    * 处理人单位
    */
    @ApiModelProperty("处理人单位")
    @TableField("handler_unit")
    private String handlerUnit;
    /**
    * 处理意见
    */
    @ApiModelProperty("处理意见")
    @TableField("process_opinion")
    private String processOpinion;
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
