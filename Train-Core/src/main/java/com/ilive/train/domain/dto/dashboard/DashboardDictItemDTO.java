package com.ilive.train.domain.dto.dashboard;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 看板字典项（与前端 DictItem 对齐）
 *
 * @author group3
 * @since 2026/12/09
 */
@Data
@ApiModel(description = "看板字典项")
public class DashboardDictItemDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("字典项序号")
    private Long id;

    @ApiModelProperty("字典类型，如 category 应用领域")
    private String type;

    @ApiModelProperty("字典编码（存库值）")
    private String code;

    @ApiModelProperty("字典标签（展示文案）")
    private String label;

    @ApiModelProperty("父级 ID；平铺字典为 null")
    private Long parentId;
}
