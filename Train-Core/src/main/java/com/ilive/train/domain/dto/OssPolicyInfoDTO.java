package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class OssPolicyInfoDTO {

    @ApiModelProperty("AccessKeyId")
    private String accessKeyId;
    @ApiModelProperty("Policy")
    private String policy;
    @ApiModelProperty("Signature")
    private String signature;
    @ApiModelProperty("Endpoint")
    private String endpoint;
    @ApiModelProperty("上传路径[basic/saas/]")
    private String dir;
    @ApiModelProperty("预览/下载域名")
    private String host;
    @ApiModelProperty("上传域名")
    private String uploadHost;
    @ApiModelProperty("过期时间")
    private String expire;

}
