package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import java.io.Serializable;

import java.time.*;

/**
 * 项目资源主表（个人项目 / 项目广场）
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "ProjectResource数据对象", description = "项目资源主表（个人项目 / 项目广场）")
public class ProjectResourceDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目名称
     */
    @ApiModelProperty("项目名称")
    @NotBlank(message = "项目名称不能为空")
    @Size(max = 64, message = "项目名称最多 64 个字符")
    private String projectTitle;
    /**
     * 应用领域（字典预留）
     */
    @ApiModelProperty("应用领域（字典预留）")
    @Size(max = 50, message = "应用领域最多 50 个字符")
    private String fieldCategory;
    /**
     * 实训方式：PERSONAL 个人 / TEAM 团队
     */
    @ApiModelProperty("实训方式：PERSONAL 个人 / TEAM 团队")
    @Size(max = 20, message = "实训方式最多 20 个字符")
    private String practiceMode;
    /**
     * 实训时长（学时）
     */
    @ApiModelProperty("实训时长（学时）")
    @Min(value = 0, message = "实训时长不能为负数")
    private Integer practiceHours;
    /**
     * 涉及课程名称（逗号分隔，冗余）
     */
    @ApiModelProperty("涉及课程名称（逗号分隔，冗余）")
    private String courseSummary;
    /**
     * 涉及课程ID（逗号分隔）
     */
    @ApiModelProperty("涉及课程ID（逗号分隔）")
    private String courseSummaryIds;
    /**
     * 应用技术 / 技能标签（逗号分隔，预留）
     */
    @ApiModelProperty("应用技术 / 技能标签（逗号分隔，预留）")
    @Size(max = 500, message = "技术标签最多 500 个字符")
    private String techTags;
    /**
     * 项目封面图片URL
     */
    @ApiModelProperty("项目封面图片URL")
    @Size(max = 500, message = "封面地址最多 500 个字符")
    private String coverImage;
    /**
     * 项目简介（0/500）
     */
    @ApiModelProperty("项目简介（0/500）")
    @Size(max = 500, message = "项目简介最多 500 个字符")
    private String projectIntro;
    /**
     * 说明视频URL（预留）
     */
    @ApiModelProperty("说明视频URL（预留）")
    @Size(max = 500, message = "视频地址最多 500 个字符")
    private String introVideo;
    /**
     * 教学团队（名称冗余，预留）
     */
    @ApiModelProperty("教学团队（名称冗余，预留）")
    @Size(max = 200, message = "教学团队最多 200 个字符")
    private String teamName;
    /**
     * 实训环境：NONE 无环境 / CODE_EDITOR 代码编辑器 / DEVOPS 全流程
     */
    @ApiModelProperty("实训环境：NONE 无环境 / CODE_EDITOR 代码编辑器 / DEVOPS 全流程")
    @Size(max = 20, message = "实训环境最多 20 个字符")
    private String practiceEnv;
    /**
     * 公开范围：ALL 全域公开 / SCHOOL 本校公开
     */
    @ApiModelProperty("公开范围：ALL 全域公开 / SCHOOL 本校公开")
    @Size(max = 16, message = "公开范围最多 16 个字符")
    private String publicScope;
    /**
     * 项目状态：DRAFT 建设中 / REVIEW 待审核 / REJECT 不通过 / APPROVED 通过
     */
    @ApiModelProperty("项目状态：DRAFT 建设中 / REVIEW 待审核 / REJECT 不通过 / APPROVED 通过")
    private String projectStatus;
    /**
     * 提交审核次数
     */
    @ApiModelProperty("提交审核次数")
    private Integer submitTimes;
    /**
     * 审核人ID
     */
    @ApiModelProperty("审核人ID")
    private String auditUserId;
    /**
     * 审核人姓名
     */
    @ApiModelProperty("审核人姓名")
    private String auditUserName;
    /**
     * 审核时间
     */
    @ApiModelProperty("审核时间")
    private LocalDateTime auditTime;
    /**
     * 审核意见 / 不通过原因
     */
    @ApiModelProperty("审核意见 / 不通过原因")
    private String auditRemark;
    /**
     * 数据权限机构名称（学院名称，预留）
     */
    @ApiModelProperty("数据权限机构名称（学院名称，预留）")
    private String orgName;
    /**
     * 数据权限编码（学院编码，预留）
     */
    @ApiModelProperty("数据权限编码（学院编码，预留）")
    private String orgCode;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 逻辑平台编码（如 TRAIN）
     */
    @ApiModelProperty("逻辑平台编码（如 TRAIN）")
    private String platformCode;
    /**
     * 创建人业务用户ID
     */
    @ApiModelProperty("创建人业务用户ID")
    private Long creatorId;
    /**
     * 创建人姓名（冗余展示）
     */
    @ApiModelProperty("创建人姓名（冗余展示）")
    private String creatorName;

    /**
     * 引用次数（统计冗余，列表/广场展示与排序用）
     */
    @ApiModelProperty("引用次数")
    private Integer citeCount;

}
