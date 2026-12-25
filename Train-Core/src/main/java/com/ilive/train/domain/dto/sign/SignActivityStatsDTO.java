package com.ilive.train.domain.dto.sign;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@ApiModel("签到统计")
public class SignActivityStatsDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("总人数")
    private Integer totalCount;

    @ApiModelProperty("已签人数")
    private Integer signedCount;

    @ApiModelProperty("未签人数")
    private Integer unsignedCount;

    @ApiModelProperty("迟到人数")
    private Integer lateCount;

    @ApiModelProperty("缺勤人数")
    private Integer absenceCount;
}
