package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 教学安排-实训基本信息表
 * @author zhachang
 * @since 2025/12/02
 */
@Data
@ApiModel(value = "ArrProjectInfo数据对象", description = "教学安排-实训基本信息表")
public class ArrProjectInfoDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 资源项目关联id
     */
    @ApiModelProperty("资源项目关联id")
    private String resInfoId;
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
     * 涉及课程id
     */
    @ApiModelProperty("涉及课程id")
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
     * 实训环境(1无环境，2代码编辑器，3全环境)
     */
    @ApiModelProperty("实训环境(1无环境，2代码编辑器，3全环境)")
    private String trainingEnvironment;
    /**
     * 流程状态（draft:未发布, published:已发布, running:进行中, completed:已结项, end:已归档）
     */
    @ApiModelProperty("流程状态（draft:未发布, published:已发布, running:进行中, completed:已结项, end:已归档）")
    private String processStatus;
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
     * 学期ID
     */
    @ApiModelProperty("学期ID")
    private String semesterId;
    /**
     * 学期名称
     */
    @ApiModelProperty("学期名称")
    private String semesterName;
    /**
     * 项目开始时间
     */
    @ApiModelProperty("项目开始时间")
    private LocalDateTime startDate;
    /**
     * 项目结束时间
     */
    @ApiModelProperty("项目结束时间")
    private LocalDateTime endDate;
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
     * 创建用户姓名
     */
    @ApiModelProperty("创建用户姓名")
    private String createdName;
    /**
     * 业务用户id
     */
    @ApiModelProperty("业务用户id")
    private Long userId;
    /**
     * 评分标准id
     */
    @ApiModelProperty("评分标准id")
    private Long confScoreInfoId;
    /**
     * 评分标准名称
     */
    @ApiModelProperty("评分标准名称")
    private String confSocreInfoName;

}
