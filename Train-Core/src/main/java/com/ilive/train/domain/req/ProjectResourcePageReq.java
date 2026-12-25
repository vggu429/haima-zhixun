package com.ilive.train.domain.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import com.ilive.common.core.domain.BaseQueryPage;

import java.util.List;

/**
 * 项目资源主表（个人项目 / 项目广场）分页查询请求入参
 * @author group3
 * @since 2026/11/19
 */
@Data
@ApiModel(value = "ProjectResource分页查询对象", description = "项目资源主表（个人项目 / 项目广场）")
public class ProjectResourcePageReq extends BaseQueryPage {

    private static final long serialVersionUID = 1L;

    /**
     * 项目名称（模糊）
     */
    @ApiModelProperty("项目名称（模糊）")
    private String projectTitle;

    /**
     * 应用领域
     */
    @ApiModelProperty("应用领域")
    private String fieldCategory;

    /**
     * 实训方式：PERSONAL 个人 / TEAM 团队
     */
    @ApiModelProperty("实训方式：PERSONAL 个人 / TEAM 团队")
    private String practiceMode;

    /**
     * 实训环境：NONE 无环境 / CODE_EDITOR 代码编辑器 / DEVOPS 全流程
     */
    @ApiModelProperty("实训环境：NONE 无环境 / CODE_EDITOR 代码编辑器 / DEVOPS 全流程")
    private String practiceEnv;

    /**
     * 公开范围：self 本校（当前租户）/ global 全域（平台全部公开项目）
     */
    @ApiModelProperty("公开范围：self 本校 / global 全域")
    private String scope;

    /**
     * 应用领域多选（与 fieldCategory 同时存在时优先多选）
     */
    @ApiModelProperty("应用领域多选")
    private List<String> fieldCategoryList;

    /**
     * 实训方式多选（与 practiceMode 同时存在时优先多选）
     */
    @ApiModelProperty("实训方式多选")
    private List<String> practiceModeList;

    /**
     * 实训环境多选（与 practiceEnv 同时存在时优先多选）
     */
    @ApiModelProperty("实训环境多选")
    private List<String> practiceEnvList;

    /**
     * 项目状态：DRAFT 建设中 / REVIEW 待审核 / REJECT 不通过 / APPROVED 通过
     */
    @ApiModelProperty("项目状态：DRAFT 建设中 / REVIEW 待审核 / REJECT 不通过 / APPROVED 通过")
    private String projectStatus;

    /**
     * 创建人业务用户ID（精确）
     */
    @ApiModelProperty("创建人业务用户ID（精确）")
    private Long creatorId;

    /**
     * 创建人姓名（模糊）
     */
    @ApiModelProperty("创建人姓名（模糊）")
    private String creatorName;

    /**
     * 学时下限（含，实训时长 >= hoursMin）
     */
    @ApiModelProperty("学时下限（含）")
    private Integer hoursMin;

    /**
     * 学时上限（含，实训时长 <= hoursMax）
     */
    @ApiModelProperty("学时上限（含）")
    private Integer hoursMax;

    /**
     * 数据权限编码（学院编码）：审核列表按当前登录人学院隔离，后端内部填充，前端不传
     */
    @ApiModelProperty("数据权限编码（学院编码，后端内部填充）")
    private String orgCode;

    /**
     * 排序方式：latest 最新发布（默认，按创建时间倒序）/ cite 引用最多（按 cite_count 倒序）
     */
    @ApiModelProperty("排序方式：latest 最新 / cite 引用最多")
    private String sortBy;

}
