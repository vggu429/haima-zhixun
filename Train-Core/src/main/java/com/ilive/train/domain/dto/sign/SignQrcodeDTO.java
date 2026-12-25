package com.ilive.train.domain.dto.sign;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@ApiModel("签到二维码")
public class SignQrcodeDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("活动ID")
    private Long activityId;

    @ApiModelProperty("二维码内容")
    private String content;

    @ApiModelProperty("过期时间")
    private LocalDateTime expireTime;

    @ApiModelProperty("刷新秒数")
    private Integer refreshSeconds;
}
