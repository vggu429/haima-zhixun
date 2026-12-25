package com.ilive.train.domain.dto;

import com.ilive.common.core.annotations.DateFormat;
import com.ilive.train.entity.ConfMaterialFile;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import liquibase.pro.packaged.S;
import lombok.Data;

import java.util.List;

/**
 * 项目素材基本信息表
 * @author zhachang
 * @since 2025/09/10
 */
@Data
@ApiModel(value = "ConfProjectMaterial数据传输对象", description = "项目素材基本信息表")
public class ConfProjectMaterialFileDTO extends ConfProjectMaterialDO {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    private Long id;
    /**
     * 租户ID
     */
    private Long saasId;
    /**
     * 状态（1激活，0禁用）
     */
    private String status;
    /**
     * 逻辑删除标记 (0 正常 1 删除)
     */
    private String delFlag;
    /**
     * 创建人
     */
    private String createdBy;
    /**
     * 创建时间
     */
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createdDate;
    /**
     * 最后一次修改人
     */
    private String lastModifiedBy;
    /**
     * 最后一次修改时间
     */
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String lastModifiedDate;


    private List<ConfMaterialFile> files ;

    @ApiModelProperty("文件名")
    private String fileName;

    @ApiModelProperty("文件说明")
    private String fileDescription;

    @ApiModelProperty("文件大小（字节）")
    private Long fileSize;

    @ApiModelProperty("文件类型")
    private String fileType;

    @ApiModelProperty("文件后缀（不含点号）")
    private String fileExtension;

    @ApiModelProperty("文件访问URL")
    private String fileUrl;

}
