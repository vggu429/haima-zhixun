package com.ilive.train.domain.dto;

import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import java.util.List;

/**
 * 定阶任务表
 * @author zhachang
 * @since 2026/04/29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "ProcMaterialTask数据传输对象", description = "定阶任务表")
public class ProcMaterialTaskDTO extends ProcMaterialTaskDO {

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
     * 任务状态名称（0:未开始，1:进行中，2:已结束）
     */
    @ApiModelProperty("任务状态名称")
    private String taskStatusName;

    /**
     * 未定阶学生数量
     */
    @ApiModelProperty("未定阶学生数量")
    private Long ungradedCount=0l;

    /**
     * 定阶任务附件列表
     */
    @ApiModelProperty("定阶任务附件列表")
    private List<ProcMaterialTaskFileDTO> fileList;


//    /**
//     * 定阶任务学生关系列表
//     */
//    @ApiModelProperty("定阶任务学生关系列表")
//    private List<ProcMaterialTaskStudentRelationDTO> studentList;
}
