package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 项目学生批量添加关系表响应
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@ApiModel(value = "ConfMaterialStudentRelation批量数据传输对象", description = "项目学生关系表")
public class ConfMaterialStudentRelationBatchDTO {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("数据处理状态")
    private Boolean dataStatus;
    @ApiModelProperty("提示消息")
    private String promptMsg;
    @ApiModelProperty("成功数量")
    private Long successCnt = 0l;

}
