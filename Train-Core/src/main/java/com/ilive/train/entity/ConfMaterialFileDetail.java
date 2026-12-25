package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 项目类别上传文件明细实体
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_category_file")
@ApiModel(value = "ConfMaterialFileDetail实体对象", description = "项目类别上传文件明细")
public class ConfMaterialFileDetail extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 所属项目类别ID
    */
    @ApiModelProperty("所属项目类别ID")
    @TableField("project_category_id")
    private Long projectCategoryId;
    /**
    * 文件名称，如：可行性分析报告、需求规格说明书、用户界面设计等
    */
    @ApiModelProperty("文件名称，如：可行性分析报告、需求规格说明书、用户界面设计等")
    @TableField("file_name")
    private String fileName;
    /**
    * 限制大小(单位：字节)，默认10MB
    */
    @ApiModelProperty("限制大小(单位：字节)，默认10MB")
    @TableField("limit_size")
    private Integer limitSize;
    /**
    * 是否必要，1-是，0-否
    */
    @ApiModelProperty("是否必要，1-是，0-否")
    @TableField("is_required")
    private String isRequired;
    /**
    * 是否学生可见，1-是，0-否
    */
    @ApiModelProperty("是否学生可见，1-是，0-否")
    @TableField("is_student_view")
    private String isStudentView;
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
