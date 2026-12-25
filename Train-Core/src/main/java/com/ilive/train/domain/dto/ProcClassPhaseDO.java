package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 班级项目阶段信息表
 * @author zhachang
 * @since 2025/10/27
 */
@Data
@ApiModel(value = "ProcClassPhase数据对象", description = "班级项目阶段信息表")
public class ProcClassPhaseDO implements Serializable {

    private  static final long serialVersionUID = 1L;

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
    private String confScoreItemId;
    /**
     * 代码路径
     */
    @ApiModelProperty("代码路径")
    private String codeUrl;
    /**
     * 父节点ID
     */
    @ApiModelProperty("父节点ID")
    private String parentId;
    /**
     * 层级
     */
    @ApiModelProperty("层级")
    private Integer level;
    /**
     * 类型1：阶段，2：成果物
     */
    @ApiModelProperty("类型1：阶段，2：成果物")
    private Integer type;
    /**
     * 排序号
     */
    @ApiModelProperty("排序号")
    private Integer sortOrder;
    /**
     * 阶段名称
     */
    @ApiModelProperty("阶段名称")
    private String phaseName;
    /**
     * 学时
     */
    @ApiModelProperty("学时")
    private BigDecimal studyHours;
    /**
     * 任务描述
     */
    @ApiModelProperty("任务描述")
    private String taskDescription;
    /**
     * 阶段描述
     */
    @ApiModelProperty("阶段描述")
    private String phaseDescripion;
    /**
     * 任务类型
     */
    @ApiModelProperty("任务类型")
    private String projectType;
    /**
     * 角色
     */
    @ApiModelProperty("角色")
    private String role;
    /**
     * 能力技能点
     */
    @ApiModelProperty("能力技能点")
    private String skillPoints;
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
     * 教学安排评分维度id
     */
    @ApiModelProperty("教学安排评分维度id")
    private String arrScoreItemId;

}
