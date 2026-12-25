package com.ilive.train.domain.dto;

import lombok.*;
import com.ilive.common.core.annotations.DateFormat;

/**
 * 测试表
 * @author somnuscy
 * @since 2025/08/22
 */
@Data
public class TabTestDTO extends TabTestDO {

    private static final long serialVersionUID = 1L;

    private Long id;
    /**
     * 租户ID
     */
    private Long saasId;
    /**
     * 状态（1激活，0禁用）
     */
    private String status;
    /**
     * 逻辑删除标记 (0 正常 1 删除)
     */
    private String delFlag;
    /**
     * 创建人
     */
    private String createdBy;
    /**
     * 创建时间
     */
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String createdDate;
    /**
     * 最后一次修改人
     */
    private String lastModifiedBy;
    /**
     * 最后一次修改时间
     */
    @DateFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String lastModifiedDate;

}
