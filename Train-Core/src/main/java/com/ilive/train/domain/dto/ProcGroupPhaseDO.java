package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 分组项目阶段信息表
 * @author zhachang
 * @since 2025/11/17
 */
@Data
@ApiModel(value = "ProcGroupPhase数据对象", description = "分组项目阶段信息表")
public class ProcGroupPhaseDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 班级项目主表ID
     */
    @ApiModelProperty("班级项目主表ID")
    private Long groupInfoId;
    /**
     * 班级项目主表ID
     */
    @ApiModelProperty("班级项目主表ID")
    private String classInfoId;
    /**
     * 教学安排项目主表ID
     */
    @ApiModelProperty("教学安排项目主表ID")
    private String arrInfoId;
    /**
     * 教学资源项目项目主表ID
     */
    @ApiModelProperty("教学资源项目项目主表ID")
    private String resInfoId;
    /**
     * 评分维度id
     */
    @ApiModelProperty("评分维度id")
    private String arrScoreItemId;
    /**
     * 父节点ID
     */
    @ApiModelProperty("父节点ID")
    private Long parentId;
    /**
     * 任务用时
     */
    @ApiModelProperty("任务用时")
    private String workHours;
    /**
     * 源码路径
     */
    @ApiModelProperty("源码路径")
    private String sourcePath;
    /**
     * 访问路径
     */
    @ApiModelProperty("访问路径")
    private String accessPath;
    /**
     * 开始时间
     */
    @ApiModelProperty("开始时间")
    private LocalDateTime startDate;
    /**
     * 结束时间
     */
    @ApiModelProperty("结束时间")
    private LocalDateTime endDate;
    /**
     * 流程状态（0:未开始，1:进行中,2：待评阅,3:未通过,4已完成,-1已取消）
     */
    @ApiModelProperty("流程状态（0:未开始，1:进行中,2：待评阅,3:未通过,4已完成,-1已取消）")
    private String processStatus;
    /**
     * 延期状态（1:延期, 0:正常）
     */
    @ApiModelProperty("延期状态（1:延期, 0:正常）")
    private String delayStatus;
    /**
     * 排序号
     */
    @ApiModelProperty("排序号")
    private Integer sortOrder;
    /**
     * 关联班级的阶段id
     */
    @ApiModelProperty("关联班级的阶段id")
    private String classPhaseId;
    /**
     * 关联班级的阶段父id
     */
    @ApiModelProperty("关联班级的阶段父id")
    private String classPhaseParentId;
    /**
     * 关联教学安排资源项目阶段id
     */
    @ApiModelProperty("关联教学安排资源项目阶段id")
    private String arrPhaseId;
    /**
     * 关联教学安排资源项目阶段父id
     */
    @ApiModelProperty("关联教学安排资源项目阶段父id")
    private String arrPhaseParentId;
    /**
     * 关联资源项目阶段id
     */
    @ApiModelProperty("关联资源项目阶段id")
    private String resPhaseId;
    /**
     * 关联资源项目阶段父id
     */
    @ApiModelProperty("关联资源项目阶段父id")
    private String resPhaseParentId;
    /**
     * 路径
     */
    @ApiModelProperty("路径")
    private String path;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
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
     * 提交答案时间
     */
    @ApiModelProperty("提交答案时间")
    private LocalDateTime answerSubmitTime;
    /**
     * 提交答案用户StudentID
     */
    @ApiModelProperty("提交答案用户StudentID")
    private String answerSubmitStudentId;
    /**
     * 提交答案用户ID
     */
    @ApiModelProperty("提交答案用户ID")
    private String answerSubmitUserId;
    /**
     * 提交答案用户名称
     */
    @ApiModelProperty("提交答案用户名称")
    private String answerSubmitUserName;
    /**
     * 分数
     */
    @ApiModelProperty("分数")
    private String score;
    /**
     * 负责人姓名
     */
    @ApiModelProperty("负责人姓名")
    private String responsiblePerson;
    /**
     * 负责人用户ID
     */
    @ApiModelProperty("负责人用户ID")
    private String responsibleUserId;
    /**
     * 负责人StudentID
     */
    @ApiModelProperty("负责人StudentID")
    private String responsibleStudentId;
    /**
     * 学时
     */
    @ApiModelProperty("学时")
    private BigDecimal studyHours;
    /**
     * 0未打分1已打分
     */
    @ApiModelProperty("0未打分1已打分")
    private String scoreFlag;
    /**
     * ai评阅内容
     */
    @ApiModelProperty("ai评阅内容")
    private String reviewContent;
    /**
     * 是否是ai评阅
     */
    @ApiModelProperty("是否是ai评阅")
    private String isAiReview;
    /**
     * 代码路径
     */
    @ApiModelProperty("代码路径")
    private String codeUrl;

}
