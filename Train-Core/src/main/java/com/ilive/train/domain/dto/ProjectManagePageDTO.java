package com.ilive.train.domain.dto;

import com.ilive.common.core.annotations.DateFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 项目管理列表页 DTO
 * @author zhachang
 * @since 2026/04/09
 */
@Data
@ApiModel(value = "项目管理列表DTO", description = "项目管理列表页展示数据")
public class ProjectManagePageDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    private String id;

    @ApiModelProperty("项目编号，如：GCXY-2026-001")
    private String projectCode;

    @ApiModelProperty("项目名称")
    private String materialName;

    @ApiModelProperty("所属项目类别ID")
    private Long projectCategoryId;

    @ApiModelProperty("所属项目类别名称")
    private String projectCategoryName;

    @ApiModelProperty("所属产业ID")
    private Long industryId;

    @ApiModelProperty("产业方向名称")
    private String industryName;

    @ApiModelProperty("所属企业ID")
    private Long enterpriseId;

    @ApiModelProperty("合作企业名称")
    private String enterpriseName;

    @ApiModelProperty("申请时间（yyyy-MM-dd HH:mm:ss）")
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createdDate;

    @ApiModelProperty("项目状态")
    private String projectStatus;

    @ApiModelProperty("参与学生人数")
    private Integer studentCount;

    @ApiModelProperty("参与导师人数")
    private Integer mentorCount;

    @ApiModelProperty("学期学年ID")
    private String semesterId;

    @ApiModelProperty("学期名称")
    private String semesterName;

    @ApiModelProperty("提交人")
    private String submitter;

    @ApiModelProperty("处理时间（yyyy-MM-dd HH:mm:ss）")
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String handlerTime;

    @ApiModelProperty("评价平均分（五项评分维度的总平均）")
    private String avgTotalScore;

    @ApiModelProperty("学生平均分高于4分的学生占比百分比（如85.0表示85.0%，保留一位小数）")
    private String scoreAbove4Rate;
}
