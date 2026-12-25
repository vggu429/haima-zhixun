package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 *
 * @author zhachang
 * @since 2025/10/27
 */
@Data
@ApiModel(value = "ConfHoliday数据对象", description = "")
@JsonIgnoreProperties({"year"})
public class ConfHolidayDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 节日名称
     */
    @ApiModelProperty("节日名称")
    private String holidayName;
    /**
     * 节日具体时间
     */
    @ApiModelProperty("节日具体时间")
    private LocalDateTime holidayDatetime;
    /**
    * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;

    /**
     * 年份（冗余字段，便于统计和分组）
     */
    @ApiModelProperty("年份（冗余字段，便于统计和分组）")
    private Integer holidayYear;

    /**
     * 类型（1：节假日，0：补班）
     */
    @ApiModelProperty("类型（1：节假日，0：补班）")
    private Integer holidayType;

}
