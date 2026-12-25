package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 学生项目表（包含班级、分组关系）
 * @author zhachang
 * @since 2025/11/06
 */
@Data
@ApiModel(value = "ProcStudentInfo数据对象", description = "学生项目表（包含班级、分组关系）")
public class ProcStudentInfoDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 分组名称
     */
    @ApiModelProperty("分组名称")
    private String groupName;
    /**
     * 分组项目id
     */
    @ApiModelProperty("分组项目id")
    private Long groupInfoId;
    /**
     * 班级项目id
     */
    @ApiModelProperty("班级项目id")
    private String classInfoId;
    /**
     * 资源项目关联id
     */
    @ApiModelProperty("资源项目关联id")
    private String resInfoId;
    /**
     * 关联教学安排id
     */
    @ApiModelProperty("关联教学安排id")
    private String arrInfoId;
    /**
     * 学生student_id
     */
    @ApiModelProperty("学生student_id")
    private Long studentId;
    /**
     * 学生user_id
     */
    @ApiModelProperty("学生user_id")
    private Long studentUserId;
    /**
     * 学生名字
     */
    @ApiModelProperty("学生名字")
    private String studentName;
    /**
     * 学号
     */
    @ApiModelProperty("学号")
    private String studyNumber;
    /**
     * 头像
     */
    @ApiModelProperty("头像")
    private String headUrl;
    /**
     * 是否组长 0-否 1-是
     */
    @ApiModelProperty("是否组长 0-否 1-是")
    private String leaderFlag;
    /**
     * 是否负责人 0-否 1-是
     */
    @ApiModelProperty("是否负责人 0-否 1-是")
    private String responsibleFlag;
    /**
     * 项目得分分数
     */
    @ApiModelProperty("项目得分分数")
    private String score;
    /**
     * 组排序字段
     */
    @ApiModelProperty("组排序字段")
    private Integer groupSortOrder;
    /**
     * 排序字段
     */
    @ApiModelProperty("排序字段")
    private Integer sortOrder;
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
     * 学院id
     */
    @ApiModelProperty("学院id")
    private Long collegeId;
    /**
     * 学院名称
     */
    @ApiModelProperty("学院名称")
    private String collegeName;
    /**
     * 隶属专业Id
     */
    @ApiModelProperty("隶属专业Id")
    private Long majorId;
    /**
     * 专业名称
     */
    @ApiModelProperty("专业名称")
    private String majorName;
    /**
     * 校区id
     */
    @ApiModelProperty("校区id")
    private Long campusId;
    /**
     * 校区名称
     */
    @ApiModelProperty("校区名称")
    private String campusName;

}
