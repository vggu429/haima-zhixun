package com.ilive.train.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 学生实战成绩周报表响应对象(表格友好型)
 */
@Data
@ApiModel(value = "StudentPracticeWeekReportTableDTO", description = "学生实战成绩周报表响应-表格友好型")
public class StudentPracticeWeekReportTableDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 表头配置列表（两层树结构）
     * 例如: [
     *   {"key": "studentNo", "title": "学号", "width": 120, "fixed": "left"},
     *   {"key": "studentName", "title": "姓名", "width": 100, "fixed": "left"},
     *   {
     *     "key": "week_1",
     *     "title": "第1周",
     *     "subTitle": "9/1-9/7",
     *     "width": 140,
     *     "children": [
     *       {"key": "week_1_score", "title": "周分数", "width": 70},
     *       {"key": "week_1_level", "title": "周定阶", "width": 70}
     *     ]
     *   },
     *   {
     *     "key": "week_2",
     *     "title": "第2周",
     *     "subTitle": "9/8-9/14",
     *     "width": 140,
     *     "children": [
     *       {"key": "week_2_score", "title": "周分数", "width": 70},
     *       {"key": "week_2_level", "title": "周定阶", "width": 70}
     *     ]
     *   }
     * ]
     */
    @ApiModelProperty("表头配置列表")
    private List<ColumnConfig> columns;

    /**
     * 数据列表
     * 例如: [
     *   {"studentNo": "2023001", "studentName": "张三", "week_1": {"score": "85.5", "level": "良好"}, "week_2": {...}},
     *   {"studentNo": "2023002", "studentName": "李四", "week_1": {...}, "week_2": {...}}
     * ]
     */
    @ApiModelProperty("数据列表")
    private List<Map<String, Object>> dataSource;
}
