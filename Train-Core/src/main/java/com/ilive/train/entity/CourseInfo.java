package com.ilive.train.entity;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;

/**
 * 课程信息表（精简）实体
 * 说明：本表为精简设计，仅 id / course_code / course_name 三列，
 * 不继承 BaseEntity，避免 MyBatis-Plus 把不存在的审计字段带入 SQL。
 *
 * @author group3
 * @since 2026/11/19
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("t_course_info")
public class CourseInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId("id")
    private String id;
    /**
     * 课程编码
     */
    @TableField("course_code")
    private String courseCode;
    /**
     * 课程名称
     */
    @TableField("course_name")
    private String courseName;

}
