package com.ilive.train.domain.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@ApiModel(description = "项目阶段信息")
public class ProcPhaseDTO {
    @ApiModelProperty("去评分按钮标识位，0标识不能 1标识能")
    private String goScoreFlag="0";
    /**
     * 代码路径
     */
    @ApiModelProperty("代码路径")
    @TableField("code_url")
    private String codeUrl;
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
     * 班级项目主表ID
     */
    @ApiModelProperty("班级项目主表ID")
    private String classInfoId;
    // 来自 proc_group_phase 的特有字段
    @ApiModelProperty(value = "id")
    private Long id;

    // 来自 proc_group_phase 的特有字段
    @ApiModelProperty(value = "分组阶段ID")
    private Long groupPhaseId;

    @ApiModelProperty(value = "班级项目主表ID")
    private Long groupInfoId;

    @ApiModelProperty(value = "任务用时")
    private String workHours;

    @ApiModelProperty(value = "流程状态（0:未开始，1:进行中,2：待评阅,3:未通过,4已完成,-1已取消）")
    private String processStatus;

    @ApiModelProperty(value = "延期状态（1:延期, 0:正常）")
    private String delayStatus;

    @ApiModelProperty(value = "提交答案时间")
    private LocalDateTime answerSubmitTime;

    @ApiModelProperty(value = "提交答案用户StudentID")
    private String answerSubmitStudentId;

    @ApiModelProperty(value = "提交答案用户ID")
    private String answerSubmitUserId;

    @ApiModelProperty(value = "提交答案用户名称")
    private String answerSubmitUserName;

    @ApiModelProperty(value = "分数")
    private String score;

    @ApiModelProperty(value = "负责人姓名")
    private String responsiblePerson;

    @ApiModelProperty(value = "负责人用户ID")
    private String responsibleUserId;

    @ApiModelProperty(value = "负责人StudentID")
    private String responsibleStudentId;

    // 时间字段特别指定使用 proc_group_phase 的
    @ApiModelProperty(value = "开始时间")
    private LocalDateTime startDate;

    @ApiModelProperty(value = "结束时间")
    private LocalDateTime endDate;

    // 其余字段全部使用 proc_class_phase 的原始数据
    @ApiModelProperty(value = "父节点ID")
    private String parentId;

    @ApiModelProperty(value = "层级")
    private Integer level;

    @ApiModelProperty(value = "类型1：阶段，2：成果物")
    private Integer type;

    @ApiModelProperty(value = "排序号")
    private Integer sortOrder;

    @ApiModelProperty(value = "阶段名称")
    private String phaseName;

    @ApiModelProperty(value = "学时")
    private BigDecimal studyHours;

    @ApiModelProperty(value = "任务描述")
    private String taskDescription;

    @ApiModelProperty(value = "阶段描述")
    private String phaseDescripion;

    @ApiModelProperty(value = "任务类型")
    private String projectType;

    @ApiModelProperty(value = "角色")
    private String role;

    @ApiModelProperty(value = "角色名称")
    private String roleName;

    @ApiModelProperty(value = "任务类型名称")
    private String projectTypeName;

    @ApiModelProperty(value = "能力技能点")
    private String skillPoints;

    @ApiModelProperty(value = "关联教学安排资源项目阶段id")
    private String arrPhaseId;

    @ApiModelProperty(value = "关联教学安排资源项目阶段父id")
    private String arrPhaseParentId;

    @ApiModelProperty(value = "关联资源项目阶段id")
    private String resPhaseId;

    @ApiModelProperty(value = "关联资源项目阶段父id")
    private String resPhaseParentId;

    @ApiModelProperty(value = "路径")
    private String path;

    @ApiModelProperty(value = "数据权限编码")
    private String orgCode;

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

    @ApiModelProperty(value = "教学安排评分维度id")
    private String arrScoreItemId;

    /**
     * 关联班级的阶段id
     */
    @ApiModelProperty("关联班级的阶段id")
    private String classPhaseId;
    /**
     * 关联班级的阶段父id
     */
    @ApiModelProperty("关联班级的阶段父id")
    private String classPhaseParentId;

    /**
     * ai评阅成绩
     */
    @ApiModelProperty("ai评阅成绩")
    private String aiScore;
    /**
     * 是否是ai评阅
     */
    @ApiModelProperty("是否是ai评阅")
    private String isAiReview;

    /**
     * ai评阅内容
     */
    @ApiModelProperty("ai评阅内容")
    private String reviewContent;


    @ApiModelProperty("标准成果物")
    private List<ProcClassPhaseFileDTO> standardFiles = new ArrayList<>();
    @ApiModelProperty("成果物模板")
    private List<ProcClassPhaseFileDTO> deliverableFiles = new ArrayList<>();
    @ApiModelProperty("任务资料")
    private List<ProcClassPhaseFileDTO> materialFiles = new ArrayList<>();
    @ApiModelProperty("任务成果-成果物")
    private List<ProcStudentPhaseFileDTO> artifactFiles = new ArrayList<>();
    @ApiModelProperty("视频讲解")
    private List<ProcClassPhaseFileDTO> videos = new ArrayList<>();
    @ApiModelProperty("AI评阅提示文件")
    private List<ProcClassPhaseFileDTO> aiprompts = new ArrayList<>();

}
