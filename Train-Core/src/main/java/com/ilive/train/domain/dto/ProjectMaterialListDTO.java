package com.ilive.train.domain.dto;


import com.ilive.common.core.annotations.DateFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 实战项目列表数据传输对象
 * @author zhachang
 * @since 2026/04/30
 */
@Data
@ApiModel(value = "实战项目列表数据传输对象", description = "实战项目列表查询返回对象")
public class ProjectMaterialListDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("流程ID")
    private Long id;

    @ApiModelProperty("项目素材ID")
    private Long materialId;

    @ApiModelProperty("项目过程状态")
    private String processStatus;

    @ApiModelProperty("项目评价评分")
    private BigDecimal evaluationScore;

    @ApiModelProperty("评价与建议内容")
    private String evaluationContent;

    @ApiModelProperty("评价人姓名")
    private String evaluationUserName;

    @ApiModelProperty("评价时间")
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String evaluationTime;

    @ApiModelProperty("项目名称")
    private String projectName;

    @ApiModelProperty("项目编号")
    private String projectCode;

    @ApiModelProperty("参与学院")
    private String participatingColleges;

    @ApiModelProperty("参与专业")
    private String participatingMajors;

    @ApiModelProperty("导师名称")
    private String mentorNames;

    @ApiModelProperty("项目类别")
    private String projectCategory;

    @ApiModelProperty("项目介绍")
    private String projectIntroduction;

    @ApiModelProperty("交付标准")
    private String deliveryStandard;

    @ApiModelProperty("项目成果")
    private String projectAchievement;

    @ApiModelProperty("驻场工程师人数")
    private Integer onsiteEngineerCount;

    @ApiModelProperty("项目周期")
    private String projectDuration;

    @ApiModelProperty("参与学生数")
    private Integer participantStudentCount;

    @ApiModelProperty("学期名称")
    private String semesterName;

    @ApiModelProperty("教学班名称")
    private String clazzName;

    @ApiModelProperty("项目开始时间")
    @DateFormat(pattern = "yyyy-MM-dd")
    private String projectStartDate;

    @ApiModelProperty("项目结束时间")
    @DateFormat(pattern = "yyyy-MM-dd")
    private String projectEndDate;
    /**
     * 项目过程状态,字典:实施中、实施完成、待结项、已驳回、结项中、已结项
     */
    @ApiModelProperty("项目过程状态,字典:实施中、实施完成、待结项、已驳回、结项中、已结项")
    private String processStatuName;
    /**
     * 封面url
     */
    @ApiModelProperty("封面url")
    private String cover;

    @ApiModelProperty("合作企业ID")
    private Long enterpriseId;

    @ApiModelProperty("合作企业名称")
    private String enterpriseName;

    @ApiModelProperty("导师信息列表")
    private List<ConfMaterialMentorRelationDTO> mentorList;

    @ApiModelProperty("文件列表")
    private List<ConfMaterialFileDTO> files;
}
