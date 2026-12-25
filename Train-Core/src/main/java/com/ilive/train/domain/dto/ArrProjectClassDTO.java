package com.ilive.train.domain.dto;

import com.ilive.train.entity.ArrClassTeacher;
import com.ilive.train.entity.ProcClassFile;
import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import java.util.ArrayList;
import java.util.List;

/**
 * 教学安排-项目班级表
 * @author zhachang
 * @since 2025/10/10
 */
@Data
@ApiModel(value = "ArrProjectClass数据传输对象", description = "教学安排-项目班级表")
public class ArrProjectClassDTO extends ArrProjectClassDO {

    private static final long serialVersionUID = 1L;

    /**
     * 教师列表
     */
    @ApiModelProperty("教师列表")
    private List<ArrClassTeacher> teachers = new ArrayList<>();
    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private String id;
    /**
     * 数据状态（1:激活，0:禁用）
     */
    @ApiModelProperty("数据状态（1:激活，0:禁用）")
    private String status;
    /**
     * 逻辑删除标记 (0:正常 1:删除)
     */
    @ApiModelProperty("逻辑删除标记 (0:正常 1:删除)")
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

    @ApiModelProperty("结项文件")
    private List<ProcClassFile> endFiles;

}
