package com.ilive.train.domain.dto;

import com.baomidou.mybatisplus.annotation.TableField;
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
 * 教学安排-阶段信息表
 * @author zhachang
 * @since 2025/10/10
 */
@Data
@ApiModel(value = "ArrProjectPhase数据传输对象", description = "教学安排-阶段信息表")
public class ArrProjectPhaseDTO extends ArrProjectPhaseDO {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "角色名称")
    private String roleName;

    @ApiModelProperty(value = "任务类型名称")
    private String projectTypeName;

    @ApiModelProperty(value = "是否是代码类型 1代表是代码 0代表不是")
    private String codeType;

    @ApiModelProperty("标准成果物")
    @NotEmpty(message = "标准成果物必须要填",groups = TaskGroup.class)
    private List<ArrPhaseFileDTO> standardFiles = new ArrayList<>();
    @ApiModelProperty("成果物模板")
    private List<ArrPhaseFileDTO> deliverableFiles = new ArrayList<>();
    @ApiModelProperty("任务资料")
    private List<ArrPhaseFileDTO> materialFiles = new ArrayList<>();
    @ApiModelProperty("阶段讲解")
    private List<ArrPhaseFileDTO> videos = new ArrayList<>();

    @ApiModelProperty("评分指标")
    private List<ArrScoringItemDTO> scoringItemDTOS = new ArrayList<>();

    @ApiModelProperty("关联id")
    @TableField("arrScoreItemId")
    private String arrScoreItemId ;

    @ApiModelProperty("权重")
    @TableField("weight")
    private String weight;

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private String id;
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

}
