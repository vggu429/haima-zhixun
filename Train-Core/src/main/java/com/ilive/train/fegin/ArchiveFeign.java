package com.ilive.train.fegin;

import com.ilive.common.api.domain.dto.archives.ArchiveMasterDTO;
import com.ilive.common.core.constant.ServiceNameConstants;
import com.ilive.common.core.domain.OutVo;
import com.ilive.train.client.AuthorizedFeignClient;
import com.ilive.train.config.FeignConfiguration;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Component
@AuthorizedFeignClient(name = ServiceNameConstants.ARCHIVES_SERVICE, configuration = FeignConfiguration.class)
public interface ArchiveFeign {

    @GetMapping("/api/archiveMaster/getById")
    public OutVo<ArchiveMasterDTO> getArchiveById(@RequestParam("id") Long id);

}
