package com.ilive.train.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;
import com.baomidou.mybatisplus.annotation.*;
import com.ilive.common.core.domain.BaseEntity;

/**
 * 项目资料附件实体（t_project_file）
 *
 * <p>对齐现有库表列：id / project_id / file_name / file_type / file_url / file_size / sort_order
 * / file_description + 审计与租户列。fileExtension 为前端按文件名派生的后缀，库表无对应列，
 * 标记 exist=false，仅在 DTO 传输时使用。</p>
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_project_file")
public class ProjectFile extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @TableId("id")
    private String id;

    /** 关联项目ID（t_project_resource.id） */
    @TableField("project_id")
    private String projectId;

    /** 资料名称 */
    @TableField("file_name")
    private String fileName;

    /** 文件大小（字节） */
    @TableField("file_size")
    private Long fileSize;

    /** 资料类型：INTRO 简介文档 / REQUIREMENT 需求文档 / SOURCE 源码 / VIDEO 演示视频 / IMAGE 图片 / FILE 附件 */
    @TableField("file_type")
    private String fileType;

    /** 文件访问 URL */
    @TableField("file_url")
    private String fileUrl;

    /** 排序号 */
    @TableField("sort_order")
    private Integer sortOrder;

    /** 租户ID */
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;

    /** 逻辑平台编码 */
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;

    /** 文件说明（AI 解析或人工填写，落库 t_project_file.file_description） */
    @TableField("file_description")
    private String fileDescription;

    /** 文件后缀（不含点号，库表无对应列，仅 DTO 传输，不入库） */
    @TableField(exist = false)
    private String fileExtension;
}
