package com.ilive.train.base.context;

import java.util.*;

/**
 * 审核流程上下文
 */
public class AuditContext {
    private String processId;
    private String operator;
    private String comment; // 审核意见
    private Map<String, Object> attributes;

    public AuditContext(String processId, String operator) {
        this.processId = processId;
        this.operator = operator;
        this.attributes = new HashMap<>();
    }

    // getters and setters
    public String getProcessId() { return processId; }
    public void setProcessId(String processId) { this.processId = processId; }
    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public Map<String, Object> getAttributes() { return attributes; }
    public void setAttribute(String key, Object value) { this.attributes.put(key, value); }
    public Object getAttribute(String key) { return this.attributes.get(key); }
}
