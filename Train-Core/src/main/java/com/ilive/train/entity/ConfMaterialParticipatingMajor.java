package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 实体
 * @author zhachang
 * @since 2026/04/23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_participating_major")
@ApiModel(value = "ConfMaterialParticipatingMajor实体对象", description = "")
public class ConfMaterialParticipatingMajor extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 参与专业名称,如:软件工程、数字媒体
    */
    @ApiModelProperty("参与专业名称,如:软件工程、数字媒体")
    @TableField("participating_major_name")
    private String participatingMajorName;
    /**
    * 参与学院名称,如:软件学院
    */
    @ApiModelProperty("参与学院名称,如:软件学院")
    @TableField("participating_college_name")
    private String participatingCollegeName;
    /**
    * 参与专业id
    */
    @ApiModelProperty("参与专业id")
    @TableField("participating_major_id")
    private Long participatingMajorId;
    /**
    * 参与学院id
    */
    @ApiModelProperty("参与学院id")
    @TableField("participating_college_id")
    private Long participatingCollegeId;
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
    /**
     * 项目ID
     */
    @ApiModelProperty("项目ID")
    @TableField("material_id")
    private Long materialId;
}
