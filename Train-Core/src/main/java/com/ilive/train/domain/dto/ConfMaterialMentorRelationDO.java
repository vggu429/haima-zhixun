package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 项目导师关系表
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@ApiModel(value = "ConfMaterialMentorRelation数据对象", description = "项目导师关系表")
public class ConfMaterialMentorRelationDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long projectId;
    /**
     * 所属导师ID
     */
    @ApiModelProperty("所属导师ID")
    private Long mentorId;
    /**
     * 导师类型，字典：E-企业导师，C-校聘共用导师，D-双师型项目导师，T-双师型教师
     */
    @ApiModelProperty("导师类型，字典：E-企业导师，C-校聘共用导师，D-双师型项目导师，T-双师型教师")
    private String mentorType;
    /**
     * 所属岗位ID
     */
    @ApiModelProperty("所属岗位ID")
    private Long positionId;
    /**
     * 项目名称，如：海浪智学系统研发
     */
    @ApiModelProperty("项目名称，如：海浪智学系统研发")
    private String projectName;
    /**
     * 导师工号，如：05001
     */
    @ApiModelProperty("导师工号，如：05001")
    private String mentorNo;
    /**
     * 导师名称，如：张三
     */
    @ApiModelProperty("导师名称，如：张三")
    private String mentorName;
    /**
     * 岗位名称，如：前端开发工程师
     */
    @ApiModelProperty("岗位名称，如：前端开发工程师")
    private String positionName;
    /**
     * 进项时间，格式：年-月-日
     */
    @ApiModelProperty("进项时间，格式：年-月-日")
    private LocalDate entryDate;
    /**
     * 离项时间，格式：年-月-日
     */
    @ApiModelProperty("离项时间，格式：年-月-日")
    private LocalDate departureDate;
    /**
     * 状态，字典：1-在岗，0-离岗
     */
    @ApiModelProperty("状态，字典：1-在岗，0-离岗")
    private String statusChar;
    /**
     * 教学质量评价，包含评分、结果、评语
     */
    @ApiModelProperty("教学质量评价，包含评分、结果、评语")
    private String teachingQualityEvaluation;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 权限机构名称
     */
    @ApiModelProperty("权限机构名称")
    private String orgName;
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
     * 学生头像URL
     */
    @ApiModelProperty("学生头像URL")
    private String headUrl;
    /**
     * 教学班id
     */
    @ApiModelProperty("教学班id")
    private Long teachingClazzId;
    /**
     * 教学班名称
     */
    @ApiModelProperty("教学班名称")
    private String teachingClazzName;
}
