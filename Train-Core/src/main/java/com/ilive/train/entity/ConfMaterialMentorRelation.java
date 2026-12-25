package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDate;

/**
 * 项目导师关系表实体
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("conf_material_mentor_relation")
@ApiModel(value = "ConfMaterialMentorRelation实体对象", description = "项目导师关系表")
public class ConfMaterialMentorRelation extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 所属项目ID
    */
    @ApiModelProperty("所属项目ID")
    @TableField("project_id")
    private Long projectId;
    /**
    * 所属导师ID
    */
    @ApiModelProperty("所属导师ID")
    @TableField("mentor_id")
    private Long mentorId;
    /**
    * 导师类型，字典：E-企业导师，C-校聘共用导师，D-双师型项目导师，T-双师型教师
    */
    @ApiModelProperty("导师类型，字典：E-企业导师，C-校聘共用导师，D-双师型项目导师，T-双师型教师")
    @TableField("mentor_type")
    private String mentorType;
    /**
    * 所属岗位ID
    */
    @ApiModelProperty("所属岗位ID")
    @TableField("position_id")
    private Long positionId;
    /**
    * 项目名称，如：海浪智学系统研发
    */
    @ApiModelProperty("项目名称，如：海浪智学系统研发")
    @TableField("project_name")
    private String projectName;
    /**
    * 导师工号，如：05001
    */
    @ApiModelProperty("导师工号，如：05001")
    @TableField("mentor_no")
    private String mentorNo;
    /**
    * 导师名称，如：张三
    */
    @ApiModelProperty("导师名称，如：张三")
    @TableField("mentor_name")
    private String mentorName;
    /**
    * 岗位名称，如：前端开发工程师
    */
    @ApiModelProperty("岗位名称，如：前端开发工程师")
    @TableField("position_name")
    private String positionName;
    /**
    * 进项时间，格式：年-月-日
    */
    @ApiModelProperty("进项时间，格式：年-月-日")
    @TableField("entry_date")
    private LocalDate entryDate;
    /**
    * 离项时间，格式：年-月-日
    */
    @ApiModelProperty("离项时间，格式：年-月-日")
    @TableField("departure_date")
    private LocalDate departureDate;
    /**
    * 状态，字典：I-在岗，L-离岗
    */
    @ApiModelProperty("状态，1-在岗，0-离岗")
    @TableField("status_char")
    private String statusChar;
    /**
    * 教学质量评价，包含评分、结果、评语
    */
    @ApiModelProperty("教学质量评价，包含评分、结果、评语")
    @TableField("teaching_quality_evaluation")
    private String teachingQualityEvaluation;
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
     * 学生头像URL
     */
    @ApiModelProperty("学生头像URL")
    @TableField("head_url")
    private String headUrl;
    /**
     * 教学班id
     */
    @ApiModelProperty("教学班id")
    @TableField("teaching_clazz_id")
    private Long teachingClazzId;
    /**
     * 教学班名称
     */
    @ApiModelProperty("教学班名称")
    @TableField("teaching_clazz_name")
    private String teachingClazzName;
}
