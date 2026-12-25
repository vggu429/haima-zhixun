package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 签到活动配置附表，存签到方式和规则。
 * @author somnuscy
 * @since 2026/05/18
 */
@Data
@ApiModel(value = "ProcActivitySignMain数据对象", description = "签到活动配置附表，存签到方式和规则。")
public class ProcActivitySignMainDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 活动ID
     */
    @ApiModelProperty("活动ID")
    private Long activityId;
    /**
     * 项目ID，关联
     */
    @ApiModelProperty("项目ID，关联")
    private Long materialId;
    /**
     * 项目过程ID
     */
    @ApiModelProperty("项目过程ID")
    private Long materialProcessId;

    @ApiModelProperty("导师学院ID")
    private Long collegeId;

    @ApiModelProperty("导师学院名称")
    private String collegeName;

    @ApiModelProperty("导师ID")
    private Long teacherId;

    @ApiModelProperty("导师姓名")
    private String teacherName;

    @ApiModelProperty("导师工号")
    private String workNumber;
    /**
     * 1 签到类型：1普通，2手势，3二维码
     */
    @ApiModelProperty("1 签到类型：1普通，2手势，3二维码")
    private Integer signType;
    /**
     * 手势字符串
     */
    @ApiModelProperty("手势字符串")
    private String gestureStr;
    /**
     * 结束后多少分钟内签到算迟到，超出算缺勤
     */
    @ApiModelProperty("结束后多少分钟内签到算迟到，超出算缺勤")
    private Integer afterEndMinute;
    /**
     * 二维码刷新秒数，0表示不刷新
     */
    @ApiModelProperty("二维码刷新秒数，0表示不刷新")
    private Integer qrcodeRefreshSeconds;
    /**
     * 是否自动刷新二维码：0否 1是
     */
    @ApiModelProperty("是否自动刷新二维码：0否 1是")
    private Byte autoRefreshQrcode;
    /**
     * 当前生效二维码内容
     */
    @ApiModelProperty("当前生效二维码内容")
    private String currentQrcodeContent;
    /**
     * 当前二维码失效时间
     */
    @ApiModelProperty("当前二维码失效时间")
    private LocalDateTime currentQrcodeExpireTime;
    /**
     * 是否要求定位
     */
    @ApiModelProperty("是否要求定位")
    private Byte locationRequiredFlag;
    /**
     * 目标经度
     */
    @ApiModelProperty("目标经度")
    private BigDecimal targetLongitude;
    /**
     * 目标纬度
     */
    @ApiModelProperty("目标纬度")
    private BigDecimal targetLatitude;
    /**
     * 目标地点描述
     */
    @ApiModelProperty("目标地点描述")
    private String targetAddress;
    /**
     * 允许偏移米数
     */
    @ApiModelProperty("允许偏移米数")
    private Integer allowedDistanceMeter;
    /**
     * 是否校验设备
     */
    @ApiModelProperty("是否校验设备")
    private Byte deviceCheckFlag;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 机构名称
     */
    @ApiModelProperty("机构名称")
    private String orgName;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 平台编码
     */
    @ApiModelProperty("平台编码")
    private String platformCode;

}
