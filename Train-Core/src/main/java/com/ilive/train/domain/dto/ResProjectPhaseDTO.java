package com.ilive.train.domain.dto;

import com.ilive.train.domain.validate.TaskGroup;
import com.ilive.train.entity.ResPhaseFile;
import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import javax.validation.constraints.NotEmpty;
import java.util.ArrayList;
import java.util.List;

/**
 * 阶段信息表
 * @author zhachang
 * @since 2025/09/15
 */
@Data
@ApiModel(value = "ResProjectPhase数据传输对象", description = "阶段信息表")
public class ResProjectPhaseDTO extends ResProjectPhaseDO {

    private static final long serialVersionUID = 1L;
    /**
     * 任务类型
     */
    @ApiModelProperty("任务类型名称")
    private String projectTypeName;

    @ApiModelProperty(value = "是否是代码类型 1代表是代码 0代表不是")
    private String codeType;
    /**
     * 角色
     */
    @ApiModelProperty("角色名称")
    private String roleName;
    @ApiModelProperty("主键ID")
    private String id;
    @ApiModelProperty("租户ID")
    private Long saasId;
    @ApiModelProperty("数据状态（1:激活，0:禁用）")
    private String status;
    @ApiModelProperty("逻辑删除标记 (0:正常 1:删除)")
    private String delFlag;
    @ApiModelProperty("创建人")
    private String createdBy;
    @ApiModelProperty("创建时间（yyyy-MM-dd HH:mm:ss）")
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createdDate;
    @ApiModelProperty("最后一次修改人")
    private String lastModifiedBy;
    @ApiModelProperty("最后一次修改时间（yyyy-MM-dd HH:mm:ss）")
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String lastModifiedDate;

    @ApiModelProperty("标准成果物")
    @NotEmpty(message = "标准成果物必须要填",groups = TaskGroup.class)
    private List<ResPhaseFile> standardFiles = new ArrayList<>();
    @ApiModelProperty("成果物模板")
    private List<ResPhaseFile> deliverableFiles = new ArrayList<>();
    @ApiModelProperty("任务资料")
    private List<ResPhaseFile> materialFiles = new ArrayList<>();
    @ApiModelProperty("讲解视频")
    private List<ResPhaseFile> videos = new ArrayList<>();
}
