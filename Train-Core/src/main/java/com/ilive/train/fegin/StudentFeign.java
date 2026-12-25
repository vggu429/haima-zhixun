package com.ilive.train.fegin;

import com.ilive.common.api.domain.dto.student.OrgStudentDTO;
import com.ilive.common.api.domain.dto.student.OrgStudentInfoDTO;
import com.ilive.common.core.constant.ServiceNameConstants;
import com.ilive.common.core.domain.OutVo;
import com.ilive.train.config.FeignConfiguration;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Component
@FeignClient(name = ServiceNameConstants.STUDENT_SERVICE, configuration = FeignConfiguration.class)
public interface StudentFeign {

    @GetMapping("/api/orgStudent/listOrgStudentByClazzIds")
    OutVo<Map<Long, Long>> listOrgStudentByClazzIds(@RequestParam("ids") List<Long> req);

    /**
     * 获取当前用户的学生基本信息
     */
    @GetMapping("/api/orgStudent/getStudentInfo")
    OutVo<OrgStudentInfoDTO> getStudentInfo();

}
