package com.ilive.train.domain.dto;


import com.ilive.common.core.domain.BaseQueryPage;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.time.ZonedDateTime;
import java.io.Serializable;

/**
 * A DTO for the {@link DictItem} entity.
 */
@ApiModel(description = "系统字典项")
public class DictItemDTO extends BaseQueryPage implements Serializable {

    private Long id;

    /**
     * 字典id
     */
    @ApiModelProperty(value = "字典id")
    private Long dictId;

    /**
     * 数值
     */
    @ApiModelProperty(value = "数值")
    private String value;

    /**
     * 标签名
     */
    @ApiModelProperty(value = "标签名")
    private String label;

    /**
     * 类型
     */
    @ApiModelProperty(value = "类型")
    private String type;


    @ApiModelProperty(value = "子类型")
    private String childType;

    /**
     * 描述
     */
    @ApiModelProperty(value = "描述")
    private String description;

    /**
     * 排序
     */
    @ApiModelProperty(value = "排序")
    private Integer seq;


    private Integer status =1;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    /**
     * 逻辑删除标记 (0 正常 1 删除)
     */
    @ApiModelProperty(value = "逻辑删除标记 (0 正常 1 删除)")
    private Integer delFlag;

    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createdBy;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    private ZonedDateTime createdDate;

    /**
     * 最后一次修改人
     */
    @ApiModelProperty(value = "最后一次修改人")
    private String lastModifiedMy;

    /**
     * 最后一次修改时间
     */
    @ApiModelProperty(value = "最后一次修改时间")
    private ZonedDateTime lastModifiedDate;


    private String platformCode;


    public String getChildType() {
        return childType;
    }

    public void setChildType(String childType) {
        this.childType = childType;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getPlatformCode() {
        return platformCode;
    }

    public void setPlatformCode(String platformCode) {
        this.platformCode = platformCode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDictId() {
        return dictId;
    }

    public void setDictId(Long dictId) {
        this.dictId = dictId;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getSeq() {
        return seq;
    }

    public void setSeq(Integer seq) {
        this.seq = seq;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Integer getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(Integer delFlag) {
        this.delFlag = delFlag;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public ZonedDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(ZonedDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public String getLastModifiedMy() {
        return lastModifiedMy;
    }

    public void setLastModifiedMy(String lastModifiedMy) {
        this.lastModifiedMy = lastModifiedMy;
    }

    public ZonedDateTime getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(ZonedDateTime lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DictItemDTO)) {
            return false;
        }

        return id != null && id.equals(((DictItemDTO) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "BaseDictItemDTO{" +
            "id=" + getId() +
            ", dictId=" + getDictId() +
            ", value='" + getValue() + "'" +
            ", label='" + getLabel() + "'" +
            ", type='" + getType() + "'" +
            ", description='" + getDescription() + "'" +
            ", seq='" + getSeq() + "'" +
            ", remark='" + getRemark() + "'" +
            ", delFlag=" + getDelFlag() +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedMy='" + getLastModifiedMy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            "}";
    }
}
