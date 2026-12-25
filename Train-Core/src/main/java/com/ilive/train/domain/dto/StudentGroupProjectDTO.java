package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@ApiModel(value = "StudentGroupProjectDTO", description = "学生分组项目综合信息DTO")
public class StudentGroupProjectDTO {

    @ApiModelProperty(value = "记录类型标识(student:学生记录, group:分组记录)")
    private String recordType;

    @ApiModelProperty(value = "主键ID")
    private Long id;

    @ApiModelProperty(value = "分组名称")
    private String groupName;

    @ApiModelProperty(value = "分组项目id")
    private Long groupInfoId;

    @ApiModelProperty(value = "班级项目id")
    private String classInfoId;

    @ApiModelProperty(value = "资源项目关联id")
    private String resInfoId;

    @ApiModelProperty(value = "关联教学安排id")
    private String arrInfoId;

    @ApiModelProperty(value = "学生student_id")
    private Long studentId;

    @ApiModelProperty(value = "学生user_id")
    private Long studentUserId;

    @ApiModelProperty(value = "学生名字")
    private String studentName;

    @ApiModelProperty(value = "学号")
    private String studyNumber;

    @ApiModelProperty(value = "头像")
    private String headUrl;

    @ApiModelProperty(value = "是否组长 0-否 1-是")
    private String leaderFlag;

    @ApiModelProperty(value = "是否负责人 0-否 1-是")
    private String responsibleFlag;

    @ApiModelProperty(value = "项目得分分数")
    private String score;

    @ApiModelProperty(value = "组排序字段")
    private Integer groupSortOrder;

    @ApiModelProperty(value = "排序字段")
    private Integer sortOrder;

    @ApiModelProperty(value = "数据权限编码")
    private String orgCode;

    @ApiModelProperty(value = "权限机构名称")
    private String orgName;

    @ApiModelProperty(value = "租户ID")
    private Long saasId;

    @ApiModelProperty(value = "逻辑平台编码")
    private String platformCode;

    @ApiModelProperty(value = "状态（1启用/有效，0禁用/无效）")
    private String status;

    @ApiModelProperty(value = "是否被删除（1已删除，0未删除）")
    private String delFlag;

    @ApiModelProperty(value = "创建人用户ID")
    private String createdBy;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createdDate;

    @ApiModelProperty(value = "修改人用户ID")
    private String lastModifiedBy;

    @ApiModelProperty(value = "修改时间")
    private LocalDateTime lastModifiedDate;

    @ApiModelProperty(value = "班级编号")
    private String classId;

    @ApiModelProperty(value = "班级人数")
    private Integer classSize;

    @ApiModelProperty(value = "班级名称")
    private String className;

    @ApiModelProperty(value = "项目名称")
    private String projectName;

    @ApiModelProperty(value = "应用领域")
    private String applicationField;

    @ApiModelProperty(value = "项目类型")
    private String projectType;

    @ApiModelProperty(value = "实训方式")
    private String trainingMethod;

    @ApiModelProperty(value = "实训时长（小时）")
    private Integer trainingDuration;

    @ApiModelProperty(value = "项目封面图片URL")
    private String projectCover;

    @ApiModelProperty(value = "流程状态（draft:未发布, running:进行中,pending_review :待评分,pending_close :待结项, completed:已结项）")
    private String processStatus;

    @ApiModelProperty(value = "截至日期")
    private LocalDateTime deadlineDate;

    @ApiModelProperty(value = "学期名称")
    private String semesterName;

    @ApiModelProperty(value = "分组方式(-1未分组，0 随机分组,1指定分组)")
    private String groupFlag;

    @ApiModelProperty(value = "分组人数")
    private Integer groupSize;

    @ApiModelProperty(value = "组长名字")
    private String leaderName;

    @ApiModelProperty(value = "组长userid")
    private Long leaderUserId;

    @ApiModelProperty(value = "组长studentid")
    private Long leaderStudentId;

    @ApiModelProperty(value = "评分状态 1-打过分 0-没打过")
    private String scoreFlag;

    @ApiModelProperty(value = "项目简介")
    private String projectBrief;

    @ApiModelProperty(value = "推荐人数")
    private Integer recommendCount;

    @ApiModelProperty(value = "涉及课程")
    private String relatedCourses;

    @ApiModelProperty(value = "任务状态进行中/已结束")
    private String taskStatus;

    /**
     * 实训环境(1无环境，2代码编辑器，3全环境)
     */
    @ApiModelProperty("实训环境(1无环境，2代码编辑器，3全环境)")
    private String trainingEnvironment;

    @ApiModelProperty(value = "项目开始时间")
    private LocalDateTime startDate;

    @ApiModelProperty(value = "项目结束时间")
    private LocalDateTime endDate;
}
