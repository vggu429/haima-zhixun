package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 项目团队表
 * @author zhachang
 * @since 2025/09/23
 */
@Data
@ApiModel(value = "ResProjectTeam数据对象", description = "项目团队表")
public class ResProjectTeamDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 项目id
     */
    @ApiModelProperty("项目id")
    private String infoId;
    /**
     * 头像
     */
    @ApiModelProperty("头像")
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
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;

}
