package com.ilive.train.domain.dto;

import com.ilive.common.core.annotations.DateFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 节假日分组分页展示 DTO（节假日分组 + 补班分组）
 *
 * @author zhachang
 * @since 2025/11/21
 */
@Data
@ApiModel(value = "节假日分组分页展示对象", description = "节假日和补班都按名称+年份进行分组展示")
public class ConfHolidayGroupDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 分组唯一标识（用于前端rowKey及批量操作）
     * 规则示例：
     * - 节假日：H_节日名称_年份_平台编码_租户ID
     * - 补班：W_节日名称_年份_平台编码_租户ID
     */
    @ApiModelProperty("分组唯一标识")
    private String groupKey;

    /**
     * 节日名称（补班也挂在对应节日名下）
     */
    @ApiModelProperty("节日名称")
    private String holidayName;

    /**
     * 年份
     */
    @ApiModelProperty("年份")
    private Integer holidayYear;

    /**
     * 开始日期（yyyy-MM-dd）
     */
    @ApiModelProperty("开始时间（yyyy-MM-dd）")
    @DateFormat(pattern = "yyyy-MM-dd")
    private String startDatetime;

    /**
     * 结束日期（yyyy-MM-dd）
     */
    @ApiModelProperty("结束时间（yyyy-MM-dd）")
    @DateFormat(pattern = "yyyy-MM-dd")
    private String endDatetime;



    /**
     * 类型（1：节假日，0：补班）
     */
    @ApiModelProperty("类型（1：节假日，0：补班）")
    private Integer holidayType;

    /**
     * 天数（节假日=该节日天数，补班=1）
     */
    @ApiModelProperty("天数（节假日=该节日天数，补班=1）")
    private Long days;

    /**
     * 平台编码
     */
    @ApiModelProperty("平台编码")
    private String platformCode;

    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;

    /**
     * 状态（1：激活，0：禁用）
     */
    @ApiModelProperty("数据状态（1:激活，0:禁用）")
    private String status;

    /**
     * 最后一次修改时间（yyyy-MM-dd HH:mm:ss）
     */
    @ApiModelProperty("最后一次修改时间（yyyy-MM-dd HH:mm:ss）")
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String lastModifiedDate;

}


