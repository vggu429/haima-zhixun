package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 学生常态事项附件表实体
 * @author somnuscy
 * @since 2025/10/20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_student_routine_task_file")
@ApiModel(value = "ProcStudentRoutineTaskFile实体对象", description = "学生常态事项附件表")
public class ProcStudentRoutineTaskFile extends BaseEntity {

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
    * 学生常态事项信息ID
    */
    @ApiModelProperty("学生常态事项信息ID")
    @TableField("routine_task_id")
    private Long routineTaskId;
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
    * 附件标记（task ：任务资料）
    */
    @ApiModelProperty("附件标记（task ：任务资料）")
    @TableField("file_tag")
    private String fileTag;
    /**
    * 排序字段
    */
    @ApiModelProperty("排序字段")
    @TableField("sort_order")
    private Integer sortOrder;

}
