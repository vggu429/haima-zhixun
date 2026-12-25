package com.ilive.train.domain.dto.sign;

import com.ilive.train.domain.dto.ProcActivityDTO;
import com.ilive.train.domain.dto.ProcActivitySignDetailDTO;
import com.ilive.train.domain.dto.ProcActivitySignMainDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@ApiModel("学生签到详情")
public class SignStudentDetailDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("项目名称")
    private String materialName;

    @ApiModelProperty("活动信息")
    private ProcActivityDTO activity;

    @ApiModelProperty("签到配置")
    private ProcActivitySignMainDTO signMain;

    @ApiModelProperty("我的签到明细")
    private ProcActivitySignDetailDTO myDetail;

    @ApiModelProperty("服务端时间")
    private LocalDateTime serverTime;

    @ApiModelProperty("剩余秒数")
    private Long remainingSeconds;

    @ApiModelProperty("是否可签到")
    private Boolean canSign;
}
