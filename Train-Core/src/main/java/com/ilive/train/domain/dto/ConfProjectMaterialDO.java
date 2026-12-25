package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 项目素材基本信息表
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@ApiModel(value = "ConfProjectMaterial数据对象", description = "项目素材基本信息表")
public class ConfProjectMaterialDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目素材名称
     */
    @ApiModelProperty("项目素材名称")
    private String materialName;
    /**
     * 来源企业
     */
    @ApiModelProperty("来源企业")
    private String sourceCompany;
    /**
     * 企业规模
     */
    @ApiModelProperty("企业规模")
    private String companyScale;
    /**
     * 应用领域
     */
    @ApiModelProperty("应用领域")
    private String applicationField;
    /**
     * 分类
     */
    @ApiModelProperty("分类")
    private String materialCategory;
    /**
     * 产权说明
     */
    @ApiModelProperty("产权说明")
    private String propertyDescription;
    /**
     * 素材介绍
     */
    @ApiModelProperty("素材介绍")
    private String materialIntroduction;
    /**
     * 素材标签（逗号分隔）
     */
    @ApiModelProperty("素材标签（逗号分隔）")
    private String materialTags;
    /**
     * 版本号
     */
    @ApiModelProperty("版本号")
    private String version;
    /**
     * 发布时间
     */
    @ApiModelProperty("发布时间")
    private LocalDateTime publishTime;
    /**
     * 发布人
     */
    @ApiModelProperty("发布人")
    private String publisher;
    /**
     * 联系方式
     */
    @ApiModelProperty("联系方式")
    private String contactInfo;
    /**
     * 引用次数
     */
    @ApiModelProperty("引用次数")
    private Integer referenceCount;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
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
     * 所属项目类别ID
     */
    @ApiModelProperty("所属项目类别ID")
    private Long projectCategoryId;
    /**
     * 所属项目类别名称
     */
    @ApiModelProperty("所属项目类别名称")
    private String projectCategoryName;
    /**
     * 所属楼栋ID
     */
    @ApiModelProperty("所属楼栋ID")
    private Long buildingId;
    /**
     * 所属楼栋名称
     */
    @ApiModelProperty("所属楼栋名称")
    private String buildingName;
    /**
     * 所属楼层ID
     */
    @ApiModelProperty("所属楼层ID")
    private Long floorId;
    /**
     * 所属楼层名称
     */
    @ApiModelProperty("所属楼层名称")
    private String floorName;
    /**
     * 所属房间ID
     */
    @ApiModelProperty("所属房间ID")
    private Long roomId;
    /**
     * 所属房间名称
     */
    @ApiModelProperty("所属房间名称")
    private String roomName;
    /**
     * 所属产业ID
     */
    @ApiModelProperty("所属产业ID")
    private Long industryId;
    /**
     * 所属产业名称
     */
    @ApiModelProperty("所属产业名称")
    private String industryName;
    /**
     * 所属企业ID
     */
    @ApiModelProperty("所属企业ID")
    private Long enterpriseId;
    /**
     * 所属企业名称
     */
    @ApiModelProperty("所属企业名称")
    private String enterpriseName;
    /**
     * 项目编号，如：GCXY-2026-001
     */
    @ApiModelProperty("项目编号，如：GCXY-2026-001")
    private String projectCode;
    /**
     * 项目介绍，包含：背景、建设目标、要求、项目内容等
     */
    @ApiModelProperty("项目介绍，包含：背景、建设目标、要求、项目内容等")
    private String projectIntroduction;
    /**
     * 项目规模(单位：万元)，如：5
     */
    @ApiModelProperty("项目规模(单位：万元)，如：5")
    private BigDecimal projectScaleEconomic;
    /**
     * 项目规模(经济)附件，文件url
     */
    @ApiModelProperty("项目规模(经济)附件，文件url")
    private String projectScaleEconomicAttachment;
    /**
     * 项目规模(单位：人数)，如：10
     */
    @ApiModelProperty("项目规模(单位：人数)，如：10")
    private Integer projectScalePersonnel;
    /**
     * 项目规模(单位：人天)，如：44
     */
    @ApiModelProperty("项目规模(单位：人天)，如：44")
    private BigDecimal projectScaleWorkload;
    /**
     * 项目状态，字典：已提交申请、课程化设计中、待立项、已立项、实施中、已结项
     */
    @ApiModelProperty("项目状态，字典：已提交申请、课程化设计中、待立项、已立项、实施中、已结项")
    private String projectStatus;
    /**
     * 交付标准，描述这个项目验收通过的条件，功能、界面、性能等
     */
    @ApiModelProperty("交付标准，描述这个项目验收通过的条件，功能、界面、性能等")
    private String deliveryStandard;
    /**
     * 驻场工程师(人数），如：3
     */
    @ApiModelProperty("驻场工程师(人数），如：3")
    private Integer onsiteEngineerCount;
    /**
     * 项目周期，如：90天
     */
    @ApiModelProperty("项目周期，如：90天")
    private String projectDuration;
    /**
     * 项目成果，描述项目最后的获奖、知识产权获取和经济收益等情况
     */
    @ApiModelProperty("项目成果，描述项目最后的获奖、知识产权获取和经济收益等情况")
    private String projectAchievement;
    /**
     * 立项时间，年-月-日
     */
    @ApiModelProperty("立项时间，年-月-日")
    private LocalDate projectApprovalDate;
    /**
     * 结项时间，年-月-日
     */
    @ApiModelProperty("结项时间，年-月-日")
    private LocalDate projectCompletionDate;
    /**
     * 结项申请人
     */
    @ApiModelProperty("结项申请人")
    private String completionApplicant;
    /**
     * 结项申请人教师ID
     */
    @ApiModelProperty("结项申请人教师ID")
    private Long completionApplicantTeacherId;
    /**
     * 结项申请时间
     */
    @ApiModelProperty("结项申请时间")
    private LocalDateTime completionApplyTime;
    /**
     * 结项审核人
     */
    @ApiModelProperty("结项审核人")
    private String completionAuditor;
    /**
     * 结项审核人教师ID
     */
    @ApiModelProperty("结项审核人教师ID")
    private Long completionAuditorTeacherId;
    /**
     * 结项审核时间
     */
    @ApiModelProperty("结项审核时间")
    private LocalDateTime completionAuditTime;
    /**
     * 企业评价，企业对这个项目是否达成预期目标的评价内容
     */
    @ApiModelProperty("企业评价，企业对这个项目是否达成预期目标的评价内容")
    private String enterpriseEvaluation;
    /**
     * 企业评价附件，文件url
     */
    @ApiModelProperty("企业评价附件，文件url")
    private String enterpriseEvaluationAttachment;
    /**
     * 所属专业个数，如：1
     */
    @ApiModelProperty("所属专业个数，如：1")
    private Integer majorCount;
    /**
     * 专业名称，如：软件工程、数字媒体
     */
    @ApiModelProperty("专业名称，如：软件工程、数字媒体")
    private String participatingMajors;
    /**
     * 参与学院，如：软件学院
     */
    @ApiModelProperty("参与学院，如：软件学院")
    private String participatingColleges;
    /**
     * 教学机构
     */
    @ApiModelProperty("教学机构")
    private String teachingOrganization;
    /**
     * 机构负责人
     */
    @ApiModelProperty("机构负责人")
    private String organizationLeader;
    /**
     * 教学机构id(关联conf_teaching_organization的id)
     */
    @ApiModelProperty("教学机构id(关联conf_teaching_organization的id)")
    private Long organizationId;
    /**
     * 参与学生数，数量来源"项目学生关系"的记录数
     */
    @ApiModelProperty("参与学生数")
    private Integer participantStudentCount;
    /**
     * 参与导师数，数量来源"项目导师关系"的记录数
     */
    @ApiModelProperty("参与导师数")
    private Integer participantMentorCount;
    /**
     * 学期学年ID
     */
    @ApiModelProperty("学期学年ID")
    private String semesterId;
    /**
     * 学期名称
     */
    @ApiModelProperty("学期名称")
    private String semesterName;
    /**
     * 教学班id
     */
    @ApiModelProperty("教学班id")
    private Long clazzId;
    /**
     * 教学班名称
     */
    @ApiModelProperty("教学班名称")
    private String clazzName;
    /**
     * 封面url
     */
    @ApiModelProperty("封面url")
    private String cover;

    /**
     * 项目类型，字典取值（当前项目、历史项目、仿真项目）
     */
    @ApiModelProperty("项目类型，字典取值（当前项目、历史项目、仿真项目）")
    private String materialType;
    /**
     * 结项初审审核人
     */
    @ApiModelProperty("结项初审审核人")
    private String completionCsAuditor;
    /**
     * 结项初审审核人教师ID
     */
    @ApiModelProperty("结项初审审核人教师ID")
    private Long completionCsAuditorTeacherId;
    /**
     * 结项初审审核时间
     */
    @ApiModelProperty("结项初审审核时间")
    private LocalDateTime completionCsAuditTime;
    /**
     * 素材标记（1是素材，0是实战项目）
     */
    @ApiModelProperty("素材标记（1是素材，0是实战项目）")
    private String mark;
}
