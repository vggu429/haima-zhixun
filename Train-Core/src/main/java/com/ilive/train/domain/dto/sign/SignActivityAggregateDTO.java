package com.ilive.train.domain.dto.sign;

import com.ilive.train.domain.dto.ProcActivityDTO;
import com.ilive.train.domain.dto.ProcActivitySignDetailDTO;
import com.ilive.train.domain.dto.ProcActivitySignMainDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ApiModel("签到活动聚合详情")
public class SignActivityAggregateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("项目名称")
    private String materialName;

    @ApiModelProperty("活动主信息")
    private ProcActivityDTO activity;

    @ApiModelProperty("签到主配置")
    private ProcActivitySignMainDTO signMain;

    @ApiModelProperty("签到明细")
    private List<ProcActivitySignDetailDTO> details;

    @ApiModelProperty("服务端时间")
    private LocalDateTime serverTime;

    @ApiModelProperty("剩余秒数")
    private Long remainingSeconds;

    @ApiModelProperty("统计")
    private SignActivityStatsDTO stats;
}
