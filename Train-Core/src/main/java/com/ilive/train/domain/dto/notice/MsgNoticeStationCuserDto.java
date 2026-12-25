package com.ilive.train.domain.dto.notice;

import lombok.Data;

/**
 * MsgNoticeStationCuserDto
 */
@Data
public class MsgNoticeStationCuserDto {
    /**
     * 跳转地址（病程患者端小程序(iUser)）
     */
    private String appletpUrl;
    /**
     * 待办事项类型【数据字典 KEY_BEHAVIOR】
     */
    private String behaviorCode;
    /**
     * 对应模块的业务id
     */
    private Long businessId;
    /**
     * 推送内容
     */
    private String content;
    private String createdBy;
    private String createdDate;
    /**
     * 截止时间
     */
    private String deadline;
    /**
     * 待办完成时间
     */
    private String downTime;
    /**
     * 跳转地址（h5）
     */
    private String h5Url;
    /**
     * 主键
     */
    private Long id;
    /**
     * 跳转地址（慢病管理患者端APP(iLog)）
     */
    private String ilogpUrl;
    /**
     * 删除标记：0-未删除，1-已删除
     */
    private Long isDelete;
    private String lastModifiedBy;
    private String lastModifiedDate;
    /**
     * 名字
     */
    private String name;
    /**
     * 发送所需参数Json格式
     */
    private String param;
    /**
     * 接收人id（就诊人id）
     */
    private Long pullId;
    /**
     * 备注
     */
    private String remark;
    /**
     * 推送失败原因
     */
    private String resultContent;
    /**
     * 跳转地址（病程患者端预诊机器人APP(iRobot)）
     */
    private String robotUrl;
    /**
     * 租户号
     */
    private Long saasId;
    /**
     * 站内信次级类型
     */
    private String secondaryType;
    /**
     * 发送次数 超过5次不再发送
     */
    private Long sendNum;
    /**
     * 推送状态： 0-未推送； 1-推送成功； 2-推送失败； -1-失败不再发送
     */
    private Long sendStatus;
    /**
     * 推送时间
     */
    private String sendTime;
    /**
     * 站内信[已读/未读]：0-未读（默认）；1-已读；待办[已完成/待完成]：0-待完成（默认）；1-已完成；
     */
    private Long stationStatus;
    /**
     * 站内信类型：1-待办； 2-站内信；
     */
    private String stationType;
    /**
     * 标题
     */
    private String title;
    private String titleSub;
    /**
     * 接收user_id
     */
    private Long userId;

}
