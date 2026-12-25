package com.ilive.train.domain.dto;

import com.ilive.train.domain.validate.AddGroupPosition;
import com.ilive.train.domain.validate.UpdateGroupPosition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.Digits;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 岗位信息表
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@ApiModel(value = "ConfMaterialJobPosition数据对象", description = "岗位信息表")
public class  ConfMaterialJobPositionDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 所属企业ID
     */
    @ApiModelProperty("所属企业ID")
    private Long enterpriseId;

    /**
     * 所属项目ID
     */
    @ApiModelProperty("所属项目ID")
    private Long materialId;

    /**
     * 岗位名称，如：产品经理、全栈工程师、测试工程师
     */
    @ApiModelProperty("岗位名称，如：产品经理、全栈工程师、测试工程师")
    @NotBlank(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, message = "未填写岗位名称请填写")
    @Size(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, min = 2, max = 30, message = "岗位名称应在2-30字内")
    private String positionName;

    /**
     * 岗位职责
     */
    @ApiModelProperty("岗位职责")
    @NotBlank(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, message = "未填写岗位职责请填写")
    @Size(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, min = 1, max = 500, message = "岗位职责应在500字内")
    private String positionDuty;

    /**
     * 任职要求
     */
    @ApiModelProperty("任职要求")
    @NotBlank(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, message = "未填写任职要求请填写")
    @Size(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, min = 1, max = 500, message = "任职要求应在500字内")
    private String jobRequirement;

    /**
     * 需求数量（单位：个），如：5
     */
    @ApiModelProperty("需求数量（单位：个），如：5")
    @NotNull(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, message = "未填写需求数量请填写")
    @Positive(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, message = "需求数量必须大于0")
    @Digits(integer = 10, fraction = 0, groups = {AddGroupPosition.class, UpdateGroupPosition.class}, message = "需求数量必须是整数")
    private Integer demandQuantity;

    /**
     * 发布时间，年-月-日
     */
    @ApiModelProperty("发布时间，年-月-日")
    @NotNull(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, message = "未填写发布时间请填写")
    private LocalDate publishDate;

    /**
     * 截止时间，年-月-日
     */
    @ApiModelProperty("截止时间，年-月-日")
    @NotNull(groups = {AddGroupPosition.class, UpdateGroupPosition.class}, message = "未填写截止时间请填写")
    private LocalDate deadlineDate;

    /**
     * 备注
     */
    @ApiModelProperty("备注")
    @Size(groups = {AddGroupPosition.class, UpdateGroupPosition.class},max = 200,message = "备注不能超过200字")
    private String remark;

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
