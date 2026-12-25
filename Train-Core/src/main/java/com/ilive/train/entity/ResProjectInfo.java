package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * 项目基本信息表实体
 * @author zhachang
 * @since 2025/12/02
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("res_project_info")
@ApiModel(value = "ResProjectInfo实体对象", description = "项目基本信息表")
public class ResProjectInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId("id")
    private String id;
    /**
    * 项目名称
    */
    @ApiModelProperty("项目名称")
    @TableField("project_name")
    private String projectName;
    /**
    * 应用领域
    */
    @ApiModelProperty("应用领域")
    @TableField("application_field")
    private String applicationField;
    /**
    * 项目类型
    */
    @ApiModelProperty("项目类型")
    @TableField("project_type")
    private String projectType;
    /**
    * 实训方式
    */
    @ApiModelProperty("实训方式")
    @TableField("training_method")
    private String trainingMethod;
    /**
    * 实训时长（小时）
    */
    @ApiModelProperty("实训时长（小时）")
    @TableField("training_duration")
    private Integer trainingDuration;
    /**
    * 推荐人数
    */
    @ApiModelProperty("推荐人数")
    @TableField("recommend_count")
    private Integer recommendCount;
    /**
    * 涉及课程
    */
    @ApiModelProperty("涉及课程")
    @TableField("related_courses")
    private String relatedCourses;
    /**
    * 设计课程id
    */
    @ApiModelProperty("设计课程id")
    @TableField("related_courses_id")
    private String relatedCoursesId;
    /**
    * 技能标签（逗号分隔）
    */
    @ApiModelProperty("技能标签（逗号分隔）")
    @TableField("skill_tags")
    private String skillTags;
    /**
    * 项目封面图片URL
    */
    @ApiModelProperty("项目封面图片URL")
    @TableField("project_cover")
    private String projectCover;
    /**
    * 项目简介
    */
    @ApiModelProperty("项目简介")
    @TableField("project_brief")
    private String projectBrief;
    /**
    * 项目节点
    */
    @ApiModelProperty("项目节点")
    @TableField("project_nodes")
    private String projectNodes;
    /**
    * 实训环境(1无环境，2代码编辑器，devops全环境)
    */
    @ApiModelProperty("实训环境(1无环境，2代码编辑器，devops全环境)")
    @TableField("training_environment")
    private String trainingEnvironment;
    /**
    * 流程状态（draft：建设中，review：待审核，reject：审核未通过，published：公开，fully_published：全域公开）
    */
    @ApiModelProperty("流程状态（draft：建设中，review：待审核，reject：审核未通过，published：公开，fully_published：全域公开）")
    @TableField("process_status")
    private String processStatus;
    /**
    * 审核人名字
    */
    @ApiModelProperty("审核人名字")
    @TableField("auditor_name")
    private String auditorName;
    /**
    * 审核人Id
    */
    @ApiModelProperty("审核人Id")
    @TableField("auditor_id")
    private String auditorId;
    /**
    * 审核时间
    */
    @ApiModelProperty("审核时间")
    @TableField("auditor_time")
    private LocalDateTime auditorTime;
    /**
    * 审核意见
    */
    @ApiModelProperty("审核意见")
    @TableField("audior_opinion")
    private String audiorOpinion;
    /**
    * 禁用用户名字
    */
    @ApiModelProperty("禁用用户名字")
    @TableField("disabled_name")
    private String disabledName;
    /**
    * 禁用用户Id
    */
    @ApiModelProperty("禁用用户Id")
    @TableField("disabled_id")
    private String disabledId;
    /**
    * 不通过意见
    */
    @ApiModelProperty("不通过意见")
    @TableField("reject_opinion")
    private String rejectOpinion;
    /**
    * 不通过时间
    */
    @ApiModelProperty("不通过时间")
    @TableField("reject_time")
    private LocalDateTime rejectTime;
    /**
    * 不通过用户
    */
    @ApiModelProperty("不通过用户")
    @TableField("reject_name")
    private String rejectName;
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
    * 截至日期
    */
    @ApiModelProperty("截至日期")
    @TableField("deadline_date")
    private LocalDateTime deadlineDate;
    /**
    * 引用次数
    */
    @ApiModelProperty("引用次数")
    @TableField("reference_count")
    private Integer referenceCount;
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
    * 业务用户id
    */
    @ApiModelProperty("业务用户id")
    @TableField("user_id")
    private Long userId;
    /**
    * 创建用户姓名
    */
    @ApiModelProperty("创建用户姓名")
    @TableField("created_name")
    private String createdName;

}
