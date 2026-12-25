package com.ilive.train.domain.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 项目复制入参：按源项目复制一个建设中的新项目，可指定新项目名称。
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@ApiModel(value = "项目复制入参", description = "复制项目为建设中新项目")
public class ProjectCopyReq {

    /**
     * 源项目 ID
     */
    @ApiModelProperty("源项目 ID")
    @NotBlank(message = "源项目ID不能为空")
    private String id;

    /**
     * 新项目名称（不传则在源名称后追加“（副本）”）
     */
    @ApiModelProperty("新项目名称（选填）")
    @Size(max = 64, message = "项目名称最多 64 个字符")
    private String projectTitle;
}
