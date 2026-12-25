package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 第三方督导评价结果DTO
 * @author somnuscy
 * @since 2026/07/06
 */
@Data
@ApiModel(value = "第三方督导评价结果DTO", description = "来自教评系统的督导评价数据")
public class EduSupervisorLeaderResultDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 课程代码
     */
    @ApiModelProperty("课程代码")
    private String courseCode;

    /**
     * 课程ID
     */
    @ApiModelProperty("课程ID")
    private Long courseId;

    /**
     * 课程名称
     */
    @ApiModelProperty("课程名称")
    private String courseName;

    /**
     * 导师ID
     */
    @ApiModelProperty("导师ID")
    private Long mentorId;

    /**
     * 导师姓名
     */
    @ApiModelProperty("导师姓名")
    private String mentorName;

    /**
     * 导师工号
     */
    @ApiModelProperty("导师工号")
    private String mentorNumber;

    /**
     * 总体评价与建议
     */
    @ApiModelProperty("总体评价与建议")
    private String overallComment;

    /**
     * 学期
     */
    @ApiModelProperty("学期")
    private String schoolTerm;

    /**
     * 学年
     */
    @ApiModelProperty("学年")
    private String schoolYear;

    /**
     * 督导ID
     */
    @ApiModelProperty("督导ID")
    private Long supervisorId;

    /**
     * 督导姓名
     */
    @ApiModelProperty("督导姓名")
    private String supervisorName;

    /**
     * 督导工号
     */
    @ApiModelProperty("督导工号")
    private String supervisorNumber;

    /**
     * 测评总得分
     */
    @ApiModelProperty("测评总得分")
    private BigDecimal totalScore;
}
