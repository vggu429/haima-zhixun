package com.ilive.train.domain.req.sign;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@ApiModel("创建签到活动请求")
public class SignActivityCreateReq implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("项目ID")
    private Long materialId;

    @ApiModelProperty("项目流程ID")
    private Long materialProcessId;

    @ApiModelProperty("活动名称")
    private String name;

    @ApiModelProperty("活动类型，签到固定为1")
    private Integer type;

    @ApiModelProperty("活动运行状态:0未开始,100进行中")
    private Integer activityStatus;

    @ApiModelProperty("定时开始时间")
    private LocalDateTime timingExecuteTime;

    @ApiModelProperty("持续天数")
    private Integer durationDays;

    @ApiModelProperty("持续小时")
    private Integer durationHours;

    @ApiModelProperty("持续分钟")
    private Integer durationMinutes;

    @ApiModelProperty("是否手动结束:0否,1是")
    private Byte isManualEnd;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("签到主配置")
    private SignMainConfigReq signMainConfig;
}
