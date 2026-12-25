package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 学生项目表（包含班级、分组关系）实体
 * @author zhachang
 * @since 2025/11/06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_student_info")
@ApiModel(value = "ProcStudentInfo实体对象", description = "学生项目表（包含班级、分组关系）")
public class ProcStudentInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 分组名称
    */
    @ApiModelProperty("分组名称")
    @TableField("group_name")
    private String groupName;
    /**
    * 分组项目id
    */
    @ApiModelProperty("分组项目id")
    @TableField("group_info_id")
    private Long groupInfoId;
    /**
    * 班级项目id
    */
    @ApiModelProperty("班级项目id")
    @TableField("class_info_id")
    private String classInfoId;
    /**
    * 资源项目关联id
    */
    @ApiModelProperty("资源项目关联id")
    @TableField("res_info_id")
    private String resInfoId;
    /**
    * 关联教学安排id
    */
    @ApiModelProperty("关联教学安排id")
    @TableField("arr_info_id")
    private String arrInfoId;
    /**
    * 学生student_id
    */
    @ApiModelProperty("学生student_id")
    @TableField("student_id")
    private Long studentId;
    /**
    * 学生user_id
    */
    @ApiModelProperty("学生user_id")
    @TableField("student_user_id")
    private Long studentUserId;
    /**
    * 学生名字
    */
    @ApiModelProperty("学生名字")
    @TableField("student_name")
    private String studentName;
    /**
    * 学号
    */
    @ApiModelProperty("学号")
    @TableField("study_number")
    private String studyNumber;
    /**
    * 头像
    */
    @ApiModelProperty("头像")
    @TableField("head_url")
    private String headUrl;
    /**
    * 是否组长 0-否 1-是
    */
    @ApiModelProperty("是否组长 0-否 1-是")
    @TableField("leader_flag")
    private String leaderFlag;
    /**
    * 是否负责人 0-否 1-是
    */
    @ApiModelProperty("是否负责人 0-否 1-是")
    @TableField("responsible_flag")
    private String responsibleFlag;
    /**
    * 项目得分分数
    */
    @ApiModelProperty("项目得分分数")
    @TableField("score")
    private String score;
    /**
    * 组排序字段
    */
    @ApiModelProperty("组排序字段")
    @TableField("group_sort_order")
    private Integer groupSortOrder;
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
    * 学院id
    */
    @ApiModelProperty("学院id")
    @TableField("college_id")
    private Long collegeId;
    /**
    * 学院名称
    */
    @ApiModelProperty("学院名称")
    @TableField("college_name")
    private String collegeName;
    /**
    * 隶属专业Id
    */
    @ApiModelProperty("隶属专业Id")
    @TableField("major_id")
    private Long majorId;
    /**
    * 专业名称
    */
    @ApiModelProperty("专业名称")
    @TableField("major_name")
    private String majorName;
    /**
    * 校区id
    */
    @ApiModelProperty("校区id")
    @TableField("campus_id")
    private Long campusId;
    /**
    * 校区名称
    */
    @ApiModelProperty("校区名称")
    @TableField("campus_name")
    private String campusName;

}
