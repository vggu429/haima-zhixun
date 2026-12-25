package com.ilive.train.domain.req.sign;

import com.ilive.common.core.domain.BaseQueryPage;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("学生签到列表请求")
public class SignStudentListReq extends BaseQueryPage {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("活动状态")
    private Integer activityStatus;

    @ApiModelProperty("签到结果")
    private Integer detailStatus;
}
