package com.ilive.train.entity;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;
import lombok.experimental.SuperBuilder;

/**
 * 阶段附件表实体
 * @author zhachang
 * @since 2025/09/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("res_phase_file")
@ApiModel(value = "ResPhaseFile实体对象", description = "阶段附件表")
public class ResPhaseFile extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId("id")
    private String id;
    @ApiModelProperty("项目主表ID")
    @TableField("info_id")
    private String infoId;
    @ApiModelProperty("阶段ID")
    @TableField("phase_id")
    private String phaseId;
    @ApiModelProperty("文件名")
    @TableField("file_name")
    private String fileName;
    @ApiModelProperty("文件说明")
    @TableField("file_description")
    private String fileDescription;
    @ApiModelProperty("文件大小（字节）")
    @TableField("file_size")
    private Long fileSize;
    @ApiModelProperty("文件类型")
    @TableField("file_type")
    private String fileType;
    @ApiModelProperty("文件后缀（不含点号）")
    @TableField("file_extension")
    private String fileExtension;
    @ApiModelProperty("文件访问URL")
    @TableField("file_url")
    private String fileUrl;
    @ApiModelProperty("附件标记（project_material：项目资料，standard_output：标准成果物，output_template：成果物模板，task ：任务资料）")
    @TableField("file_tag")
    private String fileTag;
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    @ApiModelProperty("租户ID")
    @TableField("saas_id")
    private Long saasId;
    @ApiModelProperty("逻辑平台编码")
    @TableField("platform_code")
    private String platformCode;

}
