package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 项目基本信息表
 * @author zhachang
 * @since 2025/12/02
 */
@Data
@ApiModel(value = "ResProjectInfo数据对象", description = "项目基本信息表")
public class ResProjectInfoDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目名称
     */
    @ApiModelProperty("项目名称")
    private String projectName;
    /**
     * 应用领域
     */
    @ApiModelProperty("应用领域")
    private String applicationField;
    /**
     * 项目类型
     */
    @ApiModelProperty("项目类型")
    private String projectType;
    /**
     * 实训方式
     */
    @ApiModelProperty("实训方式")
    private String trainingMethod;
    /**
     * 实训时长（小时）
     */
    @ApiModelProperty("实训时长（小时）")
    private Integer trainingDuration;
    /**
     * 推荐人数
     */
    @ApiModelProperty("推荐人数")
    private Integer recommendCount;
    /**
     * 涉及课程
     */
    @ApiModelProperty("涉及课程")
    private String relatedCourses;
    /**
     * 设计课程id
     */
    @ApiModelProperty("设计课程id")
    private String relatedCoursesId;
    /**
     * 技能标签（逗号分隔）
     */
    @ApiModelProperty("技能标签（逗号分隔）")
    private String skillTags;
    /**
     * 项目封面图片URL
     */
    @ApiModelProperty("项目封面图片URL")
    private String projectCover;
    /**
     * 项目简介
     */
    @ApiModelProperty("项目简介")
    private String projectBrief;
    /**
     * 项目节点
     */
    @ApiModelProperty("项目节点")
    private String projectNodes;
    /**
     * 实训环境(1无环境，2代码编辑器，devops全环境)
     */
    @ApiModelProperty("实训环境(1无环境，2代码编辑器，devops全环境)")
    private String trainingEnvironment;
    /**
     * 流程状态（draft：建设中，review：待审核，reject：审核未通过，published：公开，fully_published：全域公开）
     */
    @ApiModelProperty("流程状态（draft：建设中，review：待审核，reject：审核未通过，published：公开，fully_published：全域公开）")
    private String processStatus;
    /**
     * 审核人名字
     */
    @ApiModelProperty("审核人名字")
    private String auditorName;
    /**
     * 审核人Id
     */
    @ApiModelProperty("审核人Id")
    private String auditorId;
    /**
     * 审核时间
     */
    @ApiModelProperty("审核时间")
    private LocalDateTime auditorTime;
    /**
     * 审核意见
     */
    @ApiModelProperty("审核意见")
    private String audiorOpinion;
    /**
     * 禁用用户名字
     */
    @ApiModelProperty("禁用用户名字")
    private String disabledName;
    /**
     * 禁用用户Id
     */
    @ApiModelProperty("禁用用户Id")
    private String disabledId;
    /**
     * 不通过意见
     */
    @ApiModelProperty("不通过意见")
    private String rejectOpinion;
    /**
     * 不通过时间
     */
    @ApiModelProperty("不通过时间")
    private LocalDateTime rejectTime;
    /**
     * 不通过用户
     */
    @ApiModelProperty("不通过用户")
    private String rejectName;
    /**
     * 数据权限名称
     */
    @ApiModelProperty("数据权限名称")
    private String orgName;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 截至日期
     */
    @ApiModelProperty("截至日期")
    private LocalDateTime deadlineDate;
    /**
     * 引用次数
     */
    @ApiModelProperty("引用次数")
    private Integer referenceCount;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;
    /**
     * 业务用户id
     */
    @ApiModelProperty("业务用户id")
    private Long userId;
    /**
     * 创建用户姓名
     */
    @ApiModelProperty("创建用户姓名")
    private String createdName;

}
