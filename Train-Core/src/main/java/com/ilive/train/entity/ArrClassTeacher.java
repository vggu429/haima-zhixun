package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 教学安排-项目班级与实训老师关联表实体
 * @author zhachang
 * @since 2025/10/10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("arr_class_teacher")
@ApiModel(value = "ArrClassTeacher实体对象", description = "教学安排-项目班级与实训老师关联表")
public class ArrClassTeacher extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
    * 主键
    */
    @TableId("id")
    private String id;
    /**
    * 项目班级ID(arr_project_class的id)
    */
    @ApiModelProperty("项目班级ID(arr_project_class的id)")
    @TableField("class_id")
    private String classId;
    /**
    * 项目id
    */
    @ApiModelProperty("项目id")
    @TableField("info_id")
    private String infoId;
    /**
    * 头像URL
    */
    @ApiModelProperty("头像URL")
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
    * 是否主负责人（1是，0否）
    */
    @ApiModelProperty("是否主负责人（1是，0否）")
    @TableField("is_main")
    private String isMain;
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

}
