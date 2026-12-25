package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 项目团队表实体
 * @author zhachang
 * @since 2025/09/23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("res_project_team")
@ApiModel(value = "ResProjectTeam实体对象", description = "项目团队表")
public class ResProjectTeam extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 项目id
    */
    @ApiModelProperty("项目id")
    @TableField("info_id")
    private String infoId;
    /**
    * 头像
    */
    @ApiModelProperty("头像")
    @TableField("head_url")
    private String headUrl;
    /**
    * 形象照
    */
    @ApiModelProperty("形象照")
    @TableField("image_photo")
    private String imagePhoto;
    /**
    * 用户ID
    */
    @ApiModelProperty("用户ID")
    @TableField("user_id")
    private String userId;
    /**
    * 教师ID
    */
    @ApiModelProperty("教师ID")
    @TableField("teacher_id")
    private String teacherId;
    /**
    * 用户名称
    */
    @ApiModelProperty("用户名称")
    @TableField("user_name")
    private String userName;
    /**
    * 用户真实名称
    */
    @ApiModelProperty("用户真实名称")
    @TableField("nick_name")
    private String nickName;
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
    @TableField("saas_id")
    private Long saasId;
    /**
    * 逻辑平台编码
    */
    @ApiModelProperty("逻辑平台编码")
    @TableField("platform_code")
    private String platformCode;
    /**
    * 备注
    */
    @ApiModelProperty("备注")
    @TableField("remark")
    private String remark;

}
