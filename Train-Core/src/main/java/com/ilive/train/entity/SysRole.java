package com.ilive.train.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ilive.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * 角色实体（t_sys_role）。
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_sys_role")
public class SysRole extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 角色码（主键） */
    @TableId("role_code")
    private String roleCode;

    /** 角色名称 */
    @TableField("role_name")
    private String roleName;

    /** 职责描述 */
    @TableField("description")
    private String description;

    /** 关联菜单路径（逗号分隔） */
    @TableField("menus")
    private String menus;

    /** 是否内置角色（内置不可删除）：1 是 / 0 否 */
    @TableField("builtin")
    private String builtin;

    /** 状态：ENABLED 启用 / DISABLED 禁用 */
    @TableField("status")
    private String status;

    /** 租户ID */
    @TableField(value = "saas_id", fill = FieldFill.INSERT)
    private Long saasId;

    /** 逻辑平台编码 */
    @TableField(value = "platform_code", fill = FieldFill.INSERT)
    private String platformCode;
}
