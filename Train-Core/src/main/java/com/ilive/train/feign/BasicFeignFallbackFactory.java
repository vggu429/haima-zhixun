package com.ilive.train.feign;

import com.ilive.common.api.domain.dto.basic.edu.EduCourseDTO;
import com.ilive.common.api.domain.dto.basic.edu.OrgTeacherDTO;
import com.ilive.common.core.domain.OutVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * BasicFeign降级工厂
 * @author somnuscy
 * @since 2026/07/06
 */
@Slf4j
@Component
public class BasicFeignFallbackFactory implements FallbackFactory<BasicFeign> {

    @Override
    public BasicFeign create(Throwable cause) {
        return new BasicFeign() {
            @Override
            public OutVo<EduCourseDTO> getCourseByCode(String courseCode) {
                log.error("调用Basic服务查询课程信息失败，courseCode: {}", courseCode, cause);
                return OutVo.error("调用Basic服务失败");
            }

            @Override
            public OutVo<OrgTeacherDTO> getTeacherByWorkNumber(String workNumber, Long saasId, String platformCode) {
                log.error("调用Basic服务查询教师信息失败，workNumber: {}, saasId: {}, platformCode: {}", 
                    workNumber, saasId, platformCode, cause);
                return OutVo.error("调用Basic服务失败");
            }
        };
    }
}
