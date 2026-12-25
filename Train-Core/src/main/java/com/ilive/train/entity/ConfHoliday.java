package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDateTime;

/**
 * 实体
 * @author zhachang
 * @since 2025/10/27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_holiday")
@ApiModel(value = "ConfHoliday实体对象", description = "")
@JsonIgnoreProperties({"year"})
public class ConfHoliday extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    /**
    * 节日名称
    */
    @ApiModelProperty("节日名称")
    @TableField("holiday_name")
    private String holidayName;
    /**
    * 节日具体时间
    */
    @ApiModelProperty("节日具体时间")
    @TableField("holiday_datetime")
    private LocalDateTime holidayDatetime;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;

    /**
     * 年份（冗余字段，便于统计和分组）
     */
    @ApiModelProperty("年份（冗余字段，便于统计和分组）")
    @TableField("holiday_year")
    private Integer holidayYear;

    /**
     * 类型（1：节假日，0：补班）
     */
    @ApiModelProperty("类型（1：节假日，0：补班）")
    @TableField("holiday_type")
    private Integer holidayType;

}
