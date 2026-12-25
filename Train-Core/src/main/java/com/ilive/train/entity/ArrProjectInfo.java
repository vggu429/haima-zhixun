package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * 教学安排-实训基本信息表实体
 * @author zhachang
 * @since 2025/12/02
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("arr_project_info")
@ApiModel(value = "ArrProjectInfo实体对象", description = "教学安排-实训基本信息表")
public class ArrProjectInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId("id")
    private String id;
    /**
    * 资源项目关联id
    */
    @ApiModelProperty("资源项目关联id")
    @TableField("res_info_id")
    private String resInfoId;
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
    * 涉及课程id
    */
    @ApiModelProperty("涉及课程id")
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
    * 实训环境(1无环境，2代码编辑器，3全环境)
    */
    @ApiModelProperty("实训环境(1无环境，2代码编辑器，3全环境)")
    @TableField("training_environment")
    private String trainingEnvironment;
    /**
    * 流程状态（draft:未发布, published:已发布, running:进行中, completed:已结项, end:已归档）
    */
    @ApiModelProperty("流程状态（draft:未发布, published:已发布, running:进行中, completed:已结项, end:已归档）")
    @TableField("process_status")
    private String processStatus;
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
    * 学期ID
    */
    @ApiModelProperty("学期ID")
    @TableField("semester_id")
    private String semesterId;
    /**
    * 学期名称
    */
    @ApiModelProperty("学期名称")
    @TableField("semester_name")
    private String semesterName;
    /**
    * 项目开始时间
    */
    @ApiModelProperty("项目开始时间")
    @TableField("start_date")
    private LocalDateTime startDate;
    /**
    * 项目结束时间
    */
    @ApiModelProperty("项目结束时间")
    @TableField("end_date")
    private LocalDateTime endDate;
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
    * 创建用户姓名
    */
    @ApiModelProperty("创建用户姓名")
    @TableField("created_name")
    private String createdName;
    /**
    * 业务用户id
    */
    @ApiModelProperty("业务用户id")
    @TableField("user_id")
    private Long userId;
    /**
    * 评分标准id
    */
    @ApiModelProperty("评分标准id")
    @TableField("conf_score_info_id")
    private Long confScoreInfoId;
    /**
    * 评分标准名称
    */
    @ApiModelProperty("评分标准名称")
    @TableField("conf_socre_info_name")
    private String confSocreInfoName;

}
