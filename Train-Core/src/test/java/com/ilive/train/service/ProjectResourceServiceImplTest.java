package com.ilive.train.service;

import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.builder.MapperBuilderAssistant;
import org.junit.jupiter.api.BeforeAll;
import com.ilive.common.api.domain.dto.others.CurrentUser;
import com.ilive.common.core.domain.ResultPage;
import com.ilive.train.base.utils.TokenUtil;
import com.ilive.train.domain.dto.ProjectResourceDTO;
import com.ilive.train.domain.req.ProjectResourcePageReq;
import com.ilive.train.entity.ProjectResource;
import com.ilive.train.mapper.ProjectAuditLogMapper;
import com.ilive.train.mapper.ProjectCourseRelMapper;
import com.ilive.train.mapper.ProjectResourceMapper;
import com.ilive.train.security.auth.AuthInterceptor;
import com.ilive.train.security.auth.LocalTokenService;
import com.ilive.train.service.impl.ProjectResourceServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * ProjectResourceServiceImpl 单元测试类
 * <p>
 * 不连接数据库、不启动 Spring 容器，使用 Mockito 模拟 Mapper / TokenUtil，
 * 重点验证分页入参兜底、创建人筛选条件、登录人覆盖与 DTO 转换。
 *
 * @author group3
 */
@ExtendWith(MockitoExtension.class)
class ProjectResourceServiceImplTest {

    @Mock
    private ProjectResourceMapper projectResourceMapper;
    @Mock
    private ProjectCourseRelMapper projectCourseRelMapper;
    @Mock
    private ProjectAuditLogMapper projectAuditLogMapper;
    @Mock
    private TokenUtil tokenUtil;

    @InjectMocks
    private ProjectResourceServiceImpl projectResourceService;

    @BeforeAll
    static void initLambdaCache() {
        // 纯单测没有 MyBatis 启动流程，LambdaQueryWrapper 解析列名所需的 Lambda 缓存缺失，
        // 这里手动初始化 ProjectResource 的 TableInfo，使 getSqlSegment() 能正常解析列名。
        MapperBuilderAssistant assistant =
                new MapperBuilderAssistant(new MybatisConfiguration(), "");
        TableInfoHelper.initTableInfo(assistant, ProjectResource.class);
    }

    @BeforeEach
    void setUp() {
        // @InjectMocks 走构造器注入后不会再注入父类 ServiceImpl 的 baseMapper 字段，这里手动反射注入
        ReflectionTestUtils.setField(projectResourceService, "baseMapper", projectResourceMapper);
        // 纯 Mockito 单测不启动 Spring 容器，@Value 开关不会被注入（boolean 默认 false），
        // 会使 safeCurrentUser() 在本地 Principal 为空时直接返回 null、不触发 TokenUtil。
        // 这里显式打开 Feign 用户解析分支，使下面针对 TokenUtil 的打桩与验证真实生效。
        ReflectionTestUtils.setField(projectResourceService, "feignUserResolveEnabled", true);
        // 清理可能由同 JVM 其他用例残留的请求上下文，保证 localCurrentUser() 稳定走“无本地主体”分支
        RequestContextHolder.resetRequestAttributes();
        // 默认让 selectPage 原样返回传入的 Page（空页），需要数据的用例单独打桩；
        // 用 lenient 避免个别用例重新打桩后被严格模式判定为多余
        lenient().when(projectResourceMapper.selectPage(any(Page.class), any(LambdaQueryWrapper.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    @DisplayName("广场分页：page/pageSize 非法时兜底为第1页、每页10条")
    void squarePage_illegalPageParam_fallbackToDefault() {
        ProjectResourcePageReq req = new ProjectResourcePageReq();
        req.setPage(0);
        req.setPageSize(0);

        projectResourceService.squarePage(req);

        ArgumentCaptor<Page> pageCaptor = ArgumentCaptor.forClass(Page.class);
        verify(projectResourceMapper).selectPage(pageCaptor.capture(), any(LambdaQueryWrapper.class));
        Page<?> actualPage = pageCaptor.getValue();
        assertEquals(1L, actualPage.getCurrent(), "page 小于 1 应兜底为 1");
        assertEquals(10L, actualPage.getSize(), "pageSize 小于 1 应兜底为 10");
    }

    @Test
    @DisplayName("广场分页：pageSize 超过上限时截断为100")
    void squarePage_pageSizeOverLimit_truncateTo100() {
        ProjectResourcePageReq req = new ProjectResourcePageReq();
        req.setPage(2);
        req.setPageSize(500);

        projectResourceService.squarePage(req);

        ArgumentCaptor<Page> pageCaptor = ArgumentCaptor.forClass(Page.class);
        verify(projectResourceMapper).selectPage(pageCaptor.capture(), any(LambdaQueryWrapper.class));
        assertEquals(2L, pageCaptor.getValue().getCurrent(), "合法页码应保留");
        assertEquals(100L, pageCaptor.getValue().getSize(), "pageSize 应被截断为上限 100");
    }

    @Test
    @DisplayName("广场分页：creatorId 非空时查询条件包含 creator_id 精确筛选")
    @SuppressWarnings("unchecked")
    void squarePage_creatorIdPresent_appendCreatorIdCondition() {
        ProjectResourcePageReq req = new ProjectResourcePageReq();
        req.setCreatorId(123L);

        projectResourceService.squarePage(req);

        ArgumentCaptor<LambdaQueryWrapper> wrapperCaptor =
                ArgumentCaptor.forClass(LambdaQueryWrapper.class);
        verify(projectResourceMapper).selectPage(any(Page.class), wrapperCaptor.capture());
        String sqlSegment = wrapperCaptor.getValue().getSqlSegment();
        assertTrue(sqlSegment.contains("creator_id"), "creatorId 非空时应拼接 creator_id 精确条件");
        assertTrue(sqlSegment.contains("project_status"), "广场应固定 project_status 条件");
    }

    @Test
    @DisplayName("广场分页：creatorId 为空时不拼接 creator_id 条件")
    @SuppressWarnings("unchecked")
    void squarePage_creatorIdAbsent_noCreatorIdCondition() {
        ProjectResourcePageReq req = new ProjectResourcePageReq();

        projectResourceService.squarePage(req);

        ArgumentCaptor<LambdaQueryWrapper> wrapperCaptor =
                ArgumentCaptor.forClass(LambdaQueryWrapper.class);
        verify(projectResourceMapper).selectPage(any(Page.class), wrapperCaptor.capture());
        assertTrue(!wrapperCaptor.getValue().getSqlSegment().contains("creator_id"),
                "creatorId 为空时不应拼接 creator_id 条件");
    }

    @Test
    @DisplayName("广场分页：有记录时正确转换为 DTO 并返回分页信息")
    void squarePage_withRecords_convertToDto() {
        ProjectResource entity = new ProjectResource();
        entity.setId("proj_001");
        entity.setProjectTitle("校园二手交易平台");
        Page<ProjectResource> resultPage = new Page<>(1, 10, 1);
        resultPage.setRecords(Collections.singletonList(entity));
        when(projectResourceMapper.selectPage(any(Page.class), any(LambdaQueryWrapper.class)))
                .thenReturn(resultPage);

        ProjectResourcePageReq req = new ProjectResourcePageReq();
        ResultPage<ProjectResourceDTO> result = projectResourceService.squarePage(req);

        assertNotNull(result);
        assertEquals(1L, result.getTotalNumber());
        assertEquals(1, result.getData().size());
        assertEquals("proj_001", result.getData().get(0).getId());
        assertEquals("校园二手交易平台", result.getData().get(0).getProjectTitle());
    }

    @Test
    @DisplayName("我的项目：有登录态时用当前登录人ID覆盖前端入参，防止越权")
    @SuppressWarnings("unchecked")
    void myPage_withLogin_overrideCreatorId() {
        CurrentUser currentUser = new CurrentUser();
        currentUser.setId(999L);
        currentUser.setUserName("luoxiao");
        when(tokenUtil.getCurrentUserIfTokenPresent()).thenReturn(currentUser);

        ProjectResourcePageReq req = new ProjectResourcePageReq();
        req.setCreatorId(1L); // 前端伪造的他人 ID

        projectResourceService.myPage(req);

        assertEquals(999L, req.getCreatorId(), "服务端应以当前登录人 ID 覆盖前端入参");
        ArgumentCaptor<LambdaQueryWrapper> wrapperCaptor =
                ArgumentCaptor.forClass(LambdaQueryWrapper.class);
        verify(projectResourceMapper).selectPage(any(Page.class), wrapperCaptor.capture());
        assertTrue(wrapperCaptor.getValue().getSqlSegment().contains("creator_id"),
                "有登录态时应按登录人 creator_id 过滤");
    }

    @Test
    @DisplayName("我的项目：无登录态时兜底不过滤、不抛异常")
    @SuppressWarnings("unchecked")
    void myPage_withoutLogin_noForceFilter() {
        when(tokenUtil.getCurrentUserIfTokenPresent()).thenReturn(null);

        ProjectResourcePageReq req = new ProjectResourcePageReq();
        ResultPage<ProjectResourceDTO> result = projectResourceService.myPage(req);

        assertNotNull(result, "无登录态也应正常返回，不阻断流程");
        ArgumentCaptor<LambdaQueryWrapper> wrapperCaptor =
                ArgumentCaptor.forClass(LambdaQueryWrapper.class);
        verify(projectResourceMapper).selectPage(any(Page.class), wrapperCaptor.capture());
        assertTrue(!wrapperCaptor.getValue().getSqlSegment().contains("creator_id"),
                "无登录态不应强制按 creator_id 过滤");
    }

    @Test
    @DisplayName("我的项目：无登录态且分页参数非法时仍执行分页兜底")
    void myPage_withoutLogin_applyPageFallback() {
        when(tokenUtil.getCurrentUserIfTokenPresent()).thenReturn(null);

        ProjectResourcePageReq req = new ProjectResourcePageReq();
        req.setPage(0);
        req.setPageSize(0);
        projectResourceService.myPage(req);

        ArgumentCaptor<Page> pageCaptor = ArgumentCaptor.forClass(Page.class);
        verify(projectResourceMapper).selectPage(pageCaptor.capture(), any(LambdaQueryWrapper.class));
        assertEquals(1L, pageCaptor.getValue().getCurrent());
        assertEquals(10L, pageCaptor.getValue().getSize());
        verify(tokenUtil, never()).getCurentUserId();
    }

    @AfterEach
    void clearRequestContext() {
        // 本地 Principal 用例会绑定请求上下文，每个用例结束后清理，避免同线程复用污染其他用例
        RequestContextHolder.resetRequestAttributes();
    }

    @Test
    @DisplayName("我的项目：本地令牌主体带 userId 时按该 ID 覆盖 creatorId（真实登录链路）")
    @SuppressWarnings("unchecked")
    void myPage_withLocalPrincipal_overrideCreatorId() {
        // 模拟 AuthInterceptor 校验本地 JWT 后写入请求属性的 Principal。
        // 生产 dev 配置下 safeCurrentUser() 优先使用本地主体，不会走到 TokenUtil / Feign。
        LocalTokenService.Principal principal = new LocalTokenService.Principal(
                "builder01", "课程建设者", "BUILDER",
                Collections.singletonList("BUILDER"), "CQIE01", 9003L);
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setAttribute(AuthInterceptor.PRINCIPAL_ATTR, principal);
        RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));

        ProjectResourcePageReq req = new ProjectResourcePageReq();
        req.setCreatorId(1L); // 前端伪造的他人 ID

        projectResourceService.myPage(req);

        assertEquals(9003L, req.getCreatorId(), "应以本地令牌中的用户ID覆盖前端入参");
        ArgumentCaptor<LambdaQueryWrapper> wrapperCaptor =
                ArgumentCaptor.forClass(LambdaQueryWrapper.class);
        verify(projectResourceMapper).selectPage(any(Page.class), wrapperCaptor.capture());
        assertTrue(wrapperCaptor.getValue().getSqlSegment().contains("creator_id"),
                "本地登录时应按 creator_id 过滤本人项目");
    }
}
