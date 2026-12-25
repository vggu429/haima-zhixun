package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@ApiModel("课程详情信息 DTO")
@Data
public class CourseDetailDTO {

    @ApiModelProperty("考核方式（0-考查, 1-考试）")
    public Integer assessWay;

    @ApiModelProperty("考核方式名称（如‘考试’）")
    public String assessWayName;

    @ApiModelProperty("课程目录数量")
    public Long catalogCount;

    @ApiModelProperty("课程编码（唯一标识）")
    public String code;

    @ApiModelProperty("是否实训课程（0-否，1-是）")
    public Integer courseFlag;

    @ApiModelProperty("课程讲义描述或内容摘要")
    public String courseHandout;

    @ApiModelProperty("课程讲义数量")
    public Integer courseHandoutCount;

    @ApiModelProperty("知识图谱节点列表")
    public List<CourseKnowledgeNodeGraphDTO> courseKnowledgeNodeGraphs = new ArrayList<>();

    @ApiModelProperty("课程模块编码（对应数据字典）")
    public String courseModule;

    @ApiModelProperty("课程模块名称（如‘通识课’、‘专业核心课’）")
    public String courseModuleName;

    @ApiModelProperty("课程性质（0-选修, 1-必修）")
    public Integer courseNature;

    @ApiModelProperty("课程性质名称（如‘必修’）")
    public String courseNatureName;

    @ApiModelProperty("课程大纲内容（富文本）")
    public String courseOutline;

    @ApiModelProperty("课程支撑材料信息")
    public CourseSupportMaterialDTO courseSupportMaterial = new CourseSupportMaterialDTO();

    @ApiModelProperty("课件数量")
    public Long coursewareCount;

    @ApiModelProperty("封面图片地址（URL）")
    public String coverUrl;

    @ApiModelProperty("创建人ID")
    public String createBy;

    @ApiModelProperty("创建人用户名")
    public String createByName;

    @ApiModelProperty("创建时间（格式：yyyy-MM-dd HH:mm:ss）")
    public String createTime;

    @ApiModelProperty("学分（支持小数，如 2.5）")
    public Double credit;

    @ApiModelProperty("考试题目总数")
    public Long examQuestionCount;

    @ApiModelProperty("课程练习题总数")
    public Long exerciseCount;

    @ApiModelProperty("学习完成方式说明（如‘完成视频+作业’）")
    public String finishWay;

    @ApiModelProperty("是否拥有权限（0-否，1-是）")
    public Integer haveAuth;

    @ApiModelProperty("主键ID")
    public String id;

    @ApiModelProperty("课程简介（支持HTML）")
    public String introduction;

    @ApiModelProperty("知识练习题数量")
    public Long knowledgeExerciseCount;

    @ApiModelProperty("知识图谱当前版本号")
    public Long knowledgeVersion;

    @ApiModelProperty("课程中文名称")
    public String name;

    @ApiModelProperty("课程英文名称")
    public String nameEn;

    @ApiModelProperty("实践学时")
    public Integer practiceHour;

    @ApiModelProperty("前置课程说明（可多门，逗号分隔）")
    public String preCourse;

    @ApiModelProperty("负责人ID（用户系统中的 userId）")
    public String principalBy;

    @ApiModelProperty("负责人姓名")
    public String principalByName;

    @ApiModelProperty("负责人类型（0-专任教师，1-企业导师）")
    public Integer principalPersonType;

    @ApiModelProperty("负责人类型名称（如‘企业导师’）")
    public String principalPersonTypeName;

    @ApiModelProperty("备注信息（管理员可见）")
    public String remark;

    @ApiModelProperty("前置资源数量（如文档、工具包等）")
    public Long resourceCount;

    @ApiModelProperty("开设学年（如 2024）")
    public Integer schoolYear;

    @ApiModelProperty("学生课程ID（与学习记录关联）")
    public String studentCourseId;

    @ApiModelProperty("标签数量（用于检索）")
    public Long tagCount;

    @ApiModelProperty("开设学期（1-第一学期，2-第二学期）")
    public Integer term;

    @ApiModelProperty("理论学时")
    public Integer theoryHour;

    @ApiModelProperty("最后修改人ID")
    public String updateBy;

    @ApiModelProperty("最后修改人用户名")
    public String updateByName;

    @ApiModelProperty("最后修改时间（格式：yyyy-MM-dd HH:mm:ss）")
    public String updateTime;

    @ApiModelProperty("专业课程版本号（如 v1.0）")
    public String version;

    @ApiModelProperty("视频总数")
    public Long videoCount;

    @ApiModelProperty("课程主视频地址（可播放链接）")
    public String videoUrl;

    // Getters and Setters
}
