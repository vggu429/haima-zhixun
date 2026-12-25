package com.ilive.train.domain.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import com.ilive.train.domain.dto.ProjectResourceDO;
import com.ilive.train.domain.dto.PhaseTaskDTO;
import com.ilive.train.domain.dto.ProjectFileDTO;

import java.util.List;

/**
 * 项目资源主表（个人项目 / 项目广场）请求入参（新增、修改）
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "ProjectResource新增对象", description = "项目资源主表（个人项目 / 项目广场）")
public class ProjectResourceReq extends ProjectResourceDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID（编辑时必传，新增时不传）
     */
    @ApiModelProperty("主键ID（编辑时必传，新增时不传）")
    private String id;

    /**
     * 涉及课程ID列表（前端下拉多选回传）
     */
    @ApiModelProperty("涉及课程ID列表（前端下拉多选回传）")
    private List<String> courseIds;

    /**
     * 项目资料附件列表（"上传资料"步骤回传；封面 / 视频仍走主表字段）
     */
    @ApiModelProperty("项目资料附件列表")
    private List<ProjectFileDTO> files;

    /**
     * 阶段任务树（"任务阶段"步骤回传，阶段 → 任务两层）
     */
    @ApiModelProperty("阶段任务树（阶段 → 任务两层）")
    private List<PhaseTaskDTO> phases;

}
