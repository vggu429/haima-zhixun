package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 项目类型分布DTO
 * 用于词云图展示项目应用领域分布情况
 */
@Data
@ApiModel(value = "ProjectTypeDistributionDTO", description = "项目类型分布")
public class ProjectTypeDistributionDTO {
    
    /**
     * 应用领域编码(原始值)
     */
    @ApiModelProperty("应用领域编码")
    private String applicationField;
    
    /**
     * 应用领域名称(翻译后)
     */
    @ApiModelProperty("应用领域名称")
    private String applicationFieldName;
    
    /**
     * 该应用领域的数量
     */
    @ApiModelProperty("数量")
    private Integer count;
}
