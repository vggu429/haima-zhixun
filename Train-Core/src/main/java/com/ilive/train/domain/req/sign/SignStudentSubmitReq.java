package com.ilive.train.domain.req.sign;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@ApiModel("学生签到请求")
public class SignStudentSubmitReq implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("活动ID")
    private Long activityId;

    @ApiModelProperty("二维码内容")
    private String qrcode;

    @ApiModelProperty("手势内容")
    private String gestureContent;

    @ApiModelProperty("签到来源")
    private Integer signSource;

    @ApiModelProperty("IP")
    private String ip;

    @ApiModelProperty("设备编号")
    private String deviceNo;

    @ApiModelProperty("设备类型")
    private String deviceType;

    @ApiModelProperty("操作系统")
    private String osName;

    @ApiModelProperty("APP版本")
    private String appVersion;

    @ApiModelProperty("经度")
    private BigDecimal longitude;

    @ApiModelProperty("纬度")
    private BigDecimal latitude;

    @ApiModelProperty("定位地址")
    private String locationAddress;

    @ApiModelProperty("定位精度")
    private BigDecimal locationAccuracy;

    @ApiModelProperty("定位来源")
    private String locationSource;
}
