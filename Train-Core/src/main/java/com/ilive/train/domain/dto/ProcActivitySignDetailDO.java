package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 签到明细附表，保存每个签到对象的轻快照 + 最终签到结果 + 最终签到证据
 * @author somnuscy
 * @since 2026/05/18
 */
@Data
@ApiModel(value = "ProcActivitySignDetail数据对象", description = "签到明细附表，保存每个签到对象的轻快照 + 最终签到结果 + 最终签到证据")
public class ProcActivitySignDetailDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 活动ID，关联 proc_activity.id
     */
    @ApiModelProperty("活动ID，关联 proc_activity.id")
    private Long activityId;
    /**
     * 项目ID，关联 conf_project_material.id
     */
    @ApiModelProperty("项目ID，关联 conf_project_material.id")
    private Long materialId;
    /**
     * 项目过程ID，关联 proc_project_material_process.id
     */
    @ApiModelProperty("项目过程ID，关联 proc_project_material_process.id")
    private Long materialProcessId;
    /**
     * 学生ID
     */
    @ApiModelProperty("学生ID")
    private Long studentId;

    @ApiModelProperty("学号")
    private String studyNumber;
    /**
     * 学生姓名快照
     */
    @ApiModelProperty("学生姓名快照")
    private String studentName;
    /**
     * 班级名称快照
     */
    @ApiModelProperty("班级名称快照")
    private String className;
    /**
     * 岗位名称快照
     */
    @ApiModelProperty("岗位名称快照")
    private String positionName;
    /**
     * 成员状态快照，如在岗/离岗
     */
    @ApiModelProperty("成员状态快照，如在岗/离岗")
    private String statusChar;
    /**
     * 最终签到时间
     */
    @ApiModelProperty("最终签到时间")
    private LocalDateTime signTime;
    /**
     * 第一次签到时间
     */
    @ApiModelProperty("第一次签到时间")
    private LocalDateTime firstSignTime;
    /**
     * 最后一次有效签到时间
     */
    @ApiModelProperty("最后一次有效签到时间")
    private LocalDateTime lastSignTime;
    /**
     * 签到状态：0已签到，100未签，2迟到，3缺勤，4病假，5事假，6早退，7公假
     */
    @ApiModelProperty("签到状态：0已签到，100未签，2迟到，3缺勤，4病假，5事假，6早退，7公假")
    private Integer detailStatus;
    /**
     * 签到来源：1普通，2手势，3二维码，4代签
     */
    @ApiModelProperty("签到来源：1普通，2手势，3二维码，4代签")
    private Integer signSource;
    /**
     * 迟到分钟数
     */
    @ApiModelProperty("迟到分钟数")
    private Integer lateMinutes;
    /**
     * 签到尝试次数
     */
    @ApiModelProperty("签到尝试次数")
    private Integer signAttemptCount;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String memo;
    /**
     * 最终签到IP
     */
    @ApiModelProperty("最终签到IP")
    private String ip;
    /**
     * 最终签到设备号/设备标识
     */
    @ApiModelProperty("最终签到设备号/设备标识")
    private String deviceNo;
    /**
     * 设备类型
     */
    @ApiModelProperty("设备类型")
    private String deviceType;
    /**
     * 操作系统
     */
    @ApiModelProperty("操作系统")
    private String osName;
    /**
     * 客户端版本
     */
    @ApiModelProperty("客户端版本")
    private String appVersion;
    /**
     * 最终签到经度
     */
    @ApiModelProperty("最终签到经度")
    private BigDecimal longitude;
    /**
     * 最终签到纬度
     */
    @ApiModelProperty("最终签到纬度")
    private BigDecimal latitude;
    /**
     * 最终签到定位地址
     */
    @ApiModelProperty("最终签到定位地址")
    private String locationAddress;
    /**
     * 定位精度
     */
    @ApiModelProperty("定位精度")
    private BigDecimal locationAccuracy;
    /**
     * 定位来源：gps/network/manual
     */
    @ApiModelProperty("定位来源：gps/network/manual")
    private String locationSource;
    /**
     * 最终签到使用的二维码内容
     */
    @ApiModelProperty("最终签到使用的二维码内容")
    private String qrContent;
    /**
     * 最终签到提交的手势内容
     */
    @ApiModelProperty("最终签到提交的手势内容")
    private String gestureContent;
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
