package com.ilive.train.handler;

import com.ilive.common.core.handler.TenantSaasHandler;

import java.util.Arrays;
import java.util.List;

public class CoreTenantSaasHandler extends TenantSaasHandler {

    /**
     * 默认所有有表都要添加租户字段处理，需要忽略请在各自服务中重写
     * @param tableName
     * @return
     */
    @Override
    public boolean ignoreTable(String tableName) {
        // t_course_info 为精简课程表，无 saas_id 列，需忽略租户过滤
        List<String> ignoreTables = Arrays.asList("res_project_info", "edu_room_project_reletion", "t_course_info");
        return ignoreTables.contains(tableName);
    }
}
