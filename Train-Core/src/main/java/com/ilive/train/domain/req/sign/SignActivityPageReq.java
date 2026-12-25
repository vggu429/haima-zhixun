package com.ilive.train.domain.req.sign;

import com.ilive.common.core.domain.BaseQueryPage;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@ApiModel("签到活动分页请求")
public class SignActivityPageReq extends BaseQueryPage {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("项目ID")
    private Long materialId;

    @ApiModelProperty("活动名称")
    private String name;

    @ApiModelProperty("运行状态")
    private Integer activityStatus;

    @ApiModelProperty("签到方式")
    private Integer signType;

    @ApiModelProperty("开始时间起")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTimeFrom;

    @ApiModelProperty("开始时间止")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTimeTo;

    @ApiModelProperty("结束时间起")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTimeFrom;

    @ApiModelProperty("结束时间止")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTimeTo;

    @ApiModelProperty("是否只查自己创建的：1-是，其他-否")
    private Integer onlyMine;
}
