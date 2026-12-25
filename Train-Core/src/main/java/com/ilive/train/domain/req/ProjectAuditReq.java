package com.ilive.train.domain.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * 项目审核 / 提交审核入参
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "项目审核入参", description = "提交审核 / 审核通过驳回")
public class ProjectAuditReq {

    /**
     * 项目ID
     */
    @ApiModelProperty("项目ID")
    @NotBlank(message = "项目ID不能为空")
    private String id;

    /**
     * 审核结果：APPROVE 通过 / REJECT 不通过（提交审核接口可不传）
     */
    @ApiModelProperty("审核结果：APPROVE 通过 / REJECT 不通过（提交审核接口可不传）")
    @Pattern(regexp = "APPROVE|REJECT", message = "审核结果仅支持 APPROVE / REJECT")
    private String auditResult;

    /**
     * 审核意见 / 不通过原因
     */
    @ApiModelProperty("审核意见 / 不通过原因")
    @Size(max = 500, message = "审核意见最多 500 个字符")
    private String auditComment;

}
