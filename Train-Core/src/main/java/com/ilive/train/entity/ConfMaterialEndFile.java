package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 实战项目结项文件表实体
 * @author somnuscy
 * @since 2026/06/08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_end_file")
@ApiModel(value = "ConfMaterialEndFile实体对象", description = "实战项目结项文件表")
public class ConfMaterialEndFile extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 文件名
    */
    @ApiModelProperty("文件名")
    @TableField("file_name")
    private String fileName;
    /**
    * 文件说明
    */
    @ApiModelProperty("文件说明")
    @TableField("file_description")
    private String fileDescription;
    /**
    * 文件大小（字节）
    */
    @ApiModelProperty("文件大小（字节）")
    @TableField("file_size")
    private Long fileSize;
    /**
    * 项目素材基本信息关联
    */
    @ApiModelProperty("项目素材基本信息关联")
    @TableField("material_id")
    private Long materialId;
    /**
    * 文件类型
    */
    @ApiModelProperty("文件类型")
    @TableField("file_type")
    private String fileType;
    /**
    * 文件后缀（不含点号）
    */
    @ApiModelProperty("文件后缀（不含点号）")
    @TableField("file_extension")
    private String fileExtension;
    /**
    * 文件访问URL
    */
    @ApiModelProperty("文件访问URL")
    @TableField("file_url")
    private String fileUrl;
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
    /**
    * 排序字段
    */
    @ApiModelProperty("排序字段")
    @TableField("sort_order")
    private Integer sortOrder;
    /**
    * 所属项目类别明细ID
    */
    @ApiModelProperty("所属项目类别明细ID")
    @TableField("project_category_detail_id")
    private Long projectCategoryDetailId;
    /**
    * 是否必要，字典：1-是、0-否
    */
    @ApiModelProperty("是否必要，字典：1-是、0-否")
    @TableField("is_required")
    private String isRequired;
    /**
    * proc_project_material_process.id
    */
    @ApiModelProperty("proc_project_material_process.id")
    @TableField("material_process_id")
    private Long materialProcessId;
    /**
    * 文件标记
    */
    @ApiModelProperty("文件标记")
    @TableField("file_tag")
    private String fileTag;

}
