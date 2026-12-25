package com.ilive.train.domain.dto;

import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import java.util.List;

/**
 * 项目资源主表（个人项目 / 项目广场）
 * @author group3
 * @since 2026/11/19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "ProjectResource数据传输对象", description = "项目资源主表（个人项目 / 项目广场）")
public class ProjectResourceDTO extends ProjectResourceDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ApiModelProperty("主键ID")
    private String id;
    /**
     * 数据状态（1:激活，0:禁用）
     */
    @ApiModelProperty("数据状态（1:激活，0:禁用）")
    private String status;
    /**
     * 逻辑删除标记（已删除时存储主键ID，未删除为0）
     */
    @ApiModelProperty("逻辑删除标记（已删除时存储主键ID，未删除为0）")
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
     * 涉及课程列表（详情回显）
     */
    @ApiModelProperty("涉及课程列表（详情回显）")
    private List<CourseInfoDTO> courses;

    /**
     * 项目资料文件列表（封面 / 说明视频 / 附件）
     */
    @ApiModelProperty("项目资料文件列表")
    private List<ProjectFileDTO> files;

    /**
     * 阶段任务树（阶段 → 子任务，含完成状态）
     */
    @ApiModelProperty("阶段任务树（阶段 → 子任务）")
    private List<PhaseTaskDTO> phases;

}
