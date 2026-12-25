package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * 教学安排-项目班级表实体
 * @author zhachang
 * @since 2025/11/11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("arr_project_class")
@ApiModel(value = "ArrProjectClass实体对象", description = "教学安排-项目班级表")
public class ArrProjectClass extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId("id")
    private String id;
    /**
    * 班级编号
    */
    @ApiModelProperty("班级编号")
    @TableField("class_id")
    private String classId;
    /**
    * 班级人数
    */
    @ApiModelProperty("班级人数")
    @TableField("class_size")
    private Integer classSize;
    /**
    * 班级名称
    */
    @ApiModelProperty("班级名称")
    @TableField("class_name")
    private String className;
    /**
    * 项目id
    */
    @ApiModelProperty("项目id")
    @TableField("info_id")
    private String infoId;
    /**
    * 排序字段
    */
    @ApiModelProperty("排序字段")
    @TableField("sort_order")
    private Integer sortOrder;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
    /**
    * 权限机构名称
    */
    @ApiModelProperty("权限机构名称")
    @TableField("org_name")
    private String orgName;
    /**
    * 租户ID
    */
    @ApiModelProperty("租户ID")
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
    /**
    * 资源项目关联id
    */
    @ApiModelProperty("资源项目关联id")
    @TableField("res_info_id")
    private String resInfoId;
    /**
    * 项目名称
    */
    @ApiModelProperty("项目名称")
    @TableField("project_name")
    private String projectName;
    /**
    * 应用领域
    */
    @ApiModelProperty("应用领域")
    @TableField("application_field")
    private String applicationField;
    /**
    * 项目类型
    */
    @ApiModelProperty("项目类型")
    @TableField("project_type")
    private String projectType;
    /**
    * 实训方式
    */
    @ApiModelProperty("实训方式")
    @TableField("training_method")
    private String trainingMethod;
    /**
    * 实训时长（小时）
    */
    @ApiModelProperty("实训时长（小时）")
    @TableField("training_duration")
    private Integer trainingDuration;
    /**
    * 推荐人数
    */
    @ApiModelProperty("推荐人数")
    @TableField("recommend_count")
    private Integer recommendCount;
    /**
    * 涉及课程
    */
    @ApiModelProperty("涉及课程")
    @TableField("related_courses")
    private String relatedCourses;
    /**
    * 涉及课程id
    */
    @ApiModelProperty("涉及课程id")
    @TableField("related_courses_id")
    private String relatedCoursesId;
    /**
    * 技能标签（逗号分隔）
    */
    @ApiModelProperty("技能标签（逗号分隔）")
    @TableField("skill_tags")
    private String skillTags;
    /**
    * 项目封面图片URL
    */
    @ApiModelProperty("项目封面图片URL")
    @TableField("project_cover")
    private String projectCover;
    /**
    * 项目简介
    */
    @ApiModelProperty("项目简介")
    @TableField("project_brief")
    private String projectBrief;
    /**
    * 项目节点
    */
    @ApiModelProperty("项目节点")
    @TableField("project_nodes")
    private String projectNodes;
    /**
    * 实训环境(1无环境，2代码编辑器，3全环境)
    */
    @ApiModelProperty("实训环境(1无环境，2代码编辑器，3全环境)")
    @TableField("training_environment")
    private String trainingEnvironment;
    /**
    * 流程状态（draft:未发布, running:进行中,pending_review :待评分,pending_close :待结项, completed:已结项,end:归档,reject:归档退回
    */
    @ApiModelProperty("流程状态（draft:未发布, running:进行中,pending_review :待评分,pending_close :待结项, completed:已结项,end:归档,reject:归档退回")
    @TableField("process_status")
    private String processStatus;
    /**
    * 截至时间
    */
    @ApiModelProperty("截至时间")
    @TableField("deadline_date")
    private LocalDateTime deadlineDate;
    /**
    * 学期ID
    */
    @ApiModelProperty("学期ID")
    @TableField("semester_id")
    private String semesterId;
    /**
    * 学期名称
    */
    @ApiModelProperty("学期名称")
    @TableField("semester_name")
    private String semesterName;
    /**
    * 项目开始时间
    */
    @ApiModelProperty("项目开始时间")
    @TableField("start_date")
    private LocalDateTime startDate;
    /**
    * 项目结束时间
    */
    @ApiModelProperty("项目结束时间")
    @TableField("end_date")
    private LocalDateTime endDate;
    /**
    * 分组数量
    */
    @ApiModelProperty("分组数量")
    @TableField("group_cnt")
    private Integer groupCnt;
    /**
    * 分组方式(-1未分组，0 随机分组,1指定分组)
    */
    @ApiModelProperty("分组方式(-1未分组，0 随机分组,1指定分组)")
    @TableField("group_flag")
    private String groupFlag;
    /**
    * 里程碑编辑标识（0未编辑,1已编辑,2已发布）
    */
    @ApiModelProperty("里程碑编辑标识（0未编辑,1已编辑,2已发布）")
    @TableField("edit_phase_flag")
    private String editPhaseFlag;
    /**
    * 结项申请人
    */
    @ApiModelProperty("结项申请人")
    @TableField("applicant_name")
    private String applicantName;
    /**
    * 结项申请人id
    */
    @ApiModelProperty("结项申请人id")
    @TableField("applicant_user_id")
    private String applicantUserId;
    /**
    * 结项申请teacherid
    */
    @ApiModelProperty("结项申请teacherid")
    @TableField("applicant_teacher_id")
    private Integer applicantTeacherId;
    /**
    * 结项申请时间
    */
    @ApiModelProperty("结项申请时间")
    @TableField("applicant_date")
    private LocalDateTime applicantDate;
    /**
    * 结项备注
    */
    @ApiModelProperty("结项备注")
    @TableField("applicant_remark")
    private String applicantRemark;

}
