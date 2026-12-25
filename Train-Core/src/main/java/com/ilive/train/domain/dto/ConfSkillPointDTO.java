package com.ilive.train.domain.dto;

import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

/**
 * 能力技能点配置表
 * @author zhachang
 * @since 2025/09/15
 */
@Data
@ApiModel(value = "ConfSkillPoint数据传输对象", description = "能力技能点配置表")
public class ConfSkillPointDTO extends ConfSkillPointDO {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    private String id;
    @ApiModelProperty("租户ID")
    private Long saasId;
    @ApiModelProperty("数据状态（1:激活，0:禁用）")
    private String status;
    @ApiModelProperty("逻辑删除标记 (0:正常 1:删除)")
    private String delFlag;
    @ApiModelProperty("创建人")
    private String createdBy;
    @ApiModelProperty("创建时间（yyyy-MM-dd HH:mm:ss）")
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createdDate;
    @ApiModelProperty("最后一次修改人")
    private String lastModifiedBy;
    @ApiModelProperty("最后一次修改时间（yyyy-MM-dd HH:mm:ss）")
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String lastModifiedDate;

}
