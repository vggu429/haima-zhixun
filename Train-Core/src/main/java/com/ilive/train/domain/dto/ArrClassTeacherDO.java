package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 教学安排-项目班级与实训老师关联表
 * @author zhachang
 * @since 2025/10/10
 */
@Data
@ApiModel(value = "ArrClassTeacher数据对象", description = "教学安排-项目班级与实训老师关联表")
public class ArrClassTeacherDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目班级ID(arr_project_class的id)
     */
    @ApiModelProperty("项目班级ID(arr_project_class的id)")
    private String classId;
    /**
     * 项目id
     */
    @ApiModelProperty("项目id")
    private String infoId;
    /**
     * 头像URL
     */
    @ApiModelProperty("头像URL")
    private String headUrl;
    /**
     * 形象照
     */
    @ApiModelProperty("形象照")
    private String imagePhoto;
    /**
     * 用户ID
     */
    @ApiModelProperty("用户ID")
    private String userId;
    /**
     * 教师ID
     */
    @ApiModelProperty("教师ID")
    private String teacherId;
    /**
     * 用户名称
     */
    @ApiModelProperty("用户名称")
    private String userName;
    /**
     * 用户真实名称
     */
    @ApiModelProperty("用户真实名称")
    private String nickName;
    /**
     * 是否主负责人（1是，0否）
     */
    @ApiModelProperty("是否主负责人（1是，0否）")
    private String isMain;
    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 权限机构名称
     */
    @ApiModelProperty("权限机构名称")
    private String orgName;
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

}
