package com.ilive.train.domain.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * 任务评阅结果 DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskReviewResultDTO {

    /**
     * 评分
     */
    private Double score;

    /**
     * 评语/评论
     */
    private String comment;

}
