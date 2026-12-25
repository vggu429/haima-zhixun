package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;

/**
 * 项目分组表
 * @author zhachang
 * @since 2025/11/03
 */
@Data
@ApiModel(value = "ProcGroupInfo数据对象", description = "项目分组表")
public class ProcGroupInfoDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 分组人数
     */
    @ApiModelProperty("分组人数")
    private Integer groupSize;
    /**
     * 分组名称
     */
    @ApiModelProperty("分组名称")
    private String groupName;
    /**
     * 班级项目id
     */
    @ApiModelProperty("班级项目id")
    private String classInfoId;
    /**
     * 组长名字
     */
    @ApiModelProperty("组长名字")
    private String leaderName;
    /**
     * 组长userid
     */
    @ApiModelProperty("组长userid")
    private Long leaderUserId;
    /**
     * 组长studentid
     */
    @ApiModelProperty("组长studentid")
    private Long leaderStudentId;
    /**
     * 组长是否任务分工（0 未分工 1 已分工）
     */
    @ApiModelProperty("组长是否任务分工（0 未分工 1 已分工）")
    private String leaderFlag;
    /**
     * 1 打过分 0 没打过
     */
    @ApiModelProperty("1 打过分 0 没打过")
    private String scoreFlag;
    /**
     * 排序字段
     */
    @ApiModelProperty("排序字段")
    private Integer sortOrder;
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
    /**
     * 项目得分分数
     */
    @ApiModelProperty("项目得分分数")
    private String score;
    /**
     * 关联教学安排id
     */
    @ApiModelProperty("关联教学安排id")
    private String arrInfoId;
    /**
     * 资源项目关联id
     */
    @ApiModelProperty("资源项目关联id")
    private String resInfoId;

}
