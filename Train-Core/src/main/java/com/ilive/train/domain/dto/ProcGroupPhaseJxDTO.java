package com.ilive.train.domain.dto;

import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import java.math.BigDecimal;

/**
 * 分组项目阶段信息表
 * @author zhachang
 * @since 2025/10/28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "ProcGroupPhase数据传输对象", description = "分组项目阶段信息表")
public class ProcGroupPhaseJxDTO extends ProcGroupPhaseDTO {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("任务数")
    private BigDecimal rwCnt;

    @ApiModelProperty("百分比")
    private BigDecimal percentage = new BigDecimal(100);

    private String name ;
}
