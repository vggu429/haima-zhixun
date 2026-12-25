package com.ilive.train.domain.dto;

import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import java.math.BigDecimal;

/**
 * 房间项目关系表
 * @author zhachang
 * @since 2026/04/20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "EduRoomProjectReletion数据传输对象", description = "房间项目关系表")
public class EduRoomProjectReletionDTO extends EduRoomProjectReletionDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ApiModelProperty("主键ID")
    private Long id;
    /**
     * 数据状态（1:激活，0:禁用）
     */
    @ApiModelProperty("数据状态（1:激活，0:禁用）")
    private String status;
    /**
     * 逻辑删除标记 (0:正常 1:删除)
     */
    @ApiModelProperty("逻辑删除标记 (0:正常 1:删除)")
    private String delFlag;
    /**
     * 创建人
     */
    @ApiModelProperty("创建人")
    private String createdBy;
    /**
     * 创建时间（yyyy-MM-dd HH:mm:ss）
     */
    @ApiModelProperty("创建时间（yyyy-MM-dd HH:mm:ss）")
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createdDate;
    /**
     * 最后一次修改人
     */
    @ApiModelProperty("最后一次修改人")
    private String lastModifiedBy;
    /**
     * 最后一次修改时间（yyyy-MM-dd HH:mm:ss）
     */
    @ApiModelProperty("最后一次修改时间（yyyy-MM-dd HH:mm:ss）")
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String lastModifiedDate;

    /**
     * 校区ID
     */
    @ApiModelProperty("校区ID")
    private Long campusId;

    /**
     * 校区名称
     */
    @ApiModelProperty("校区名称")
    private String campusName;

    /**
     * 楼栋编号
     */
    @ApiModelProperty("楼栋编号")
    private String buildingCode;

    /**
     * 楼层编号
     */
    @ApiModelProperty("楼层编号")
    private String floorCode;

    /**
     * 房间号
     */
    @ApiModelProperty("房间号")
    private String roomNumber;

    /**
     * 房间类型
     */
    @ApiModelProperty("房间类型，字典：办公室、会议室、路演厅")
    private String roomType;

    /**
     * 房间介绍
     */
    @ApiModelProperty("房间介绍")
    private String roomDesc;

    /**
     * 房间面积（㎡）
     */
    @ApiModelProperty("房间面积（㎡）")
    private BigDecimal roomArea;

    /**
     * 工位数
     */
    @ApiModelProperty("工位数（单位个）")
    private Integer workstationCount;

    /**
     * 主要设备情况
     */
    @ApiModelProperty("主要设备情况")
    private String equipmentInfo;

    /**
     * 房间状态
     */
    @ApiModelProperty("房间状态")
    private String roomStatus;
}
