package com.ilive.train.base.enums;

public enum ProjectAttachmentTypeEnum {

    PROJECT_MATERIAL("project_material", "项目资料"),
    VIDEO("video", "AI讲解视频"),
    VIDEO_EXPLANATION("video_explanation", "视频说明");

    private final String code;
    private final String name;

    ProjectAttachmentTypeEnum(String code, String name) {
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
    public static ProjectAttachmentTypeEnum fromCode(String code) {
        for (ProjectAttachmentTypeEnum type : ProjectAttachmentTypeEnum.values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return PROJECT_MATERIAL; // 默认返回项目资料
    }
}
