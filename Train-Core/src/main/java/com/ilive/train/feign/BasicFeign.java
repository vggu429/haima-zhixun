package com.ilive.train.feign;

import com.ilive.common.api.domain.dto.basic.edu.EduCourseDTO;
import com.ilive.common.api.domain.dto.basic.edu.OrgTeacherDTO;
import com.ilive.common.core.domain.OutVo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Basic服务Feign客户端
 * @author somnuscy
 * @since 2026/07/06
 */
@FeignClient(name = "basic", fallbackFactory = BasicFeignFallbackFactory.class)
public interface BasicFeign {

    /**
     * 根据课程代码查询课程信息
     * @param courseCode 课程代码
     * @return 课程信息
     */
    @GetMapping("/api/eduCourse/getByCourseCode")
    OutVo<EduCourseDTO> getCourseByCode(@RequestParam("courseCode") String courseCode);

    /**
     * 根据工号查询教师信息
     * @param workNumber 工号
     * @return 教师信息
     */
    @GetMapping("/api/orgTeacher/getTeacherByWorkNumber")
    OutVo<OrgTeacherDTO> getTeacherByWorkNumber(
        @RequestParam("userName") String workNumber,
        @RequestParam(value = "saasId", required = false) Long saasId,
        @RequestParam(value = "platformCode", required = false) String platformCode
    );

}
