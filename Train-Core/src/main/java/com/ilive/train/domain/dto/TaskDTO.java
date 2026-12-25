package com.ilive.train.domain.dto;


import com.baomidou.mybatisplus.annotation.TableField;
import com.ilive.train.entity.ArrClassTeacher;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 */
@Data
@ApiModel(value = "TaskDTO", description = "学生端任务详情")
public class TaskDTO {

    private  static final long serialVersionUID = 1L;
    @ApiModelProperty("id")
    private Long id;
    @ApiModelProperty("班级任务id")
    private String classInfoId;
    /**
     * 教师列表
     */
    @ApiModelProperty("教师列表")
    private List<ArrClassTeacher> teachers = new ArrayList<>();
    /**
     * 班级编号
     */
    @ApiModelProperty("班级编号")
    private String classId;
    /**
     * 班级人数
     */
    @ApiModelProperty("班级人数")
    private Integer classSize;
    /**
     * 班级名称
     */
    @ApiModelProperty("班级名称")
    private String className;
    /**
     * 项目id
     */
    @ApiModelProperty("项目id")
    private String infoId;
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
     * 资源项目关联id
     */
    @ApiModelProperty("资源项目关联id")
    private String resInfoId;
    /**
     * 项目名称
     */
    @ApiModelProperty("项目名称")
    private String projectName;
    /**
     * 应用领域
     */
    @ApiModelProperty("应用领域")
    private String applicationField;
    /**
     * 项目类型
     */
    @ApiModelProperty("项目类型")
    private String projectType;
    /**
     * 实训方式
     */
    @ApiModelProperty("实训方式")
    private String trainingMethod;
    /**
     * 实训时长（小时）
     */
    @ApiModelProperty("实训时长（小时）")
    private Integer trainingDuration;
    /**
     * 推荐人数
     */
    @ApiModelProperty("推荐人数")
    private Integer recommendCount;
    /**
     * 涉及课程
     */
    @ApiModelProperty("涉及课程")
    private String relatedCourses;
    /**
     * 涉及课程id
     */
    @ApiModelProperty("涉及课程id")
    private String relatedCoursesId;
    /**
     * 技能标签（逗号分隔）
     */
    @ApiModelProperty("技能标签（逗号分隔）")
    private String skillTags;
    /**
     * 项目封面图片URL
     */
    @ApiModelProperty("项目封面图片URL")
    private String projectCover;
    /**
     * 项目简介
     */
    @ApiModelProperty("项目简介")
    private String projectBrief;
    /**
     * 项目节点
     */
    @ApiModelProperty("项目节点")
    private String projectNodes;
    /**
     * 实训环境(1无环境，2代码编辑器，3全环境)
     */
    @ApiModelProperty("实训环境(1无环境，2代码编辑器，3全环境)")
    private String trainingEnvironment;
    /**
     * 流程状态（draft:未发布, running:进行中,pending_review :待评分,pending_close :待结项, completed:已结项）
     */
    @ApiModelProperty("流程状态（draft:未发布, running:进行中,pending_review :待评分,pending_close :待结项, completed:已结项）")
    private String processStatus;
    /**
     * 截至日期
     */
    @ApiModelProperty("截至日期")
    private LocalDateTime deadlineDate;
    /**
     * 学期ID
     */
    @ApiModelProperty("学期ID")
    private String semesterId;
    /**
     * 学期名称
     */
    @ApiModelProperty("学期名称")
    private String semesterName;
    /**
     * 项目开始时间
     */
    @ApiModelProperty("项目开始时间")
    private LocalDateTime startDate;
    /**
     * 项目结束时间
     */
    @ApiModelProperty("项目结束时间")
    private LocalDateTime endDate;
    /**
     * 分组数量
     */
    @ApiModelProperty("分组数量")
    private Integer groupCnt;
    /**
     * 分组方式(-1未分组，0 随机分组,1指定分组)
     */
    @ApiModelProperty("分组方式(-1未分组，0 随机分组,1指定分组)")
    private String groupFlag;
    /**
     * 里程碑编辑标识（0未编辑,1已编辑）
     */
    @ApiModelProperty("里程碑编辑标识（0未编辑,1已编辑）")
    private String editPhaseFlag;

    @ApiModelProperty("任务总数(团队任务显示)")
    private BigDecimal taskCnt;

    @ApiModelProperty("任务时长(团队任务显示)")
    private BigDecimal sumStudyHours;
    /**
     * 组长名字
     */
    @ApiModelProperty("组长名字")
    @TableField("leader_name")
    private String leaderName;
    /**
     * 组长名字
     */
    @ApiModelProperty("组长是否任务分工（0 未分工 1 已分工）")
    @TableField("leader_flag")
    private String leaderFlag;
    /**
     * 小组名称
     */
    @ApiModelProperty("小组名称")
    @TableField("group_name")
    private String groupName;
    /**
     * 组长userid
     */
    @ApiModelProperty("组长userid")
    @TableField("leader_user_id")
    private Long leaderUserId;
    /**
     * 组长studentid
     */
    @ApiModelProperty("组长studentid")
    @TableField("leader_student_id")
    private Long leaderStudentId;

}
