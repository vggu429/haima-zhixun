package com.ilive.train.domain.dto;

import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

/**
 * 评分指标表
 * @author zhachang
 * @since 2025/09/10
 */
@Data
@ApiModel(value = "ConfScoringItem数据传输对象", description = "评分指标表")
public class ConfScoringItemDTO extends ConfScoringItemDO {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    private String id;
    /**
     * 租户ID
     */
    private Long saasId;
    /**
     * 状态（1激活，0禁用）
     */
    private String status;
    /**
     * 逻辑删除标记 (0 正常 1 删除)
     */
    private String delFlag;
    /**
     * 创建人
     */
    private String createdBy;
    /**
     * 创建时间
     */
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createdDate;
    /**
     * 最后一次修改人
     */
    private String lastModifiedBy;
    /**
     * 最后一次修改时间
     */
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String lastModifiedDate;

}
