package com.ilive.train.domain.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.ilive.train.domain.validate.TaskGroup;
import com.ilive.train.entity.ProcClassPhaseFile;
import com.ilive.train.entity.ProcStudentPhaseFile;
import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;
import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.Validate;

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
public class PhaseDTO extends ProcPhaseDTO {

    private static final long serialVersionUID = 1L;
    /**
     * 是否是ai评阅
     */
    @ApiModelProperty("AI评阅标识,评阅过标识")
    private String isAiReviewed = "0";

    @ApiModelProperty(value = "角色名称")
    private String roleName;

    @ApiModelProperty(value = "任务类型名称")
    private String projectTypeName;

    @ApiModelProperty(value = "是否是代码类型 1代表是代码 0代表不是")
    private String codeType;

    @ApiModelProperty("标准成果物")
    private List<ProcClassPhaseFileDTO> standardFiles = new ArrayList<>();
    @ApiModelProperty("成果物模板")
    private List<ProcClassPhaseFileDTO> deliverableFiles = new ArrayList<>();
    @ApiModelProperty("任务资料")
    private List<ProcClassPhaseFileDTO> materialFiles = new ArrayList<>();
    @ApiModelProperty("任务成果-成果物")
    @Validate
    private List<ProcStudentPhaseFileDTO> artifactFiles = new ArrayList<>();
    @ApiModelProperty("视频讲解")
    private List<ProcClassPhaseFileDTO> videos = new ArrayList<>();
    @ApiModelProperty("AI评阅提示文件")
    private List<ProcClassPhaseFileDTO> aiprompts = new ArrayList<>();

}
