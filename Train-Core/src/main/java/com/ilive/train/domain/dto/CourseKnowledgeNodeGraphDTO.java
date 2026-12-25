package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
@ApiModel("课程知识图谱节点 DTO")
public class CourseKnowledgeNodeGraphDTO {

    @ApiModelProperty("业务关联ID（可用于绑定外部系统）")
    private String businessId;

    @ApiModelProperty("目录分类名称")
    private String catalogSortName;

    @ApiModelProperty("编码标识")
    private String code;

    @ApiModelProperty("X轴坐标（用于前端可视化布局）")
    private String coordinateX;

    @ApiModelProperty("Y轴坐标（用于前端可视化布局）")
    private String coordinateY;

    @ApiModelProperty("课程编码")
    private String courseCode;

    @ApiModelProperty("课程ID")
    private String courseId;

    @ApiModelProperty("课程名称")
    private String courseName;

    @ApiModelProperty("创建人ID")
    private String createBy;

    @ApiModelProperty("创建时间")
    private String createTime;

    @ApiModelProperty("主键ID")
    private String id;

    @ApiModelProperty("节点名称（如‘第一章 计算机组成’）")
    private String name;

    @ApiModelProperty("编号（顺序号或章节号）")
    private String number;

    @ApiModelProperty("父节点ID（根节点为 null 或 'ROOT'）")
    private String parentId;

    @ApiModelProperty("排序码（控制显示顺序）")
    private Integer sortCode;

    @ApiModelProperty("分类名称（如‘基础模块’）")
    private String sortName;

    @ApiModelProperty("状态（0-禁用，1-启用）")
    private Integer status;

    @ApiModelProperty("最后修改人ID")
    private String updateBy;

    @ApiModelProperty("最后修改时间")
    private String updateTime;

    @ApiModelProperty("版本号（乐观锁控制）")
    private Integer version;

    // Getters and Setters
}
