package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 签到明细附表，保存每个签到对象的轻快照 + 最终签到结果 + 最终签到证据实体
 * @author somnuscy
 * @since 2026/05/18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_activity_sign_detail")
@ApiModel(value = "ProcActivitySignDetail实体对象", description = "签到明细附表，保存每个签到对象的轻快照 + 最终签到结果 + 最终签到证据")
public class ProcActivitySignDetail extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 活动ID，关联 proc_activity.id
    */
    @ApiModelProperty("活动ID，关联 proc_activity.id")
    @TableField("activity_id")
    private Long activityId;
    /**
    * 项目ID，关联 conf_project_material.id
    */
    @ApiModelProperty("项目ID，关联 conf_project_material.id")
    @TableField("material_id")
    private Long materialId;
    /**
    * 项目过程ID，关联 proc_project_material_process.id
    */
    @ApiModelProperty("项目过程ID，关联 proc_project_material_process.id")
    @TableField("material_process_id")
    private Long materialProcessId;
    /**
    * 学生ID
    */
    @ApiModelProperty("学生ID")
    @TableField("student_id")
    private Long studentId;

    @ApiModelProperty("学号")
    @TableField("study_number")
    private String studyNumber;
    /**
    * 学生姓名快照
    */
    @ApiModelProperty("学生姓名快照")
    @TableField("student_name")
    private String studentName;
    /**
    * 班级名称快照
    */
    @ApiModelProperty("班级名称快照")
    @TableField("class_name")
    private String className;
    /**
    * 岗位名称快照
    */
    @ApiModelProperty("岗位名称快照")
    @TableField("position_name")
    private String positionName;
    /**
    * 成员状态快照，如在岗/离岗
    */
    @ApiModelProperty("成员状态快照，如在岗/离岗")
    @TableField("status_char")
    private String statusChar;
    /**
    * 最终签到时间
    */
    @ApiModelProperty("最终签到时间")
    @TableField("sign_time")
    private LocalDateTime signTime;
    /**
    * 第一次签到时间
    */
    @ApiModelProperty("第一次签到时间")
    @TableField("first_sign_time")
    private LocalDateTime firstSignTime;
    /**
    * 最后一次有效签到时间
    */
    @ApiModelProperty("最后一次有效签到时间")
    @TableField("last_sign_time")
    private LocalDateTime lastSignTime;
    /**
    * 签到状态：0已签到，100未签，2迟到，3缺勤，4病假，5事假，6早退，7公假
    */
    @ApiModelProperty("签到状态：0已签到，100未签，2迟到，3缺勤，4病假，5事假，6早退，7公假")
    @TableField("detail_status")
    private Integer detailStatus;
    /**
    * 签到来源：1普通，2手势，3二维码，4代签
    */
    @ApiModelProperty("签到来源：1普通，2手势，3二维码，4代签")
    @TableField("sign_source")
    private Integer signSource;
    /**
    * 迟到分钟数
    */
    @ApiModelProperty("迟到分钟数")
    @TableField("late_minutes")
    private Integer lateMinutes;
    /**
    * 签到尝试次数
    */
    @ApiModelProperty("签到尝试次数")
    @TableField("sign_attempt_count")
    private Integer signAttemptCount;
    /**
    * 备注
    */
    @ApiModelProperty("备注")
    @TableField("memo")
    private String memo;
    /**
    * 最终签到IP
    */
    @ApiModelProperty("最终签到IP")
    @TableField("ip")
    private String ip;
    /**
    * 最终签到设备号/设备标识
    */
    @ApiModelProperty("最终签到设备号/设备标识")
    @TableField("device_no")
    private String deviceNo;
    /**
    * 设备类型
    */
    @ApiModelProperty("设备类型")
    @TableField("device_type")
    private String deviceType;
    /**
    * 操作系统
    */
    @ApiModelProperty("操作系统")
    @TableField("os_name")
    private String osName;
    /**
    * 客户端版本
    */
    @ApiModelProperty("客户端版本")
    @TableField("app_version")
    private String appVersion;
    /**
    * 最终签到经度
    */
    @ApiModelProperty("最终签到经度")
    @TableField("longitude")
    private BigDecimal longitude;
    /**
    * 最终签到纬度
    */
    @ApiModelProperty("最终签到纬度")
    @TableField("latitude")
    private BigDecimal latitude;
    /**
    * 最终签到定位地址
    */
    @ApiModelProperty("最终签到定位地址")
    @TableField("location_address")
    private String locationAddress;
    /**
    * 定位精度
    */
    @ApiModelProperty("定位精度")
    @TableField("location_accuracy")
    private BigDecimal locationAccuracy;
    /**
    * 定位来源：gps/network/manual
    */
    @ApiModelProperty("定位来源：gps/network/manual")
    @TableField("location_source")
    private String locationSource;
    /**
    * 最终签到使用的二维码内容
    */
    @ApiModelProperty("最终签到使用的二维码内容")
    @TableField("qr_content")
    private String qrContent;
    /**
    * 最终签到提交的手势内容
    */
    @ApiModelProperty("最终签到提交的手势内容")
    @TableField("gesture_content")
    private String gestureContent;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 机构名称
    */
    @ApiModelProperty("机构名称")
    @TableField("org_name")
    private String orgName;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
    * 平台编码
    */
    @ApiModelProperty("平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;

}
