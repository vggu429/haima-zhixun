package com.ilive.train.handler;

import com.ilive.common.core.handler.TenantPlatformHandler;

import java.util.Arrays;
import java.util.List;

public class CoreTenantPlatformHandler extends TenantPlatformHandler {

    /**
     * 默认所有有表都要添加租户字段处理，需要忽略请在各自服务中重写
     * @param tableName
     * @return
     */
    @Override
    public boolean ignoreTable(String tableName) {
        // 定义不需要租户过滤的表名列表
        // t_course_info 为精简课程表，无 platform_code 列，需忽略平台过滤
        List<String> ignoreTables = Arrays.asList("edu_room_project_reletion", "t_course_info");
        return ignoreTables.contains(tableName);
    }

}
