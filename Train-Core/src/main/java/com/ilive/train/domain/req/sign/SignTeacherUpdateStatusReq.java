package com.ilive.train.domain.req.sign;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
@ApiModel("教师改签请求")
public class SignTeacherUpdateStatusReq implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("签到明细ID")
    private Long detailId;

    @ApiModelProperty("签到状态")
    private Integer detailStatus;

    @ApiModelProperty("备注")
    private String memo;
}
