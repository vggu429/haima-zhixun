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
 * 学院 / 租户实体（t_sys_org）。
 *
 * <p>SaaS 多租户隔离口径：每个学院一个组织编码，项目、用户均按 orgCode 归属。</p>
 *
 * @author group3
 * @since 2026/12/11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_sys_org")
public class SysOrg extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 学院编码（主键） */
    @TableId("org_code")
    private String orgCode;

    /** 学院名称 */
    @TableField("org_name")
    private String orgName;

    /** 联系人 */
    @TableField("contact")
    private String contact;

    /** 成员数（冗余统计） */
    @TableField("member_count")
    private Integer memberCount;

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
