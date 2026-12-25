package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 项目素材基本信息表实体
 * @author zhachang
 * @since 2026/07/07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_project_material")
@ApiModel(value = "ConfProjectMaterial实体对象", description = "项目素材基本信息表")
public class ConfProjectMaterial extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 项目素材名称
    */
    @ApiModelProperty("项目素材名称")
    @TableField("material_name")
    private String materialName;
    /**
    * 来源企业
    */
    @ApiModelProperty("来源企业")
    @TableField("source_company")
    private String sourceCompany;
    /**
    * 企业规模
    */
    @ApiModelProperty("企业规模")
    @TableField("company_scale")
    private String companyScale;
    /**
    * 应用领域
    */
    @ApiModelProperty("应用领域")
    @TableField("application_field")
    private String applicationField;
    /**
    * 分类
    */
    @ApiModelProperty("分类")
    @TableField("material_category")
    private String materialCategory;
    /**
    * 产权说明
    */
    @ApiModelProperty("产权说明")
    @TableField("property_description")
    private String propertyDescription;
    /**
    * 素材介绍
    */
    @ApiModelProperty("素材介绍")
    @TableField("material_introduction")
    private String materialIntroduction;
    /**
    * 素材标签（逗号分隔）
    */
    @ApiModelProperty("素材标签（逗号分隔）")
    @TableField("material_tags")
    private String materialTags;
    /**
    * 版本号
    */
    @ApiModelProperty("版本号")
    @TableField("version")
    private String version;
    /**
    * 发布时间
    */
    @ApiModelProperty("发布时间")
    @TableField("publish_time")
    private LocalDateTime publishTime;
    /**
    * 发布人
    */
    @ApiModelProperty("发布人")
    @TableField("publisher")
    private String publisher;
    /**
    * 联系方式
    */
    @ApiModelProperty("联系方式")
    @TableField("contact_info")
    private String contactInfo;
    /**
    * 引用次数
    */
    @ApiModelProperty("引用次数")
    @TableField("reference_count")
    private Integer referenceCount;
    /**
    * 数据权限编码
    */
    @ApiModelProperty("数据权限编码")
    @TableField("org_code")
    private String orgCode;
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
    * 所属项目类别ID
    */
    @ApiModelProperty("所属项目类别ID")
    @TableField("project_category_id")
    private Long projectCategoryId;
    /**
    * 所属楼栋ID
    */
    @ApiModelProperty("所属楼栋ID")
    @TableField("building_id")
    private Long buildingId;
    /**
    * 所属楼层ID
    */
    @ApiModelProperty("所属楼层ID")
    @TableField("floor_id")
    private Long floorId;
    /**
    * 所属房间ID
    */
    @ApiModelProperty("所属房间ID")
    @TableField("room_id")
    private Long roomId;
    /**
    * 所属产业ID
    */
    @ApiModelProperty("所属产业ID")
    @TableField("industry_id")
    private Long industryId;
    /**
    * 所属企业ID
    */
    @ApiModelProperty("所属企业ID")
    @TableField("enterprise_id")
    private Long enterpriseId;
    /**
    * 项目编号，如：GCXY-2026-001
    */
    @ApiModelProperty("项目编号，如：GCXY-2026-001")
    @TableField("project_code")
    private String projectCode;
    /**
    * 项目介绍，包含：背景、建设目标、要求、项目内容等
    */
    @ApiModelProperty("项目介绍，包含：背景、建设目标、要求、项目内容等")
    @TableField("project_introduction")
    private String projectIntroduction;
    /**
    * 项目规模(单位：万元)，如：5
    */
    @ApiModelProperty("项目规模(单位：万元)，如：5")
    @TableField("project_scale_economic")
    private BigDecimal projectScaleEconomic;
    /**
    * 项目规模(经济)附件，文件url
    */
    @ApiModelProperty("项目规模(经济)附件，文件url")
    @TableField("project_scale_economic_attachment")
    private String projectScaleEconomicAttachment;
    /**
    * 项目规模(单位：人数)，如：10
    */
    @ApiModelProperty("项目规模(单位：人数)，如：10")
    @TableField("project_scale_personnel")
    private Integer projectScalePersonnel;
    /**
    * 项目规模(单位：人天)，如：44
    */
    @ApiModelProperty("项目规模(单位：人天)，如：44")
    @TableField("project_scale_workload")
    private BigDecimal projectScaleWorkload;
    /**
    * 项目状态，字典：已提交申请、课程化设计中、待立项、已立项、实施中、已结项
    */
    @ApiModelProperty("项目状态，字典：已提交申请、课程化设计中、待立项、已立项、实施中、已结项")
    @TableField("project_status")
    private String projectStatus;
    /**
    * 交付标准，描述这个项目验收通过的条件，功能、界面、性能等
    */
    @ApiModelProperty("交付标准，描述这个项目验收通过的条件，功能、界面、性能等")
    @TableField("delivery_standard")
    private String deliveryStandard;
    /**
    * 驻场工程师(人数），如：3
    */
    @ApiModelProperty("驻场工程师(人数），如：3")
    @TableField("onsite_engineer_count")
    private Integer onsiteEngineerCount;
    /**
    * 项目周期，如：90天
    */
    @ApiModelProperty("项目周期，如：90天")
    @TableField("project_duration")
    private String projectDuration;
    /**
    * 项目成果，描述项目最后的获奖、知识产权获取和经济收益等情况
    */
    @ApiModelProperty("项目成果，描述项目最后的获奖、知识产权获取和经济收益等情况")
    @TableField("project_achievement")
    private String projectAchievement;
    /**
    * 立项时间，年-月-日
    */
    @ApiModelProperty("立项时间，年-月-日")
    @TableField("project_approval_date")
    private LocalDate projectApprovalDate;
    /**
    * 结项时间，年-月-日
    */
    @ApiModelProperty("结项时间，年-月-日")
    @TableField("project_completion_date")
    private LocalDate projectCompletionDate;
    /**
    * 结项申请人
    */
    @ApiModelProperty("结项申请人")
    @TableField("completion_applicant")
    private String completionApplicant;
    /**
    * 结项申请人教师ID
    */
    @ApiModelProperty("结项申请人教师ID")
    @TableField("completion_applicant_teacher_id")
    private Long completionApplicantTeacherId;
    /**
    * 结项申请时间
    */
    @ApiModelProperty("结项申请时间")
    @TableField("completion_apply_time")
    private LocalDateTime completionApplyTime;
    /**
    * 结项审核人
    */
    @ApiModelProperty("结项审核人")
    @TableField("completion_auditor")
    private String completionAuditor;
    /**
    * 结项审核人教师ID
    */
    @ApiModelProperty("结项审核人教师ID")
    @TableField("completion_auditor_teacher_id")
    private Long completionAuditorTeacherId;
    /**
    * 结项审核时间
    */
    @ApiModelProperty("结项审核时间")
    @TableField("completion_audit_time")
    private LocalDateTime completionAuditTime;
    /**
    * 企业评价，企业对这个项目是否达成预期目标的评价内容
    */
    @ApiModelProperty("企业评价，企业对这个项目是否达成预期目标的评价内容")
    @TableField("enterprise_evaluation")
    private String enterpriseEvaluation;
    /**
    * 企业评价附件，文件url
    */
    @ApiModelProperty("企业评价附件，文件url")
    @TableField("enterprise_evaluation_attachment")
    private String enterpriseEvaluationAttachment;
    /**
    * 所属专业个数，如：1
    */
    @ApiModelProperty("所属专业个数，如：1")
    @TableField("major_count")
    private Integer majorCount;
    /**
    * 专业名称，如：软件工程、数字媒体
    */
    @ApiModelProperty("专业名称，如：软件工程、数字媒体")
    @TableField("participating_majors")
    private String participatingMajors;
    /**
    * 参与学院，如：软件学院
    */
    @ApiModelProperty("参与学院，如：软件学院")
    @TableField("participating_colleges")
    private String participatingColleges;
    /**
    * 教学机构
    */
    @ApiModelProperty("教学机构")
    @TableField("teaching_organization")
    private String teachingOrganization;
    /**
    * 机构负责人
    */
    @ApiModelProperty("机构负责人")
    @TableField("organization_leader")
    private String organizationLeader;
    /**
    * 教学机构id(关联conf_teaching_organization的id)
    */
    @ApiModelProperty("教学机构id(关联conf_teaching_organization的id)")
    @TableField("organization_id")
    private Long organizationId;
    /**
    * 参与学生数，数量来源"项目学生关系"的记录数
    */
    @ApiModelProperty("参与学生数，数量来源\"项目学生关系\"的记录数")
    @TableField("participant_student_count")
    private Integer participantStudentCount;
    /**
    * 参与导师数，数量来源"项目导师关系"的记录数
    */
    @ApiModelProperty("参与导师数，数量来源\"项目导师关系\"的记录数")
    @TableField("participant_mentor_count")
    private Integer participantMentorCount;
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
    * 教学班id
    */
    @ApiModelProperty("教学班id")
    @TableField("clazz_id")
    private Integer clazzId;
    /**
    * 教学班名称
    */
    @ApiModelProperty("教学班名称")
    @TableField("clazz_name")
    private String clazzName;
    /**
    * 封面url
    */
    @ApiModelProperty("封面url")
    @TableField("cover")
    private String cover;
    /**
    * 项目类型，字典取值（1当前项目、2历史项目、3仿真项目）
    */
    @ApiModelProperty("项目类型，字典取值（1当前项目、2历史项目、3仿真项目）")
    @TableField("material_type")
    private String materialType;
    /**
    * 结项初审审核人
    */
    @ApiModelProperty("结项初审审核人")
    @TableField("completion_cs_auditor")
    private String completionCsAuditor;
    /**
    * 结项初审审核人教师ID
    */
    @ApiModelProperty("结项初审审核人教师ID")
    @TableField("completion_cs_auditor_teacher_id")
    private Long completionCsAuditorTeacherId;
    /**
    * 结项初审审核时间
    */
    @ApiModelProperty("结项初审审核时间")
    @TableField("completion_cs_audit_time")
    private LocalDateTime completionCsAuditTime;
    /**
    * 素材标记（1是素材，0是实战项目）
    */
    @ApiModelProperty("素材标记（1是素材，0是实战项目）")
    @TableField("mark")
    private String mark;

}
