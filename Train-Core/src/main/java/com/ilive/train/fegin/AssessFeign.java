package com.ilive.train.fegin;

import com.ilive.common.api.domain.dto.assess.AssessReportAddOrUpReq;
import com.ilive.common.api.domain.dto.assess.GetEvaluationByDisabetesTypeRespDTO;
import com.ilive.common.core.constant.ServiceNameConstants;
import com.ilive.common.core.domain.OutVo;
import com.ilive.train.client.AuthorizedFeignClient;
import com.ilive.train.config.FeignConfiguration;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@Component
@AuthorizedFeignClient(name = ServiceNameConstants.ASSESS_SERVICE, configuration = FeignConfiguration.class)
public interface AssessFeign {

    @PostMapping("/api/reportRecord/getQuestionnaireInfo")
    public OutVo<GetEvaluationByDisabetesTypeRespDTO> getQuestionnaireInfo(@RequestBody AssessReportAddOrUpReq req);

    @PostMapping("/api/reportRecord/getQuestionnaireInfo")
    public OutVo<GetEvaluationByDisabetesTypeRespDTO> getQuestionnaireInfo1(@RequestBody AssessReportAddOrUpReq req , @RequestHeader("saasId") String saasId, @RequestHeader("platformCode") String platformCode);

}
