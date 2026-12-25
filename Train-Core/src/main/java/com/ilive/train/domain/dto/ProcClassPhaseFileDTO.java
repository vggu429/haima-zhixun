package com.ilive.train.domain.dto;

import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import java.util.ArrayList;
import java.util.List;

/**
 * 班级任务阶段附件表
 * @author somnuscy
 * @since 2025/10/20
 */
@Data
@ApiModel(value = "ProcClassPhaseFile数据传输对象", description = "班级任务阶段附件表")
public class ProcClassPhaseFileDTO extends ProcClassPhaseFileDO {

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
     * 允许删除标记（0:允许 1:不允许）
     */
    @ApiModelProperty("允许删除标记（0:允许 1:不允许）")
    private Integer allowedDel;

    @ApiModelProperty("标准成果物")
    private List<ProcClassPhaseFileDTO> standardFiles = new ArrayList<>();
    @ApiModelProperty("成果物模板")
    private List<ProcClassPhaseFileDTO> deliverableFiles = new ArrayList<>();
    @ApiModelProperty("任务资料")
    private List<ProcClassPhaseFileDTO> materialFiles = new ArrayList<>();
    @ApiModelProperty("任务成果-成果物")
    private List<ProcStudentPhaseFileDTO> artifactFiles = new ArrayList<>();
    @ApiModelProperty("视频讲解")
    private List<ProcClassPhaseFileDTO> videos = new ArrayList<>();
    @ApiModelProperty("AI评阅提示文件")
    private List<ProcClassPhaseFileDTO> aiprompts = new ArrayList<>();
}
