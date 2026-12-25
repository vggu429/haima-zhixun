package com.ilive.train.domain.dto;

import lombok.*;
import java.io.Serializable;

/**
 * 测试表
 * @author somnuscy
 * @since 2025/08/22
 */
@Data
public class TabTestDO implements Serializable {

    private  static final long serialVersionUID = 1L;

    /**
     * 姓名
     */
    private String name;
    /**
     * 性别
     */
    private String sex;
    /**
     * 数据权限编码
     */
    private String orgCode;
    /**
     * 租户ID
     */
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    private String platformCode;

}
