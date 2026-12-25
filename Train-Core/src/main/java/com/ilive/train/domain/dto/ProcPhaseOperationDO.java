package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 项目管理过程-任务进度操作记录表
 * @author zhachang
 * @since 2025/11/04
 */
@Data
@ApiModel(value = "ProcPhaseOperation数据对象", description = "项目管理过程-任务进度操作记录表")
public class ProcPhaseOperationDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * student_info_id
     */
    @ApiModelProperty("student_info_id")
    private Long studentInfoId;
    /**
     * group_info_id
     */
    @ApiModelProperty("group_info_id")
    private Long groupInfoId;
    /**
     * 分组任务id
     */
    @ApiModelProperty("分组任务id")
    private Long groupPhaseId;
    /**
     * 学生任务id
     */
    @ApiModelProperty("学生任务id")
    private Long studentPhaseId;
    /**
     * 班级任务id
     */
    @ApiModelProperty("班级任务id")
    private String classInfoId;
    /**
     * 审核意见
     */
    @ApiModelProperty("审核意见")
    private String opinion;
    /**
     * 操作描述
     */
    @ApiModelProperty("操作描述")
    private String operatorStatus;
    /**
     * 处理截至时间
     */
    @ApiModelProperty("处理截至时间")
    private LocalDateTime overdueTime;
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
     * 操作人
     */
    @ApiModelProperty("操作人")
    private String createdName;
    /**
     * 附件（提交时是成果物）
     */
    @ApiModelProperty("附件（提交时是成果物）")
    private String file;

}
