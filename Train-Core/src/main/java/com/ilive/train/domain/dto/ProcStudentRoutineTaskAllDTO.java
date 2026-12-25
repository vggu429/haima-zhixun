package com.ilive.train.domain.dto;

import com.ilive.common.core.annotations.DateFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 学生常态事项信息表
 * @author somnuscy
 * @since 2025/10/20
 */
@Data
@ApiModel(value = "ProcStudentRoutineTaskAllDTO数据传输对象", description = "学生常态事项信息表")
public class ProcStudentRoutineTaskAllDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("标签名称")
    private String name;

    @ApiModelProperty("标签下的事项")
    private List<ProcStudentRoutineTaskDTO> procteStudentRoutineTaskDTOList;

}
