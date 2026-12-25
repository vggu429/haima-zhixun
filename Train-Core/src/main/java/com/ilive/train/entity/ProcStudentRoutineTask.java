package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 学生常态事项信息表实体
 * @author somnuscy
 * @since 2025/10/20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_student_routine_task")
@ApiModel(value = "ProcStudentRoutineTask实体对象", description = "学生常态事项信息表")
public class ProcStudentRoutineTask extends BaseEntity {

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
    @TableField("class_info_id")
    private String classInfoId;
    /**
     * 分组项目主表ID
     */
    @ApiModelProperty("分组项目主表ID")
    @TableField("group_info_id")
    private Long groupInfoId;
    /**
     * 学生项目主表ID
     */
    @ApiModelProperty("学生项目主表ID")
    @TableField("student_info_id")
    private Long studentInfoId;

    /**
     * 学生student_id
     */
    @ApiModelProperty("学生student_id")
    @TableField("student_id")
    private Long studentId;
    /**
     * 学生user_id
     */
    @ApiModelProperty("学生user_id")
    @TableField("student_user_id")
    private Long studentUserId;
    /**
     * 学生名字
     */
    @ApiModelProperty("学生名字")
    @TableField("student_name")
    private String studentName;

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
    * 关联事项配置id
    */
    @ApiModelProperty("关联事项配置id")
    @TableField("config_routine_task_id")
    private Long configRoutineTaskId;
    /**
    * 关联实训资料地址
    */
    @ApiModelProperty("关联实训资料地址")
    @TableField("template_file_url")
    private String templateFileUrl;
    /**
    * 实训资料文件名
    */
    @ApiModelProperty("实训资料文件名")
    @TableField("template_file_name")
    private String templateFileName;
    /**
     * 提交时间
     */
    @ApiModelProperty("提交时间")
    @TableField("submit_date")
    private LocalDate submitDate;
    /**
    * 提交截止时间
    */
    @ApiModelProperty("提交截止时间")
    @TableField("submit_end_date")
    private LocalDate submitEndDate;
    /**
     * 重复周期类型：按天/周/月
     */
    @ApiModelProperty("重复周期类型：按天/周/月")
    @TableField("cycle_type")
    private String cycleType;
    /**
    * 排序号
    */
    @ApiModelProperty("排序号")
    @TableField("sort_order")
    private Integer sortOrder;
    @ApiModelProperty("事项名称")
    @TableField("routine_task_name")
    private String routineTaskName;
}
