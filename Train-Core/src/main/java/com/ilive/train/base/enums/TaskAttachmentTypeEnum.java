package com.ilive.train.base.enums;
public enum TaskAttachmentTypeEnum {

    STANDARD_DELIVERABLE("standard_deliverable", "标准成果物"),
    DELIVERABLE_TEMPLATE("deliverable_template", "成果物模板"),
    ARTIFACT("artifact", "任务成果-成果物"),
    AIPROMPT("aiprompt", "评阅提示词文件"),
    VIDEO("video", "讲解视频"),
    TASK_MATERIAL("task_material", "任务资料");

    private final String code;
    private final String name;

    TaskAttachmentTypeEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    // 根据编码获取枚举值
    public static TaskAttachmentTypeEnum fromCode(String code) {
        for (TaskAttachmentTypeEnum type : TaskAttachmentTypeEnum.values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
