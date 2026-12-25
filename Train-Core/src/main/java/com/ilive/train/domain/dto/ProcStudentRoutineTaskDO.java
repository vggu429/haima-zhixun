package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * 学生常态事项信息表
 * @author somnuscy
 * @since 2025/10/20
 */
@Data
@ApiModel(value = "ProcStudentRoutineTask数据对象", description = "学生常态事项信息表")
public class ProcStudentRoutineTaskDO implements Serializable {

    private  static final long serialVersionUID = 1L;
    /**
     * 班级项目主表ID
     */
    @ApiModelProperty("班级项目主表ID")
    private String classInfoId;
    /**
     * 分组项目主表ID
     */
    @ApiModelProperty("分组项目主表ID")
    private Long groupInfoId;
    /**
     * 学生项目主表ID
     */
    @ApiModelProperty("学生项目主表ID")
    private Long studentInfoId;
    /**
     * 学生student_id
     */
    @ApiModelProperty("学生student_id")
    private Long studentId;
    /**
     * 学生user_id
     */
    @ApiModelProperty("学生user_id")
    private Long studentUserId;
    /**
     * 学生名字
     */
    @ApiModelProperty("学生名字")
    private String studentName;

    /**
     * 数据权限编码
     */
    @ApiModelProperty("数据权限编码")
    private String orgCode;
    /**
     * 租户ID
     */
    @ApiModelProperty("租户ID")
    private Long saasId;
    /**
     * 逻辑平台编码
     */
    @ApiModelProperty("逻辑平台编码")
    private String platformCode;
    /**
     * 关联事项配置id
     */
    @ApiModelProperty("关联事项配置id")
    private Long configRoutineTaskId;
    /**
     * 关联实训资料地址
     */
    @ApiModelProperty("关联实训资料地址")
    private String templateFileUrl;
    /**
     * 实训资料文件名
     */
    @ApiModelProperty("实训资料文件名")
    private String templateFileName;
    /**
     * 提交时间
     */
    @ApiModelProperty("提交时间")
    private LocalDate submitDate;
    /**
     * 提交截止时间
     */
    @ApiModelProperty("提交截止时间")
    private LocalDate submitEndDate;
    /**
     * 重复周期类型：按天/周/月
     */
    @ApiModelProperty("重复周期类型：按天/周/月")
    private String cycleType;
    /**
     * 排序号
     */
    @ApiModelProperty("排序号")
    private Integer sortOrder;
    @ApiModelProperty("事项名称")
    private String routineTaskName;
}
