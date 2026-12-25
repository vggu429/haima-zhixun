package com.ilive.train.entity;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import com.ilive.common.core.domain.BaseEntity;
import lombok.experimental.SuperBuilder;

/**
 * 测试表实体
 * @author somnuscy
 * @since 2025/08/22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@TableName("tab_test")
public class TabTest extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 姓名
     */
    @TableField("name")
    private String name;
    /**
     * 性别
     */
    @TableField("sex")
    private String sex;
    /**
     * 数据权限编码
     */
    @TableField("org_code")
    private String orgCode;
    /**
     * 租户ID
     */
    @TableField("saas_id")
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @TableField("platform_code")
    private String platformCode;

}
