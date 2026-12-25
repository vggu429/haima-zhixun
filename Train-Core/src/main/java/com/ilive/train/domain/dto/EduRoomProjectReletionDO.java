package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 房间项目关系表
 * @author zhachang
 * @since 2026/04/20
 */
@Data
@ApiModel(value = "EduRoomProjectReletion数据对象", description = "房间项目关系表")
public class EduRoomProjectReletionDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 楼栋名称
     */
    @ApiModelProperty("楼栋名称")
    private String buildingName;
    /**
     * 楼栋id
     */
    @ApiModelProperty("楼栋id")
    private Long buildingId;
    /**
     * 楼层名称
     */
    @ApiModelProperty("楼层名称")
    private String floorName;
    /**
     * 楼层ID
     */
    @ApiModelProperty("楼层ID")
    private Long floorId;
    /**
     * 房间ID
     */
    @ApiModelProperty("房间ID")
    private Long roomId;
    /**
     * 房间名称
     */
    @ApiModelProperty("房间名称")
    private String roomName;
    /**
     * 项目ID
     */
    @ApiModelProperty("项目ID")
    private String projectId;
    /**
     * 项目名称
     */
    @ApiModelProperty("项目名称")
    private String projectName;
    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    private LocalDateTime createdTime;
    /**
     * 更新人
     */
    @ApiModelProperty("更新人")
    private String updatedBy;
    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    private LocalDateTime updatedTime;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    private String remark;

}
