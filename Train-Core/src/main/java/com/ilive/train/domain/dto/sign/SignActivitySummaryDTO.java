package com.ilive.train.domain.dto.sign;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@ApiModel("签到活动摘要")
public class SignActivitySummaryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("活动ID")
    private Long activityId;

    @ApiModelProperty("项目ID")
    private Long materialId;

    @ApiModelProperty("项目名称")
    private String materialName;

    @ApiModelProperty("活动名称")
    private String activityName;

    @ApiModelProperty("签到方式")
    private Integer signType;

    @ApiModelProperty("活动状态")
    private Integer activityStatus;

    @ApiModelProperty("开始时间")
    private LocalDateTime startTime;

    @ApiModelProperty("结束时间")
    private LocalDateTime endTime;

    @ApiModelProperty("我的签到结果")
    private Integer detailStatus;

    @ApiModelProperty("我的签到时间")
    private LocalDateTime signTime;

    @ApiModelProperty("是否可签到")
    private Boolean canSign;

    @ApiModelProperty("剩余秒数")
    private Long remainingSeconds;

    @ApiModelProperty("当前服务器时间")
    private LocalDateTime serverTime;

    @ApiModelProperty("统计")
    private SignActivityStatsDTO stats;

    @ApiModelProperty("是否手动结束：0否 1是")
    private Byte isManualEnd;

    @ApiModelProperty("结束后多少分钟内签到算迟到，超出算缺勤")
    private Long afterEndMinute;

    @ApiModelProperty("创建人ID")
    private Long createdById;

    @ApiModelProperty("创建人用户名")
    private String createdBy;

    @ApiModelProperty("创建人姓名")
    private String createdByName;
}
