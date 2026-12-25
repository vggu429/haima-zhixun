package com.ilive.train.domain.dto;

import com.ilive.train.domain.dto.ConfMaterialFileDTO;
import lombok.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ilive.common.core.annotations.DateFormat;

import java.util.List;

/**
 * 项目素材基本信息表
 * @author zhachang
 * @since 2026/03/12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "ConfProjectMaterial数据传输对象", description = "项目素材基本信息表")
public class ConfProjectMaterialDTO extends ConfProjectMaterialDO {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ApiModelProperty("主键ID")
    private Long id;


    private List<ConfMaterialFileDTO> files ;

}
