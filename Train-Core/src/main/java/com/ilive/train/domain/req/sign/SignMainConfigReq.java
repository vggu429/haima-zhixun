package com.ilive.train.domain.req.sign;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ApiModel("签到主配置")
public class SignMainConfigReq implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("签到方式:1普通,2手势,3二维码")
    private Integer signType;

    @ApiModelProperty("手势内容")
    private String gestureStr;

    @ApiModelProperty("结束后宽限分钟")
    private Integer afterEndMinute;

    @ApiModelProperty("二维码刷新秒数")
    private Integer qrcodeRefreshSeconds;

    @ApiModelProperty("是否自动刷新二维码:0否,1是")
    private Byte autoRefreshQrcode;

    @ApiModelProperty("当前二维码内容")
    private String currentQrcodeContent;

    @ApiModelProperty("当前二维码过期时间")
    private LocalDateTime currentQrcodeExpireTime;

    @ApiModelProperty("是否要求定位:0否,1是")
    private Byte locationRequiredFlag;

    @ApiModelProperty("目标经度")
    private BigDecimal targetLongitude;

    @ApiModelProperty("目标纬度")
    private BigDecimal targetLatitude;

    @ApiModelProperty("目标地址")
    private String targetAddress;

    @ApiModelProperty("允许距离(米)")
    private Integer allowedDistanceMeter;

    @ApiModelProperty("是否校验设备:0否,1是")
    private Byte deviceCheckFlag;
}
