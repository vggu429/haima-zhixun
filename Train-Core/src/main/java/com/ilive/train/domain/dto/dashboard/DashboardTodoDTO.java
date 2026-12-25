package com.ilive.train.domain.dto.dashboard;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 看板待办事项（待审核项目）
 *
 * @author group3
 * @since 2026/12/09
 */
@Data
@ApiModel(description = "看板待办事项")
public class DashboardTodoDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("项目主键 ID")
    private String id;

    @ApiModelProperty("项目名称")
    private String title;

    @ApiModelProperty("应用领域分类")
    private String categoryName;

    @ApiModelProperty("提交人")
    private String submitter;

    @ApiModelProperty("提交时间（yyyy-MM-dd HH:mm:ss）")
    private String createdAt;
}
