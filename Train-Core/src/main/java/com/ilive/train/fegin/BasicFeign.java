package com.ilive.train.fegin;

import com.ilive.common.api.domain.dto.basic.EduClazzTeacherRelationDTO;
import com.ilive.common.api.domain.dto.basic.SaasDTO;
import com.ilive.common.api.domain.dto.basic.edu.*;
import com.ilive.common.api.domain.dto.basic.health.DoctorArchiveRelationDTO;
import com.ilive.common.core.constant.ServiceNameConstants;
import com.ilive.common.core.domain.OutVo;
import com.ilive.train.config.FeignConfiguration;
import com.ilive.train.domain.dto.DictItemDTO;
import com.ilive.train.domain.dto.EduCalendarWeekDetailDTO;
import com.ilive.train.domain.dto.OssPolicyInfoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Component
@FeignClient(name = ServiceNameConstants.BASIC_SERVICE, configuration = FeignConfiguration.class)
public interface BasicFeign {

    @GetMapping("/api/saas/allSaas")
    OutVo<List<SaasDTO>> getAllSaas();

    @GetMapping("/api/BaseDictItemResource/listAll")
    OutVo<List<DictItemDTO>> getDictItemlistAll(@RequestParam("type") String type);

    @GetMapping("/api/doctorArchiveRelation/getRelationsByArchiveId")
    OutVo<List<DoctorArchiveRelationDTO>> getRelationsByArchiveId(@RequestParam("doctorId") Long doctorId , @RequestParam("saasId") Long saasId, @RequestParam("mstatus") String mstatus );

    @GetMapping("/api/oss/getOssPolicyInfo")
    OutVo<List<OssPolicyInfoDTO>> getOssPolicyInfo(@RequestParam("type") Integer type);

    /**
     * 查询单个楼栋信息
     * @param id id
     */
    @GetMapping("/api/twin/eduBuildingInfo/getById")
    OutVo<EduBuildingInfoDTO> getEduBuildingInfoById(@RequestParam("id") Long id);

    /**
     * 查询单个楼层信息
     * @param id id
     */
    @GetMapping("/api/twin/eduFloorInfo/getById")
    OutVo<EduFloorInfoDTO> getEduFloorInfoById(@RequestParam("id") Long id);

    /**
     * 查询单个房间信息
     * @param id id
     */
    @GetMapping("/api/twin/eduRoomInfo/getById")
    OutVo<EduRoomInfoDTO> getEduRoomInfoById(@RequestParam("id") Long id);

    /**
     * 查询单个产业信息
     * @param id id
     */
    @GetMapping("/api/twin/eduIndustryInfo/getById")
    OutVo<EduIndustryInfoDTO> getEduIndustryInfoById(@RequestParam("id") Long id);

    /**
     * 批量查询产业信息
     */
    @PostMapping("/api/twin/eduIndustryInfo/listByIds")
    OutVo<List<EduIndustryInfoDTO>> listEduIndustryInfoByIds(@RequestBody List<Long> ids);

    /**
     * 查询产业信息列表
     */
    @PostMapping("/api/eduIndustryInfo/list")
    OutVo<List<EduIndustryInfoDTO>> listEduIndustryInfo();

    /**
     * 查询单个企业信息
     * @param id id
     */
    @GetMapping("/api/twin/eduEnterpriseInfo/getById")
    OutVo<EduEnterpriseInfoDTO> getEduEnterpriseInfoById(@RequestParam("id") Long id);

    /**
     * 批量查询企业信息
     */
    @PostMapping("/api/twin/eduEnterpriseInfo/listByIds")
    OutVo<List<EduEnterpriseInfoDTO>> listEduEnterpriseInfoByIds(@RequestBody List<Long> ids);


    @GetMapping("/api/eduClazzTeacherRelation/listByProjectId")
    List<EduClazzTeacherRelationDTO> listEduClazzTeacherRelationByProjectId(@RequestParam("projectId") Long projectId);

    /**
     * 获取当前用户的教职工基本信息
     * @return EduTeacherInfoDTO
     */
    @GetMapping("/api/orgTeacher/getTeacherInfo")
    OutVo<EduTeacherInfoDTO> getTeacherInfo();

    /**
     * 根据ID查询教师信息
     * @param id 教师ID
     * @return OrgTeacherDTO
     */
    @GetMapping("/api/orgTeacher/getById")
    OutVo<OrgTeacherDTO> getTeacherById(@RequestParam("id") Long id);

    /**
     * 根据用户ID查询教师信息
     * @param userId 用户ID
     * @return OrgTeacherDTO
     */
    @GetMapping("/api/orgTeacher/getByUserId")
    OutVo<OrgTeacherDTO> getTeacherByUserId(@RequestParam("userId") Long userId);

    /**
     * 根据用户名查询教师信息
     * @param userName 用户名/工号
     * @param saasId 租户ID
     * @param platformCode 平台编码
     * @return OrgTeacherDTO
     */
    @GetMapping("/api/orgTeacher/getByUserName")
    OutVo<OrgTeacherDTO> getTeacherByUserName(
        @RequestParam("userName") String userName,
        @RequestParam(value = "saasId", required = false) Long saasId,
        @RequestParam(value = "platformCode", required = false) String platformCode);

    /**
     * 获取最新校历的周列表（根据开始和结束时间）
     * @param startTime 开始时间（格式: yyyy-MM-dd 或 yyyy-MM-dd HH:mm:ss）
     * @param endTime 结束时间（格式: yyyy-MM-dd 或 yyyy-MM-dd HH:mm:ss）
     * @return 周列表
     */
    @GetMapping("/api/eduCalendar/getLatestWithWeeks")
    OutVo<List<EduCalendarWeekDetailDTO>> getLatestWithWeeks(
            @RequestParam(value = "startTime", required = false) String startTime,
            @RequestParam(value = "endTime", required = false) String endTime,
            @RequestParam(value = "saasId", required = false) Long saasId,
            @RequestParam(value = "platformCode", required = false) String platformCode);

    /**
     * 查询校历列表（根据学年和学期）
     * @param schoolYear 学年
     * @param schoolTerm 学期
     * @return 校历列表
     */
    @GetMapping("/api/eduCalendar/list")
    OutVo<List<EduCalendarDTO>> listEduCalendar(
            @RequestParam(value = "schoolYear", required = false) String schoolYear,
            @RequestParam(value = "schoolTerm", required = false) String schoolTerm,
            @RequestParam(value = "saasId", required = false) Long saasId,
            @RequestParam(value = "platformCode", required = false) String platformCode);

    /**
     * 查询学院介绍信息列表（根据机构编码）
     * @param orgCode 机构编码
     * @return 学院介绍信息列表
     */
    @GetMapping("/api/collegeIntroduction/list")
    OutVo<List<CollegeIntroductionDTO>> listCollegeIntroduction(@RequestParam(value = "orgCode", required = false) String orgCode);

    /**
     * 根据ID查询校区信息
     * @param id 校区ID
     * @return 校区信息
     */
    @GetMapping("/api/schoolCampus/getById")
    OutVo<SchoolCampusDTO> getSchoolCampusById(@RequestParam("id") Long id);

}
