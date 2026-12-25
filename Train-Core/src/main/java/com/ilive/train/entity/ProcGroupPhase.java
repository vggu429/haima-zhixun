package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 分组项目阶段信息表实体
 * @author zhachang
 * @since 2025/11/17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_group_phase")
@ApiModel(value = "ProcGroupPhase实体对象", description = "分组项目阶段信息表")
public class ProcGroupPhase extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @TableField(exist = false)
    private String name;

    /**
    * 主键
    */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 班级项目主表ID
    */
    @ApiModelProperty("班级项目主表ID")
    @TableField("group_info_id")
    private Long groupInfoId;
    /**
    * 班级项目主表ID
    */
    @ApiModelProperty("班级项目主表ID")
    @TableField("class_info_id")
    private String classInfoId;
    /**
    * 教学安排项目主表ID
    */
    @ApiModelProperty("教学安排项目主表ID")
    @TableField("arr_info_id")
    private String arrInfoId;
    /**
    * 教学资源项目项目主表ID
    */
    @ApiModelProperty("教学资源项目项目主表ID")
    @TableField("res_info_id")
    private String resInfoId;
    /**
    * 评分维度id
    */
    @ApiModelProperty("评分维度id")
    @TableField("arr_score_item_id")
    private String arrScoreItemId;
    /**
    * 父节点ID
    */
    @ApiModelProperty("父节点ID")
    @TableField("parent_id")
    private Long parentId;
    /**
    * 任务用时
    */
    @ApiModelProperty("任务用时")
    @TableField("work_hours")
    private String workHours;
    /**
    * 源码路径
    */
    @ApiModelProperty("源码路径")
    @TableField("source_path")
    private String sourcePath;
    /**
    * 访问路径
    */
    @ApiModelProperty("访问路径")
    @TableField("access_path")
    private String accessPath;
    /**
    * 开始时间
    */
    @ApiModelProperty("开始时间")
    @TableField("start_date")
    private LocalDateTime startDate;
    /**
    * 结束时间
    */
    @ApiModelProperty("结束时间")
    @TableField("end_date")
    private LocalDateTime endDate;
    /**
    * 流程状态（0:未开始，1:进行中,2：待评阅,3:未通过,4已完成,-1已取消）
    */
    @ApiModelProperty("流程状态（0:未开始，1:进行中,2：待评阅,3:未通过,4已完成,-1已取消）")
    @TableField("process_status")
    private String processStatus;
    /**
    * 延期状态（1:延期, 0:正常）
    */
    @ApiModelProperty("延期状态（1:延期, 0:正常）")
    @TableField("delay_status")
    private String delayStatus;
    /**
    * 排序号
    */
    @ApiModelProperty("排序号")
    @TableField("sort_order")
    private Integer sortOrder;
    /**
    * 关联班级的阶段id
    */
    @ApiModelProperty("关联班级的阶段id")
    @TableField("class_phase_id")
    private String classPhaseId;
    /**
    * 关联班级的阶段父id
    */
    @ApiModelProperty("关联班级的阶段父id")
    @TableField("class_phase_parent_id")
    private String classPhaseParentId;
    /**
    * 关联教学安排资源项目阶段id
    */
    @ApiModelProperty("关联教学安排资源项目阶段id")
    @TableField("arr_phase_id")
    private String arrPhaseId;
    /**
    * 关联教学安排资源项目阶段父id
    */
    @ApiModelProperty("关联教学安排资源项目阶段父id")
    @TableField("arr_phase_parent_id")
    private String arrPhaseParentId;
    /**
    * 关联资源项目阶段id
    */
    @ApiModelProperty("关联资源项目阶段id")
    @TableField("res_phase_id")
    private String resPhaseId;
    /**
    * 关联资源项目阶段父id
    */
    @ApiModelProperty("关联资源项目阶段父id")
    @TableField("res_phase_parent_id")
    private String resPhaseParentId;
    /**
    * 路径
    */
    @ApiModelProperty("路径")
    @TableField("path")
    private String path;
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
    * 提交答案时间
    */
    @ApiModelProperty("提交答案时间")
    @TableField("answer_submit_time")
    private LocalDateTime answerSubmitTime;
    /**
    * 提交答案用户StudentID
    */
    @ApiModelProperty("提交答案用户StudentID")
    @TableField("answer_submit_student_id")
    private String answerSubmitStudentId;
    /**
    * 提交答案用户ID
    */
    @ApiModelProperty("提交答案用户ID")
    @TableField("answer_submit_user_id")
    private String answerSubmitUserId;
    /**
    * 提交答案用户名称
    */
    @ApiModelProperty("提交答案用户名称")
    @TableField("answer_submit_user_name")
    private String answerSubmitUserName;
    /**
    * 分数
    */
    @ApiModelProperty("分数")
    @TableField("score")
    private String score;
    /**
    * 负责人姓名
    */
    @ApiModelProperty("负责人姓名")
    @TableField("responsible_person")
    private String responsiblePerson;
    /**
    * 负责人用户ID
    */
    @ApiModelProperty("负责人用户ID")
    @TableField("responsible_user_id")
    private String responsibleUserId;
    /**
    * 负责人StudentID
    */
    @ApiModelProperty("负责人StudentID")
    @TableField("responsible_student_id")
    private String responsibleStudentId;
    /**
    * 学时
    */
    @ApiModelProperty("学时")
    @TableField("study_hours")
    private BigDecimal studyHours;
    /**
    * 0未打分1已打分
    */
    @ApiModelProperty("0未打分1已打分")
    @TableField("score_flag")
    private String scoreFlag;
    /**
    * ai评阅内容
    */
    @ApiModelProperty("ai评阅内容")
    @TableField("review_content")
    private String reviewContent;
    /**
    * 是否是ai评阅
    */
    @ApiModelProperty("是否是ai评阅")
    @TableField("is_ai_review")
    private String isAiReview;
    /**
    * 代码路径
    */
    @ApiModelProperty("代码路径")
    @TableField("code_url")
    private String codeUrl;

    /**
     * ai评阅成绩
     */
    @ApiModelProperty("ai评阅成绩")
    @TableField("ai_score")
    private String aiScore;

}
