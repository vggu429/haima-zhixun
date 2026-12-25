package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
    * 素材统计信息DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialStatisticsDTO {

    /**
     * 项目素材类型数量
     */
    @ApiModelProperty("项目素材类型数量")
    private Integer materialTypeCount = 0;

    /**
     * 大中型企业数量
     */
    @ApiModelProperty("大中型企业数量")
    private Integer enterpriseCount = 0 ;

    /**
     * 项目数量
     */
    @ApiModelProperty("项目数量")
    private Integer projectCount = 0 ;
}
