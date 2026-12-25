package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import com.ilive.common.core.domain.BaseEntity;

import java.time.*;

/**
 * 项目资源主表（个人项目 / 项目广场）实体
 * @author group3
 * @since 2026/11/19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_project_resource")
public class ProjectResource extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId("id")
    private String id;
    /**
     * 项目名称
     */
    @TableField("project_title")
    private String projectTitle;
    /**
     * 应用领域（字典预留）
     */
    @TableField("field_category")
    private String fieldCategory;
    /**
     * 实训方式：PERSONAL 个人 / TEAM 团队
     */
    @TableField("practice_mode")
    private String practiceMode;
    /**
     * 实训时长（学时）
     */
    @TableField("practice_hours")
    private Integer practiceHours;
    /**
     * 涉及课程名称（逗号分隔，冗余）
     */
    @TableField("course_summary")
    private String courseSummary;
    /**
     * 涉及课程ID（逗号分隔）
     */
    @TableField("course_summary_ids")
    private String courseSummaryIds;
    /**
     * 应用技术 / 技能标签（逗号分隔，预留）
     */
    @TableField("tech_tags")
    private String techTags;
    /**
     * 项目封面图片URL
     */
    @TableField("cover_image")
    private String coverImage;
    /**
     * 项目简介（0/500）
     */
    @TableField("project_intro")
    private String projectIntro;
    /**
     * 说明视频URL（预留）
     */
    @TableField("intro_video")
    private String introVideo;
    /**
     * 教学团队（名称冗余，预留）
     */
    @TableField("team_name")
    private String teamName;
    /**
     * 实训环境：NONE 无环境 / CODE_EDITOR 代码编辑器 / DEVOPS 全流程
     */
    @TableField("practice_env")
    private String practiceEnv;
    /**
     * 公开范围：ALL 全域公开 / SCHOOL 本校公开
     */
    @TableField("public_scope")
    private String publicScope;
    /**
     * 项目状态：DRAFT 建设中 / REVIEW 待审核 / REJECT 不通过 / APPROVED 通过
     */
    @TableField("project_status")
    private String projectStatus;
    /**
     * 提交审核次数
     */
    @TableField("submit_times")
    private Integer submitTimes;
    /**
     * 审核人ID
     */
    @TableField("audit_user_id")
    private String auditUserId;
    /**
     * 审核人姓名
     */
    @TableField("audit_user_name")
    private String auditUserName;
    /**
     * 审核时间
     */
    @TableField("audit_time")
    private LocalDateTime auditTime;
    /**
     * 审核意见 / 不通过原因
     */
    @TableField("audit_remark")
    private String auditRemark;
    /**
     * 数据权限机构名称（学院名称，预留）
     */
    @TableField("org_name")
    private String orgName;
    /**
     * 数据权限编码（学院编码，预留）
     */
    @TableField("org_code")
    private String orgCode;
    /**
     * 租户ID
     */
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
     * 逻辑平台编码（如 TRAIN）
     */
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
    /**
     * 创建人业务用户ID
     */
    @TableField("creator_id")
    private Long creatorId;
    /**
     * 创建人姓名（冗余展示）
     */
    @TableField("creator_name")
    private String creatorName;

    /**
     * 引用次数（被实训编排引用的统计冗余，实训域回写；资源建设域用于热门排序）
     */
    @TableField("cite_count")
    private Integer citeCount;

}
