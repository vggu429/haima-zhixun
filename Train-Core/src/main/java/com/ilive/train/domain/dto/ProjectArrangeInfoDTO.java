
package com.ilive.train.domain.dto;

import com.ilive.common.api.domain.dto.basic.EduClazzTeacherRelationDTO;
import com.ilive.common.api.domain.dto.student.EduClazzStudentRelationDTO;
import com.ilive.train.entity.ConfMaterialProcessRecord;
import com.ilive.train.entity.ProcProjectMaterialProcess;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 项目安排信息响应DTO
 * @author zhachang
 * @since 2026/04/22
 */
@Data
@ApiModel(value = "ProjectArrangeInfoDTO", description = "项目安排信息响应")
public class ProjectArrangeInfoDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("项目基本信息")
    private ConfProjectMaterialDTO projectMaterial;

    @ApiModelProperty("房间项目关系列表")
    private List<EduRoomProjectReletionDTO> roomProjectRelations;

    @ApiModelProperty("项目教学班关系列表")
    private List<ConfMaterialClazzRelationDTO> clazzRelations;

    @ApiModelProperty("项目班级教师关系列表")
    private List<ConfMaterialMentorRelationDTO> classTeacherRelations;

    @ApiModelProperty("项目班级学生关系列表")
    private List<ConfMaterialStudentRelationDTO> classStudentRelations;

    @ApiModelProperty("文件内容")
    private List<ConfMaterialFileDTO> files ;

    @ApiModelProperty("课程化设计内容")
    private ConfMaterialCourseDesignDTO confMaterialCourseDesignDTO;

    @ApiModelProperty("岗位数据")
    private List<ConfMaterialJobPositionDTO> confMaterialJobPositionDTOS;

    @ApiModelProperty("参与专业")
    private List<ConfMaterialParticipatingMajorDTO> confMaterialParticipatingMajorDTOS;


    @ApiModelProperty("课程化设计退回内容")
    private ConfMaterialProcessRecord kchsjBackProcessRecord;


    @ApiModelProperty("初审内容")
    private ConfMaterialProcessRecord csProcessRecord;

    @ApiModelProperty("复审内容")
    private ConfMaterialProcessRecord fsProcessRecord;

    @ApiModelProperty("项目过程管理数据")
    private ProcProjectMaterialProcessDTO procProjectMaterialProcess;

    @ApiModelProperty("课程项目关联列表")
    private List<ConfMaterialCourseProjectDTO> confMaterialCourseProjectDTOS;

    @ApiModelProperty("项目训练目标列表")
    private List<ConfMaterialDesignGoalDTO> confMaterialDesignGoalDTOS;
}
