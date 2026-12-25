package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 班级项目附件表实体
 * @author somnuscy
 * @since 2025/10/20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_class_file")
@ApiModel(value = "ProcClassFile实体对象", description = "班级项目附件表")
public class ProcClassFile extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId("id")
    private Long id;
    /**
    * 项目主表ID
    */
    @ApiModelProperty("项目主表ID")
    @TableField("class_info_id")
    private String classInfoId;
    /**
    * 教学安排项目主表ID
    */
    @ApiModelProperty("教学安排项目主表ID")
    @TableField("arr_info_id")
    private String arrInfoId;
    /**
    * 教学资源项目项目主表ID
    */
    @ApiModelProperty("教学资源项目项目主表ID")
    @TableField("res_info_id")
    private String resInfoId;
    /**
    * 资源项目附件id
    */
    @ApiModelProperty("资源项目附件id")
    @TableField("ref_file_id")
    private String refFileId;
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
    * 附件标记（project_material：项目资料）
    */
    @ApiModelProperty("附件标记（project_material：项目资料）")
    @TableField("file_tag")
    private String fileTag;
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
    * 删除标记 0-允许 1-不允许
    */
    @ApiModelProperty("删除标记 0-允许 1-不允许")
    @TableField("allowed_del_flag")
    private String allowedDelFlag;
}
