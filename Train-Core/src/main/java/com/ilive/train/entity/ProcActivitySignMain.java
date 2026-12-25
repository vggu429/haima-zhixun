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
 * 签到活动配置附表，存签到方式和规则。实体
 * @author somnuscy
 * @since 2026/05/18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_activity_sign_main")
@ApiModel(value = "ProcActivitySignMain实体对象", description = "签到活动配置附表，存签到方式和规则。")
public class ProcActivitySignMain extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 活动ID
    */
    @ApiModelProperty("活动ID")
    @TableField("activity_id")
    private Long activityId;
    /**
    * 项目ID，关联
    */
    @ApiModelProperty("项目ID，关联")
    @TableField("material_id")
    private Long materialId;
    /**
    * 项目过程ID
    */
    @ApiModelProperty("项目过程ID")
    @TableField("material_process_id")
    private Long materialProcessId;

    @ApiModelProperty("导师学院ID")
    @TableField("college_id")
    private Long collegeId;

    @ApiModelProperty("导师学院名称")
    @TableField("college_name")
    private String collegeName;

    @ApiModelProperty("导师ID")
    @TableField("teacher_id")
    private Long teacherId;

    @ApiModelProperty("导师姓名")
    @TableField("teacher_name")
    private String teacherName;

    @ApiModelProperty("导师工号")
    @TableField("work_number")
    private String workNumber;
    /**
    * 1 签到类型：1普通，2手势，3二维码
    */
    @ApiModelProperty("1 签到类型：1普通，2手势，3二维码")
    @TableField("sign_type")
    private Integer signType;
    /**
    * 手势字符串
    */
    @ApiModelProperty("手势字符串")
    @TableField("gesture_str")
    private String gestureStr;
    /**
    * 结束后多少分钟内签到算迟到，超出算缺勤
    */
    @ApiModelProperty("结束后多少分钟内签到算迟到，超出算缺勤")
    @TableField("after_end_minute")
    private Integer afterEndMinute;
    /**
    * 二维码刷新秒数，0表示不刷新
    */
    @ApiModelProperty("二维码刷新秒数，0表示不刷新")
    @TableField("qrcode_refresh_seconds")
    private Integer qrcodeRefreshSeconds;
    /**
    * 是否自动刷新二维码：0否 1是
    */
    @ApiModelProperty("是否自动刷新二维码：0否 1是")
    @TableField("auto_refresh_qrcode")
    private Byte autoRefreshQrcode;
    /**
    * 当前生效二维码内容
    */
    @ApiModelProperty("当前生效二维码内容")
    @TableField("current_qrcode_content")
    private String currentQrcodeContent;
    /**
    * 当前二维码失效时间
    */
    @ApiModelProperty("当前二维码失效时间")
    @TableField("current_qrcode_expire_time")
    private LocalDateTime currentQrcodeExpireTime;
    /**
    * 是否要求定位
    */
    @ApiModelProperty("是否要求定位")
    @TableField("location_required_flag")
    private Byte locationRequiredFlag;
    /**
    * 目标经度
    */
    @ApiModelProperty("目标经度")
    @TableField("target_longitude")
    private BigDecimal targetLongitude;
    /**
    * 目标纬度
    */
    @ApiModelProperty("目标纬度")
    @TableField("target_latitude")
    private BigDecimal targetLatitude;
    /**
    * 目标地点描述
    */
    @ApiModelProperty("目标地点描述")
    @TableField("target_address")
    private String targetAddress;
    /**
    * 允许偏移米数
    */
    @ApiModelProperty("允许偏移米数")
    @TableField("allowed_distance_meter")
    private Integer allowedDistanceMeter;
    /**
    * 是否校验设备
    */
    @ApiModelProperty("是否校验设备")
    @TableField("device_check_flag")
    private Byte deviceCheckFlag;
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
