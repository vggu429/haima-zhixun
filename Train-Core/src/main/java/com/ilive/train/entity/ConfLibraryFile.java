package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 资料库文件表实体
 * @author zhachang
 * @since 2025/09/19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_library_file")
@ApiModel(value = "ConfLibraryFile实体对象", description = "资料库文件表")
public class ConfLibraryFile extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    /**
    * 主键
    */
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
    * 数据权限名称
    */
    @ApiModelProperty("数据权限名称")
    @TableField("org_name")
    private String orgName;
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
    @TableField("saas_id")
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField("platform_code")
    private String platformCode;

}
