package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 阶段模板 DTO：一个阶段 + 其下一条任务，供新建项目步骤③默认阶段回填。
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@ApiModel(value = "PhaseTemplateDTO", description = "评分指标阶段模板")
public class PhaseTemplateDTO {

    @ApiModelProperty("阶段名称")
    private String name;

    @ApiModelProperty("建议学时")
    private Integer studyHours;

    @ApiModelProperty("阶段描述 / 阶段讲解")
    private String phaseDescription;

    @ApiModelProperty("阶段下任务模板")
    private TaskTemplate task;

    @Data
    @ApiModel(value = "TaskTemplate", description = "阶段下任务模板")
    public static class TaskTemplate {

        @ApiModelProperty("任务名称")
        private String name;

        @ApiModelProperty("任务类型")
        private String taskType;

        @ApiModelProperty("角色")
        private String role;

        @ApiModelProperty("能力技能点（逗号分隔）")
        private String skillPoints;

        @ApiModelProperty("任务描述")
        private String taskDescription;
    }
}
