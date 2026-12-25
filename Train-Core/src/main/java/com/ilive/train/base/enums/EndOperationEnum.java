package com.ilive.train.base.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 任务操作状态枚举
 * <p>
 * 该枚举定义了任务管理系统中的各种操作状态，
 * 包括任务的提交、催办、移交、取消以及审批等操作类型。
 * </p>
 *
 * @author YourName
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor
public enum EndOperationEnum {

    /**
     * 提交操作 - 用户首次提交任务或重新提交任务
     * <p>使用场景：新任务创建时的初始状态，或被驳回后重新提交</p>
     */
    SUBMIT("submit", "提交结项", "用户提交任务申请"),

    /**
     * 通过操作 - 审批人员同意任务申请
     * <p>使用场景：审核任务时给予通过决定</p>
     */
    APPROVE("approve", "通过", "审批通过任务申请"),

    /**
     * 不通过操作 - 审批人员拒绝任务申请
     * <p>使用场景：审核任务时给予驳回决定，通常需要说明原因</p>
     */
    REJECT("reject", "不通过", "审批驳回任务申请");

    /**
     * 操作代码，用于系统内部标识和数据库存储
     */
    private final String code;

    /**
     * 操作显示名称，用于前端界面展示
     */
    private final String displayName;

    /**
     * 操作详细描述，用于帮助用户理解该操作的含义和用途
     */
    private final String description;

    /**
     * 获取完整的操作信息字符串
     *
     * @return 格式化后的操作信息：code - displayName (description)
     */
    @Override
    public String toString() {
        return String.format("%s - %s (%s)", this.code, this.displayName, this.description);
    }

    /**
     * 根据操作代码获取对应的枚举实例
     * <p>支持忽略大小写的匹配</p>
     *
     * @param code 操作代码
     * @return 对应的TaskOperationEnum枚举实例
     * @throws IllegalArgumentException 当找不到匹配的操作代码时抛出异常
     */
    public static EndOperationEnum fromCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("操作代码不能为空");
        }

        for (EndOperationEnum operation : EndOperationEnum.values()) {
            if (operation.code.equalsIgnoreCase(code.trim())) {
                return operation;
            }
        }
        throw new IllegalArgumentException("未找到匹配的操作代码: " + code);
    }

    /**
     * 判断是否为审批类操作（通过或不通过）
     *
     * @return true表示是审批操作，false表示不是
     */
    public boolean isApprovalOperation() {
        return this == APPROVE || this == REJECT;
    }

}
