package com.ilive.train.fegin;

import com.ilive.common.api.domain.dto.cuser.CuserDTO;
import com.ilive.common.api.domain.dto.cuser.TokenDTO;
import com.ilive.common.api.domain.dto.cuser.UserCheckDTO;
import com.ilive.common.core.constant.ServiceNameConstants;
import com.ilive.common.core.domain.OutVo;
import com.ilive.train.client.AuthorizedFeignClient;
import com.ilive.train.config.FeignConfiguration;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

@Component
@AuthorizedFeignClient(name = ServiceNameConstants.CUSER_SERVICE, configuration = FeignConfiguration.class)
public interface CuserFeign {

    @PostMapping("/cuser/q/byToken")
    OutVo<CuserDTO> getCuserByToken(@RequestBody TokenDTO token);

    @PostMapping("/cuser/add")
    OutVo<CuserDTO> addCuser(@RequestBody CuserDTO cUser, @RequestHeader("channelId") String channelId);

    @PostMapping("/cuser/e/checkUser")
    OutVo<Boolean> checkCUser(@RequestBody UserCheckDTO cUser);

    @GetMapping("/cuser/q/{id}")
    OutVo<CuserDTO> getCUser(@PathVariable("id") Long id);

}
