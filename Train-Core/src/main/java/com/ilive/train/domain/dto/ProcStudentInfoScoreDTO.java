package com.ilive.train.domain.dto;

import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import java.util.ArrayList;
import java.util.List;

/**
 * 学生项目表（包含班级、分组关系）
 * @author zhachang
 * @since 2025/10/23
 */
@Data
@ApiModel(value = "ProcStudentInfoScoreDTO", description = "有阶段")
public class ProcStudentInfoScoreDTO extends ProcStudentInfoDTO {

    private static final long serialVersionUID = 1L;

    private List<ProcGroupPhaseJxDTO> phase = new ArrayList<>();

}
