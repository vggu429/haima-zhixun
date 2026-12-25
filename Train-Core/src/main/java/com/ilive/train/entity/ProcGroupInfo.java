package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 项目分组表实体
 * @author zhachang
 * @since 2025/11/03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("proc_group_info")
@ApiModel(value = "ProcGroupInfo实体对象", description = "项目分组表")
public class ProcGroupInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 分组人数
    */
    @ApiModelProperty("分组人数")
    @TableField("group_size")
    private Integer groupSize;
    /**
    * 分组名称
    */
    @ApiModelProperty("分组名称")
    @TableField("group_name")
    private String groupName;
    /**
    * 班级项目id
    */
    @ApiModelProperty("班级项目id")
    @TableField("class_info_id")
    private String classInfoId;
    /**
    * 组长名字
    */
    @ApiModelProperty("组长名字")
    @TableField("leader_name")
    private String leaderName;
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
    /**
    * 组长是否任务分工（0 未分工 1 已分工）
    */
    @ApiModelProperty("组长是否任务分工（0 未分工 1 已分工）")
    @TableField("leader_flag")
    private String leaderFlag;
    /**
    * 1 打过分 0 没打过
    */
    @ApiModelProperty("1 打过分 0 没打过")
    @TableField("score_flag")
    private String scoreFlag;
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
    * 项目得分分数
    */
    @ApiModelProperty("项目得分分数")
    @TableField("score")
    private String score;
    /**
    * 关联教学安排id
    */
    @ApiModelProperty("关联教学安排id")
    @TableField("arr_info_id")
    private String arrInfoId;
    /**
    * 资源项目关联id
    */
    @ApiModelProperty("资源项目关联id")
    @TableField("res_info_id")
    private String resInfoId;

}
