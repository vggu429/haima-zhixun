package com.ilive.train.domain.dto;

import com.ilive.train.entity.ProcMaterialTaskStudentRelation;
import lombok.Data;

/**
 * 任务关系与周次信息的组合DTO
 *
 * @author zhachang
 * @since 2025/06/09
 */
@Data
public class TaskRelationWithWeekDTO {
    /**
     * 任务学生关系实体
     */
    private ProcMaterialTaskStudentRelation relation;
    
    /**
     * 周次信息
     */
    private String weekNum;
}
