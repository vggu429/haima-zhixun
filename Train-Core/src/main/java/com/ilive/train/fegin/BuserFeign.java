package com.ilive.train.fegin;

import com.ilive.common.api.domain.dto.buser.*;
import com.ilive.common.core.constant.ServiceNameConstants;
import com.ilive.common.core.domain.OutVo;
import com.ilive.train.client.AuthorizedFeignClient;
import com.ilive.train.config.FeignConfiguration;
import com.ilive.train.domain.dto.UserPhonesRoleReq;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Component
@AuthorizedFeignClient(name = ServiceNameConstants.BUSER_SERVICE, configuration = FeignConfiguration.class)
public interface BuserFeign {

    @GetMapping("/api/v1/token/user-info")
    OutVo<LoginUserWrapExpandDTO> getUserInfoByToken();

    @GetMapping("/api/sys-user/v1/getPhonesByRole")
    OutVo<List<String>> getPhonesByRole(@SpringQueryMap UserPhonesRoleReq req);

    @GetMapping("/api/sys-user/v1/getSysUserPhonesByRole")
    OutVo<List<SysUserDTO>> getSysUserPhonesByRole(@SpringQueryMap UserPhonesRoleReq req);

    @GetMapping("/api/sys-user/v1/queryById")
    OutVo<SysUserQryDTO> queryById(@RequestParam("userId") Long userId);

    /**
     * 根据机构编码精确查询单个机构
     * @param orgCode 机构编码
     * @return 机构信息
     */
    @GetMapping("/api/sys-org/v1/getByOrgCode")
    OutVo<SysOrgListDTO> getByOrgCode(@RequestParam("orgCode") String orgCode);

}
