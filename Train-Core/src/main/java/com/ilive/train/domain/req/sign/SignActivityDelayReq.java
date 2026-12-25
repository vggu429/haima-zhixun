package com.ilive.train.domain.req.sign;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@ApiModel("签到活动延时请求")
public class SignActivityDelayReq implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("活动ID")
    private Long activityId;

    @ApiModelProperty("新的结束时间")
    private LocalDateTime endTime;
}
