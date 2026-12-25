package com.ilive.train.domain.dto;

import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import java.time.LocalDate;
import java.util.List;

/**
 * 学生常态事项信息表
 * @author somnuscy
 * @since 2025/10/20
 */
@Data
@ApiModel(value = "ProcStudentRoutineTask数据传输对象", description = "学生常态事项信息表")
public class ProcStudentRoutineTaskDTO extends ProcStudentRoutineTaskDO {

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
     * 重复周期类型：按天/周/月
     */
    @ApiModelProperty("重复周期类型：按天/周/月")
    private String cycleType;

    @ApiModelProperty("关联事项配置提交集合")
    private List<ProcStudentRoutineTaskFileDTO> procStudentRoutineTaskFileDTOS;

}
