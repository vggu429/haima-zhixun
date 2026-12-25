package com.ilive.train.domain.dto.dashboard;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 看板项目状态统计项
 *
 * @author group3
 * @since 2026/12/09
 */
@Data
@ApiModel(description = "看板项目状态统计项")
public class DashboardStatusStatDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("项目状态：DRAFT 建设中 / REVIEW 待审核 / REJECT 不通过 / APPROVED 通过")
    private String status;

    @ApiModelProperty("当前数量")
    private Integer count;

    @ApiModelProperty("昨日同状态数量；暂无昨日口径时为 null，前端展示「较昨日 —」")
    private Integer yesterday;
}
