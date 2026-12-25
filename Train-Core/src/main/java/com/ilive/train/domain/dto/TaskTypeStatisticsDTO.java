package com.ilive.train.domain.dto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.math.BigDecimal;

@Data
@ApiModel(description = "任务类型统计信息")
public class TaskTypeStatisticsDTO {

    @ApiModelProperty(value = "任务类型ID", example = "1")
    private Long id ;

    @ApiModelProperty(value = "任务类型名称", example = "开发任务")
    private String name;

    @ApiModelProperty(value = "我的任务数量", example = "5")
    private Integer myCount = 0;

    @ApiModelProperty(value = "总任务数量", example = "20")
    private Integer totalCount = 0;

    @ApiModelProperty(value = "总学习时长", example = "40.50")
    private BigDecimal sumStudyHours = BigDecimal.ZERO;

    @ApiModelProperty(value = "我的学习时长", example = "15.20")
    private BigDecimal myStudyHours = BigDecimal.ZERO;

    // 可选：添加计算字段
    @ApiModelProperty(value = "完成率(%)", example = "25.00")
    private BigDecimal completionRate;

    // 可选：添加计算字段的getter方法
    public BigDecimal getCompletionRate() {
        if (totalCount != null && totalCount > 0) {
            BigDecimal myCountDecimal = new BigDecimal(myCount != null ? myCount : 0);
            BigDecimal totalCountDecimal = new BigDecimal(totalCount);
            return myCountDecimal.multiply(new BigDecimal("100"))
                .divide(totalCountDecimal, 1, BigDecimal.ROUND_HALF_UP);
        }
        return BigDecimal.ZERO;
    }
}
