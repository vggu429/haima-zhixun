package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * 分数
 * @author zhachang
 * @since 2025/10/29
 */
@Data
@ApiModel(value = "ProcScoreReq", description = "分数")
public class ProcScoreDTO extends ProcStudentScoreDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Long id;
    /**
     * 数据状态（1:激活，0:禁用）
     */
    @ApiModelProperty("数据状态（1:激活，0:禁用）")
    private String status;

    /**
     * 关联phaseid
     */
    @ApiModelProperty("关联phaseid")
    private Long groupPhaseId;
}
