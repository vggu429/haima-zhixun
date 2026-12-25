package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 班级项目阶段信息表实体
 * @author zhachang
 * @since 2025/10/27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_class_phase")
@ApiModel(value = "ProcClassPhase实体对象", description = "班级项目阶段信息表")
public class ProcClassPhase extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId("id")
    private String id;
    /**
    * 班级项目主表ID
    */
    @ApiModelProperty("班级项目主表ID")
    @TableField("class_info_id")
    private String classInfoId;
    /**
    * 教学安排项目主表ID
    */
    @ApiModelProperty("教学安排项目主表ID")
    @TableField("arr_info_id")
    private String arrInfoId;
    /**
    * 教学资源项目项目主表ID
    */
    @ApiModelProperty("教学资源项目项目主表ID")
    @TableField("res_info_id")
    private String resInfoId;
    /**
    * 评分维度id
    */
    @ApiModelProperty("评分维度id")
    @TableField("conf_score_item_id")
    private String confScoreItemId;
    /**
    * 代码路径
    */
    @ApiModelProperty("代码路径")
    @TableField("code_url")
    private String codeUrl;
    /**
    * 父节点ID
    */
    @ApiModelProperty("父节点ID")
    @TableField("parent_id")
    private String parentId;
    /**
    * 层级
    */
    @ApiModelProperty("层级")
    @TableField("level")
    private Integer level;
    /**
    * 类型1：阶段，2：成果物
    */
    @ApiModelProperty("类型1：阶段，2：成果物")
    @TableField("type")
    private Integer type;
    /**
    * 排序号
    */
    @ApiModelProperty("排序号")
    @TableField("sort_order")
    private Integer sortOrder;
    /**
    * 阶段名称
    */
    @ApiModelProperty("阶段名称")
    @TableField("phase_name")
    private String phaseName;
    /**
    * 学时
    */
    @ApiModelProperty("学时")
    @TableField("study_hours")
    private BigDecimal studyHours;
    /**
    * 任务描述
    */
    @ApiModelProperty("任务描述")
    @TableField("task_description")
    private String taskDescription;
    /**
    * 阶段描述
    */
    @ApiModelProperty("阶段描述")
    @TableField("phase_descripion")
    private String phaseDescripion;
    /**
    * 任务类型
    */
    @ApiModelProperty("任务类型")
    @TableField("project_type")
    private String projectType;
    /**
    * 角色
    */
    @ApiModelProperty("角色")
    @TableField("role")
    private String role;
    /**
    * 能力技能点
    */
    @ApiModelProperty("能力技能点")
    @TableField("skill_points")
    private String skillPoints;
    /**
    * 关联教学安排资源项目阶段id
    */
    @ApiModelProperty("关联教学安排资源项目阶段id")
    @TableField("arr_phase_id")
    private String arrPhaseId;
    /**
    * 关联教学安排资源项目阶段父id
    */
    @ApiModelProperty("关联教学安排资源项目阶段父id")
    @TableField("arr_phase_parent_id")
    private String arrPhaseParentId;
    /**
    * 关联资源项目阶段id
    */
    @ApiModelProperty("关联资源项目阶段id")
    @TableField("res_phase_id")
    private String resPhaseId;
    /**
    * 关联资源项目阶段父id
    */
    @ApiModelProperty("关联资源项目阶段父id")
    @TableField("res_phase_parent_id")
    private String resPhaseParentId;
    /**
    * 路径
    */
    @ApiModelProperty("路径")
    @TableField("path")
    private String path;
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
    * 开始时间
    */
    @ApiModelProperty("开始时间")
    @TableField("start_date")
    private LocalDateTime startDate;
    /**
    * 结束时间
    */
    @ApiModelProperty("结束时间")
    @TableField("end_date")
    private LocalDateTime endDate;
    /**
    * 教学安排评分维度id
    */
    @ApiModelProperty("教学安排评分维度id")
    @TableField("arr_score_item_id")
    private String arrScoreItemId;

}
