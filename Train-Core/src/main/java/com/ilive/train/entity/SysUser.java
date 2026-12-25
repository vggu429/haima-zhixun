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
 * 系统用户实体（t_sys_user）。
 *
 * <p>课程建设范围内的管理员账号管理台账；真实工号开户、密码签发仍由认证中心统一处理，
 * 本表维护账号与角色、所属学院的对应关系，启用 / 禁用状态。</p>
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_sys_user")
public class SysUser extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @TableId("id")
    private String id;

    /** 工号（登录名） */
    @TableField("username")
    private String username;

    /** 姓名 */
    @TableField("name")
    private String name;

    /** 所属学院编码（租户隔离） */
    @TableField("org_code")
    private String orgCode;

    /** 所属学院名称（冗余展示） */
    @TableField("org_name")
    private String orgName;

    /** 角色码：BUILDER / MANAGER / ADMIN */
    @TableField("role_code")
    private String roleCode;

    /** 角色名称（冗余展示） */
    @TableField("role_name")
    private String roleName;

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
