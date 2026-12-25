package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * 房间项目关系表实体
 * @author zhachang
 * @since 2026/04/20
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("edu_room_project_reletion")
@ApiModel(value = "EduRoomProjectReletion实体对象", description = "房间项目关系表")
public class EduRoomProjectReletion  {

    private static final long serialVersionUID = 1L;

    /**
    * 主键ID
    */
    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
    * 楼栋名称
    */
    @ApiModelProperty("楼栋名称")
    @TableField("building_name")
    private String buildingName;
    /**
    * 楼栋id
    */
    @ApiModelProperty("楼栋id")
    @TableField("building_id")
    private Long buildingId;
    /**
    * 楼层名称
    */
    @ApiModelProperty("楼层名称")
    @TableField("floor_name")
    private String floorName;
    /**
    * 楼层ID
    */
    @ApiModelProperty("楼层ID")
    @TableField("floor_id")
    private Long floorId;
    /**
    * 房间ID
    */
    @ApiModelProperty("房间ID")
    @TableField("room_id")
    private Long roomId;
    /**
    * 房间名称
    */
    @ApiModelProperty("房间名称")
    @TableField("room_name")
    private String roomName;
    /**
    * 项目ID
    */
    @ApiModelProperty("项目ID")
    @TableField("project_id")
    private String projectId;
    /**
    * 项目名称
    */
    @ApiModelProperty("项目名称")
    @TableField("project_name")
    private String projectName;
    /**
    * 创建时间
    */
    @ApiModelProperty("创建时间")
    @TableField("created_time")
    private LocalDateTime createdTime;
    /**
    * 更新人
    */
    @ApiModelProperty("更新人")
    @TableField("updated_by")
    private String updatedBy;
    /**
    * 更新时间
    */
    @ApiModelProperty("更新时间")
    @TableField("updated_time")
    private LocalDateTime updatedTime;
    /**
     * 备注
     */
    @ApiModelProperty("备注")
    @TableField("remark")
    private String remark;

}
