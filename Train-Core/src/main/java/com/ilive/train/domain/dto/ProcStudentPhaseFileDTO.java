package com.ilive.train.domain.dto;

import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import javax.validation.constraints.NotBlank;

/**
 * 学生任务阶段附件表
 * @author zhachang
 * @since 2025/10/28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "ProcStudentPhaseFile数据传输对象", description = "学生任务阶段附件表")
public class ProcStudentPhaseFileDTO extends ProcStudentPhaseFileDO {

    private static final long serialVersionUID = 1L;
    /**
     * 文件访问URL
     */
    @ApiModelProperty("文件访问URL")
    @NotBlank(message = "文件URL不能为空")
    private String fileUrl;
    /**
     * 主键
     */
    @ApiModelProperty("主键")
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

}
