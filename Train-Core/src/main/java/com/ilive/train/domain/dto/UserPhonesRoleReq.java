package com.ilive.train.domain.dto;


public class UserPhonesRoleReq {

    private String saasId;

    private String code;
    private String roleRepresentCode;

    private Long userId;


    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSaasId() {
        return saasId;
    }

    public void setSaasId(String saasId) {
        this.saasId = saasId;
    }

    public String getRoleRepresentCode() {
        return roleRepresentCode;
    }

    public void setRoleRepresentCode(String roleRepresentCode) {
        this.roleRepresentCode = roleRepresentCode;
    }
}
