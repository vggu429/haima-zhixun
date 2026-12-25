package com.ilive.train.domain.dto.dashboard;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 看板提交趋势数据点
 *
 * @author group3
 * @since 2026/12/09
 */
@Data
@ApiModel(description = "看板提交趋势数据点")
public class DashboardTrendPointDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("日期（yyyy-MM-dd）")
    private String date;

    @ApiModelProperty("当日提交项目数量")
    private Integer count;
}
