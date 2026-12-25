package com.ilive.train.domain.dto;

import com.ilive.train.domain.validate.TaskGroup;
import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import javax.validation.constraints.NotEmpty;
import java.util.ArrayList;
import java.util.List;

/**
 * 班级项目阶段信息表
 * @author zhachang
 * @since 2025/10/27
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "ProcClassPhase数据传输对象", description = "班级项目阶段信息表")
public class ProcClassPhaseDTO extends ProcClassPhaseDO {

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
    @ApiModelProperty("附件")
    private List<ProcClassPhaseFileDTO> files = new ArrayList<>();

    @ApiModelProperty("标准成果物")
    private List<ProcClassPhaseFileDTO> standardFiles = new ArrayList<>();
    @ApiModelProperty("成果物模板")
    private List<ProcClassPhaseFileDTO> deliverableFiles = new ArrayList<>();
    @ApiModelProperty("任务资料")
    private List<ProcClassPhaseFileDTO> materialFiles = new ArrayList<>();
    @ApiModelProperty("阶段讲解视频")
    private List<ProcClassPhaseFileDTO> videos = new ArrayList<>();
    @ApiModelProperty("AI评阅提示语文件")
    private List<ProcClassPhaseFileDTO> aiprompts = new ArrayList<>();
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
