-- =====================================================================
-- 实验六补充：管理员用户 / 角色 / 学院（租户）表 + 评分指标阶段模板表
-- 目标库：train_group3
-- 配套服务：Train-Core
-- 说明：字段口径与 t_project_resource 保持一致（审计字段 + org_code/saas_id/platform_code）。
--       表未执行前，后端服务内置种子数据兜底，保证管理页面可演示；执行本脚本后读写落库。
-- =====================================================================

-- ---------------------------------------------------------------------
-- 1. 系统用户表 t_sys_user（工号开户台账；真实密码签发由认证中心统一处理）
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `t_sys_user`;
CREATE TABLE `t_sys_user` (
  `id`                varchar(32)   NOT NULL COMMENT '主键ID',
  `username`          varchar(50)   NOT NULL COMMENT '工号（登录名）',
  `name`              varchar(50)   DEFAULT NULL COMMENT '姓名',
  `org_code`          varchar(50)   DEFAULT NULL COMMENT '所属学院编码（租户隔离）',
  `org_name`          varchar(100)  DEFAULT NULL COMMENT '所属学院名称（冗余）',
  `role_code`         varchar(20)   DEFAULT NULL COMMENT '角色码：BUILDER/MANAGER/ADMIN',
  `role_name`         varchar(50)   DEFAULT NULL COMMENT '角色名称（冗余）',
  `status`            varchar(20)   NOT NULL DEFAULT 'ENABLED' COMMENT '状态：ENABLED 启用 / DISABLED 禁用',
  `saas_id`           bigint(20)    NOT NULL COMMENT '租户ID',
  `platform_code`     varchar(50)   NOT NULL COMMENT '逻辑平台编码',
  `del_flag`          char(1)       NOT NULL DEFAULT '0' COMMENT '逻辑删除标记（1已删除，0未删除）',
  `created_by`        varchar(50)   NOT NULL COMMENT '创建人用户账号',
  `created_date`      timestamp     NOT NULL DEFAULT current_timestamp() COMMENT '创建时间',
  `last_modified_by`  varchar(50)   NOT NULL COMMENT '修改人用户账号',
  `last_modified_date` timestamp     NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp() COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_username` (`username`),
  KEY `idx_org_code` (`org_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='系统用户表';

-- 内置用户种子（与后端 AdminServiceImpl#seedUsers 口径一致）
INSERT INTO `t_sys_user` (`id`, `username`, `name`, `org_code`, `org_name`, `role_code`, `role_name`, `status`, `saas_id`, `platform_code`, `created_by`, `last_modified_by`)
VALUES
('u1', '20210001', '张明岩', 'CQIE01', '软件工程学院', 'BUILDER', '课程建设者', 'ENABLED', 1, 'TRAIN', 'system', 'system'),
('u2', '20210002', '李老师', 'CQIE01', '软件工程学院', 'MANAGER', '院级管理者', 'ENABLED', 1, 'TRAIN', 'system', 'system'),
('u3', '20210003', '王老师', 'CQIE02', '大数据学院',   'BUILDER', '课程建设者', 'ENABLED', 1, 'TRAIN', 'system', 'system'),
('u4', '20210004', '赵老师', 'CQIE02', '大数据学院',   'ADMIN',   '系统管理员', 'DISABLED', 1, 'TRAIN', 'system', 'system');

-- ---------------------------------------------------------------------
-- 2. 角色表 t_sys_role（role_code 为主键；menus 为菜单路径逗号串）
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `t_sys_role`;
CREATE TABLE `t_sys_role` (
  `role_code`         varchar(20)   NOT NULL COMMENT '角色码（主键）',
  `role_name`         varchar(50)   NOT NULL COMMENT '角色名称',
  `description`       varchar(500)  DEFAULT NULL COMMENT '职责描述',
  `menus`             varchar(1000) DEFAULT NULL COMMENT '关联菜单路径（逗号分隔）',
  `builtin`           char(1)       NOT NULL DEFAULT '1' COMMENT '是否内置：1 是 / 0 否',
  `status`            varchar(20)   NOT NULL DEFAULT 'ENABLED' COMMENT '状态：ENABLED 启用 / DISABLED 禁用',
  `saas_id`           bigint(20)    NOT NULL COMMENT '租户ID',
  `platform_code`     varchar(50)   NOT NULL COMMENT '逻辑平台编码',
  `del_flag`          char(1)       NOT NULL DEFAULT '0' COMMENT '逻辑删除标记',
  `created_by`        varchar(50)   NOT NULL COMMENT '创建人用户账号',
  `created_date`      timestamp     NOT NULL DEFAULT current_timestamp() COMMENT '创建时间',
  `last_modified_by`  varchar(50)   NOT NULL COMMENT '修改人用户账号',
  `last_modified_date` timestamp     NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp() COMMENT '修改时间',
  PRIMARY KEY (`role_code`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='角色表';

-- 内置角色种子
INSERT INTO `t_sys_role` (`role_code`, `role_name`, `description`, `menus`, `builtin`, `status`, `saas_id`, `platform_code`, `created_by`, `last_modified_by`)
VALUES
('ADMIN',   '系统管理员', '系统基础数据与账号、角色、学院管理', '/dashboard,/admin/users,/admin/roles,/admin/orgs', '1', 'ENABLED', 1, 'TRAIN', 'system', 'system'),
('MANAGER', '院级管理者', '项目资源审核，审核通过的项目展示在项目广场', '/dashboard,/project/square,/project/audit', '1', 'ENABLED', 1, 'TRAIN', 'system', 'system'),
('BUILDER', '课程建设者', '项目资源建设与管理，借助 AI 助手辅助建设并提交审核', '/dashboard,/project/manage,/project/square,/project/mine,/project/create', '1', 'ENABLED', 1, 'TRAIN', 'system', 'system');

-- ---------------------------------------------------------------------
-- 3. 学院 / 租户表 t_sys_org（org_code 为主键）
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `t_sys_org`;
CREATE TABLE `t_sys_org` (
  `org_code`          varchar(50)   NOT NULL COMMENT '学院编码（主键）',
  `org_name`          varchar(100)  NOT NULL COMMENT '学院名称',
  `contact`           varchar(50)   DEFAULT NULL COMMENT '联系人',
  `member_count`      int(11)       DEFAULT 0 COMMENT '成员数（冗余统计）',
  `status`            varchar(20)   NOT NULL DEFAULT 'ENABLED' COMMENT '状态：ENABLED 启用 / DISABLED 禁用',
  `saas_id`           bigint(20)    NOT NULL COMMENT '租户ID',
  `platform_code`     varchar(50)   NOT NULL COMMENT '逻辑平台编码',
  `del_flag`          char(1)       NOT NULL DEFAULT '0' COMMENT '逻辑删除标记',
  `created_by`        varchar(50)   NOT NULL COMMENT '创建人用户账号',
  `created_date`      timestamp     NOT NULL DEFAULT current_timestamp() COMMENT '创建时间',
  `last_modified_by`  varchar(50)   NOT NULL COMMENT '修改人用户账号',
  `last_modified_date` timestamp     NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp() COMMENT '修改时间',
  PRIMARY KEY (`org_code`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='学院 / 租户表';

INSERT INTO `t_sys_org` (`org_code`, `org_name`, `contact`, `member_count`, `status`, `saas_id`, `platform_code`, `created_by`, `last_modified_by`)
VALUES
('CQIE01', '软件工程学院', '李老师', 128, 'ENABLED', 1, 'TRAIN', 'system', 'system'),
('CQIE02', '大数据学院',   '王老师', 96,  'ENABLED', 1, 'TRAIN', 'system', 'system'),
('CQIE03', '人工智能学院', '赵老师', 74,  'DISABLED', 1, 'TRAIN', 'system', 'system');

-- ---------------------------------------------------------------------
-- 4. 评分指标阶段模板表 t_conf_phase_template
--    手册口径：新增项目步骤③默认阶段来源于「配置管理-评分指标」，按项目类型（个人/团队）配置。
--    level=1 阶段行 + level=2 任务行，通过 group_key 关联；无配置时后端返回内置兜底三段式。
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `t_conf_phase_template`;
CREATE TABLE `t_conf_phase_template` (
  `id`                 varchar(32)   NOT NULL COMMENT '主键ID',
  `practice_mode`      varchar(20)   NOT NULL COMMENT '项目类型：PERSONAL 个人 / TEAM 团队',
  `level`              int(11)       NOT NULL DEFAULT 1 COMMENT '层级：1 阶段 / 2 任务',
  `group_key`          varchar(50)   DEFAULT NULL COMMENT '阶段分组键（阶段行与任务行关联）',
  `sort_order`         int(11)       DEFAULT 0 COMMENT '排序号',
  `phase_name`         varchar(100)  DEFAULT NULL COMMENT '阶段名称',
  `study_hours`        decimal(6,1)  DEFAULT NULL COMMENT '建议学时（阶段）',
  `phase_description`  varchar(1000) DEFAULT NULL COMMENT '阶段描述 / 阶段讲解（阶段）',
  `task_name`          varchar(100)  DEFAULT NULL COMMENT '任务名称（任务）',
  `task_type`          varchar(50)   DEFAULT NULL COMMENT '任务类型（任务）',
  `role`               varchar(100)  DEFAULT NULL COMMENT '角色（任务）',
  `skill_points`       varchar(500)  DEFAULT NULL COMMENT '能力技能点（任务，逗号分隔）',
  `task_description`   varchar(1000) DEFAULT NULL COMMENT '任务描述（任务）',
  `org_code`           varchar(50)   DEFAULT NULL COMMENT '数据权限编码（学院编码，预留）',
  `saas_id`            bigint(20)    NOT NULL COMMENT '租户ID',
  `platform_code`      varchar(50)   NOT NULL COMMENT '逻辑平台编码',
  `status`             char(1)       NOT NULL DEFAULT '1' COMMENT '状态（1启用/有效，0禁用/无效）',
  `del_flag`           char(1)       NOT NULL DEFAULT '0' COMMENT '逻辑删除标记',
  `created_by`         varchar(50)   NOT NULL COMMENT '创建人用户账号',
  `created_date`       timestamp     NOT NULL DEFAULT current_timestamp() COMMENT '创建时间',
  `last_modified_by`   varchar(50)   NOT NULL COMMENT '修改人用户账号',
  `last_modified_date` timestamp     NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp() COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_mode` (`practice_mode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='评分指标阶段模板表';

-- 内置阶段模板种子（与后端 ScoringController#fallbackTemplates 口径一致：个人 / 团队各三段式）
-- level=1 阶段行，level=2 任务行，通过 group_key 关联
INSERT INTO `t_conf_phase_template`
  (`id`, `practice_mode`, `level`, `group_key`, `sort_order`, `phase_name`, `study_hours`, `phase_description`, `task_name`, `task_type`, `role`, `skill_points`, `task_description`, `saas_id`, `platform_code`, `created_by`, `last_modified_by`)
VALUES
-- 个人项目 PERSONAL
('pt-p1-1', 'PERSONAL', 1, 'p1', 1, '选题与需求分析', 2.0, '确定项目选题，调研背景与目标，梳理需求要点。', NULL, NULL, NULL, NULL, NULL, 1, 'TRAIN', 'system', 'system'),
('pt-p1-2', 'PERSONAL', 2, 'p1', 1, NULL, NULL, NULL, '完成选题与需求调研', '调研', '个人', '需求分析,文档撰写', '提交选题说明与需求清单。', 1, 'TRAIN', 'system', 'system'),
('pt-p2-1', 'PERSONAL', 1, 'p2', 2, '设计与实现', 6.0, '完成方案设计并落地编码实现。', NULL, NULL, NULL, NULL, NULL, 1, 'TRAIN', 'system', 'system'),
('pt-p2-2', 'PERSONAL', 2, 'p2', 1, NULL, NULL, NULL, '完成方案设计与编码实现', '实操', '个人', '系统设计,编码实现', '按设计方案完成核心功能开发。', 1, 'TRAIN', 'system', 'system'),
('pt-p3-1', 'PERSONAL', 1, 'p3', 3, '测试与验收', 3.0, '验证功能可用性，整理成果与文档。', NULL, NULL, NULL, NULL, NULL, 1, 'TRAIN', 'system', 'system'),
('pt-p3-2', 'PERSONAL', 2, 'p3', 1, NULL, NULL, NULL, '完成测试验证与成果整理', '实操', '个人', '测试验收,文档撰写', '提交测试结果与项目成果材料。', 1, 'TRAIN', 'system', 'system'),
-- 团队项目 TEAM
('pt-t1-1', 'TEAM', 1, 't1', 1, '需求与任务分工', 2.0, '拆解项目需求，明确成员角色与分工。', NULL, NULL, NULL, NULL, NULL, 1, 'TRAIN', 'system', 'system'),
('pt-t1-2', 'TEAM', 2, 't1', 1, NULL, NULL, NULL, '拆解需求并明确成员分工', '文档', '组长', '需求分析,团队协作', '输出任务分工表与角色职责。', 1, 'TRAIN', 'system', 'system'),
('pt-t2-1', 'TEAM', 1, 't2', 2, '设计与协作开发', 6.0, '按分工完成方案设计与协作开发。', NULL, NULL, NULL, NULL, NULL, 1, 'TRAIN', 'system', 'system'),
('pt-t2-2', 'TEAM', 2, 't2', 1, NULL, NULL, NULL, '按分工完成设计与开发', '实操', '开发', '系统设计,编码实现', '协同完成模块设计与功能实现。', 1, 'TRAIN', 'system', 'system'),
('pt-t3-1', 'TEAM', 1, 't3', 3, '测试与项目交付', 3.0, '联调测试，汇总成果并完成交付。', NULL, NULL, NULL, NULL, NULL, 1, 'TRAIN', 'system', 'system'),
('pt-t3-2', 'TEAM', 2, 't3', 1, NULL, NULL, NULL, '联调测试并整理交付成果', '实操', '测试', '测试验收,文档撰写', '提交测试报告与交付成果包。', 1, 'TRAIN', 'system', 'system');
