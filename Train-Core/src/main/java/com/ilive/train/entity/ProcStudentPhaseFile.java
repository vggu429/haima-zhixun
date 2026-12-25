package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 学生任务阶段附件表实体
 * @author zhachang
 * @since 2025/10/28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_student_phase_file")
@ApiModel(value = "ProcStudentPhaseFile实体对象", description = "学生任务阶段附件表")
public class ProcStudentPhaseFile extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 班级项目主表ID
    */
    @ApiModelProperty("班级项目主表ID")
    @TableField("student_info_id")
    private Long studentInfoId;
    /**
    * 班级项目主表ID
    */
    @ApiModelProperty("班级项目主表ID")
    @TableField("group_info_id")
    private String groupInfoId;
    /**
    * 教学安排项目主表ID
    */
    @ApiModelProperty("教学安排项目主表ID")
    @TableField("class_info_id")
    private String classInfoId;
    /**
    * 阶段ID
    */
    @ApiModelProperty("阶段ID")
    @TableField("phase_id")
    private Long phaseId;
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
    * 附件标记（project_material：项目资料，standard_output：标准成果物，output_template：成果物模板，task ：任务资料）
    */
    @ApiModelProperty("附件标记（project_material：项目资料，standard_output：标准成果物，output_template：成果物模板，task ：任务资料）")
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

}
