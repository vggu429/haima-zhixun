package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 阶段任务节点（两层结构：阶段 → 子任务）
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@ApiModel(value = "阶段任务节点", description = "阶段任务两层结构：阶段 → 子任务，含完成状态")
public class PhaseTaskDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("任务ID")
    private String id;

    @ApiModelProperty("父节点ID（任务指向所属阶段）")
    private String parentId;

    @ApiModelProperty("层级：1 阶段 / 2 任务")
    private Integer level;

    @ApiModelProperty("排序号")
    private Integer sortOrder;

    @ApiModelProperty("任务名称")
    private String name;

    /** 完成状态：DONE 已完成 / DOING 进行中 / TODO 待开始 / REJECT 已驳回 */
    @ApiModelProperty("完成状态：DONE 已完成 / DOING 进行中 / TODO 待开始 / REJECT 已驳回")
    private String status;

    // ===== 阶段字段 =====
    @ApiModelProperty("建议学时（阶段）")
    private BigDecimal studyHours;

    @ApiModelProperty("阶段描述 / 阶段讲解（阶段）")
    private String phaseDescription;

    @ApiModelProperty("阶段成果物（阶段）")
    private String deliverable;

    // ===== 任务字段 =====
    @ApiModelProperty("任务描述（任务）")
    private String taskDescription;

    @ApiModelProperty("任务类型（任务）")
    private String taskType;

    @ApiModelProperty("角色（任务）")
    private String role;

    @ApiModelProperty("能力技能点（任务）")
    private String skillPoints;

    @ApiModelProperty("成果物模板地址（任务）")
    private String resultTemplateUrl;

    @ApiModelProperty("子任务")
    private List<PhaseTaskDTO> children;
}
