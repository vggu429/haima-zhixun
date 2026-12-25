-- =====================================================================
-- 实验一：资源建设（项目广场 / 个人项目）数据库脚本
-- 目标库：train_group3
-- 适用服务：Train-Core（其他服务 Basic / Gateway / Uaa 等仅需启动作为依赖链路）
-- 状态约定：project_status  DRAFT 建设中 / REVIEW 待审核 / REJECT 审核不通过 / APPROVED 审核通过(公开)
-- 字段规范：6 个审计字段 + org_code/org_name（数据权限，本期接口暂不按学院过滤，字段预留）
--          + saas_id/platform_code（多租户 / 平台隔离）
-- 命名说明：本组表名、字段名与原有工程表做差异化，不照搬现有 res_project_* 命名
-- =====================================================================

-- ---------------------------------------------------------------------
-- 1. 项目资源主表 t_project_resource
--    存储课程建设者新建的项目基本信息与审核流转状态
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `t_project_resource`;
CREATE TABLE `t_project_resource` (
  `id`                  varchar(32)   NOT NULL COMMENT '主键ID',
  `project_title`       varchar(64)   NOT NULL COMMENT '项目名称',
  `field_category`      varchar(50)   DEFAULT NULL COMMENT '应用领域（字典预留）',
  `practice_mode`       varchar(20)   DEFAULT NULL COMMENT '实训方式：PERSONAL 个人 / TEAM 团队',
  `practice_hours`      int(11)       DEFAULT NULL COMMENT '实训时长（学时）',
  `course_summary`      varchar(500)  DEFAULT NULL COMMENT '涉及课程名称（逗号分隔，冗余）',
  `course_summary_ids`  varchar(500)  DEFAULT NULL COMMENT '涉及课程ID（逗号分隔）',
  `tech_tags`           varchar(500)  DEFAULT NULL COMMENT '应用技术 / 技能标签（逗号分隔，预留）',
  `cover_image`         varchar(500)  DEFAULT NULL COMMENT '项目封面图片URL',
  `project_intro`       varchar(500)  DEFAULT NULL COMMENT '项目简介（0/500）',
  `intro_video`         varchar(500)  DEFAULT NULL COMMENT '说明视频URL（预留）',
  `team_name`           varchar(200)  DEFAULT NULL COMMENT '教学团队（名称冗余，预留）',
  `practice_env`        varchar(20)   DEFAULT NULL COMMENT '实训环境：NONE 无环境 / CODE_EDITOR 代码编辑器 / DEVOPS 全流程',
  `project_status`      varchar(20)   NOT NULL DEFAULT 'DRAFT' COMMENT '项目状态：DRAFT 建设中 / REVIEW 待审核 / REJECT 不通过 / APPROVED 通过',
  `submit_times`        int(11)       NOT NULL DEFAULT 0 COMMENT '提交审核次数',
  `audit_user_id`       varchar(32)   DEFAULT NULL COMMENT '审核人ID',
  `audit_user_name`     varchar(50)   DEFAULT NULL COMMENT '审核人姓名',
  `audit_time`          timestamp     NULL DEFAULT NULL COMMENT '审核时间',
  `audit_remark`        varchar(500)  DEFAULT NULL COMMENT '审核意见 / 不通过原因',
  `org_name`            varchar(50)   DEFAULT NULL COMMENT '数据权限机构名称（学院名称，预留）',
  `org_code`            varchar(50)   DEFAULT NULL COMMENT '数据权限编码（学院编码，预留）',
  `saas_id`             bigint(20)    NOT NULL COMMENT '租户ID',
  `platform_code`       varchar(50)   NOT NULL COMMENT '逻辑平台编码（如 TRAIN）',
  `creator_id`          bigint(20)    DEFAULT NULL COMMENT '创建人业务用户ID',
  `creator_name`       varchar(50)   DEFAULT NULL COMMENT '创建人姓名（冗余展示）',
  -- 以下为 BaseEntity 审计字段（原则上所有表必备）
  `status`              char(1)      NOT NULL DEFAULT '1' COMMENT '状态（1启用/有效，0禁用/无效）',
  `del_flag`            char(1)      NOT NULL DEFAULT '0' COMMENT '逻辑删除标记（1已删除，0未删除）',
  `created_by`          varchar(50)  NOT NULL COMMENT '创建人用户账号',
  `created_date`        timestamp     NOT NULL DEFAULT current_timestamp() COMMENT '创建时间',
  `last_modified_by`    varchar(50)  NOT NULL COMMENT '修改人用户账号',
  `last_modified_date`  timestamp     NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp() COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_project_status` (`project_status`),
  KEY `idx_org_code` (`org_code`),
  KEY `idx_creator_id` (`creator_id`),
  KEY `idx_saas_id` (`saas_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='项目资源主表（个人项目 / 项目广场）';

-- ---------------------------------------------------------------------
-- 2. 项目课程关联表 t_project_course_rel
--    一个项目可关联多门课程；课程基础信息存于本组课程表 t_course_info，
--    本表冗余 course_name，避免跨表回查。
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `t_project_course_rel`;
CREATE TABLE `t_project_course_rel` (
  `id`            varchar(32)   NOT NULL COMMENT '主键ID',
  `project_id`    varchar(32)   NOT NULL COMMENT '关联项目ID（t_project_resource.id）',
  `course_id`     varchar(32)   DEFAULT NULL COMMENT '课程ID（t_course_info.id）',
  `course_name`   varchar(100)  NOT NULL COMMENT '课程名称（冗余快照）',
  `org_code`      varchar(50)   DEFAULT NULL COMMENT '数据权限编码（预留）',
  `saas_id`       bigint(20)    NOT NULL COMMENT '租户ID',
  `platform_code` varchar(50)   NOT NULL COMMENT '逻辑平台编码',
  `status`        char(1)       NOT NULL DEFAULT '1' COMMENT '状态（1启用/有效，0禁用/无效）',
  `del_flag`      char(1)       NOT NULL DEFAULT '0' COMMENT '逻辑删除标记（1已删除，0未删除）',
  `created_by`    varchar(50)   NOT NULL COMMENT '创建人用户账号',
  `created_date`  timestamp     NOT NULL DEFAULT current_timestamp() COMMENT '创建时间',
  `last_modified_by` varchar(50) NOT NULL COMMENT '修改人用户账号',
  `last_modified_date` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp() COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_project_id` (`project_id`),
  KEY `idx_course_id` (`course_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='项目课程关联表';

-- ---------------------------------------------------------------------
-- 3. 项目审核记录表 t_project_audit_log
--    记录提交审核、审核通过、审核不通过等每一次操作：谁、何时、什么动作、意见。
--    audit_action：SUBMIT 提交审核 / APPROVE 审核通过 / REJECT 审核驳回
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `t_project_audit_log`;
CREATE TABLE `t_project_audit_log` (
  `id`               varchar(32)   NOT NULL COMMENT '主键ID',
  `project_id`       varchar(32)   NOT NULL COMMENT '关联项目ID（t_project_resource.id）',
  `audit_action`     varchar(20)   NOT NULL COMMENT '操作标识：SUBMIT 提交审核 / APPROVE 通过 / REJECT 驳回',
  `audit_result`     varchar(20)   DEFAULT NULL COMMENT '审核结果：APPROVED 通过 / REJECTED 不通过（提交时为空）',
  `audit_comment`   varchar(500)  DEFAULT NULL COMMENT '审核意见 / 驳回原因',
  `operator_id`      varchar(32)   DEFAULT NULL COMMENT '操作人ID',
  `operator_name`     varchar(50)   DEFAULT NULL COMMENT '操作人姓名',
  `operator_org_code` varchar(50) DEFAULT NULL COMMENT '操作人所属学院编码（预留）',
  `org_code`         varchar(50)   DEFAULT NULL COMMENT '数据权限编码（预留）',
  `saas_id`          bigint(20)    NOT NULL COMMENT '租户ID',
  `platform_code`    varchar(50)   NOT NULL COMMENT '逻辑平台编码',
  `status`           char(1)       NOT NULL DEFAULT '1' COMMENT '状态（1启用/有效，0禁用/无效）',
  `del_flag`         char(1)       NOT NULL DEFAULT '0' COMMENT '逻辑删除标记（1已删除，0未删除）',
  `created_by`       varchar(50)   NOT NULL COMMENT '操作人用户账号',
  `created_date`     timestamp     NOT NULL DEFAULT current_timestamp() COMMENT '操作时间',
  `last_modified_by` varchar(50)   NOT NULL COMMENT '修改人用户账号',
  `last_modified_date` timestamp    NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp() COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_project_id` (`project_id`),
  KEY `idx_audit_action` (`audit_action`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='项目审核记录表';

-- ---------------------------------------------------------------------
-- 4. 课程信息表 t_course_info（精简：仅主键ID、课程编码、课程名称）
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `t_course_info`;
CREATE TABLE `t_course_info` (
  `id`            varchar(32)   NOT NULL COMMENT '主键ID',
  `course_code`   varchar(50)   NOT NULL COMMENT '课程编码',
  `course_name`   varchar(100)  NOT NULL COMMENT '课程名称',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_course_code` (`course_code`),
  KEY `idx_course_name` (`course_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='课程信息表（精简）';

-- ---------------------------------------------------------------------
-- 课程示例数据（供下拉检索演示）
-- ---------------------------------------------------------------------
INSERT INTO `t_course_info`
  (`id`, `course_code`, `course_name`)
VALUES
  ('course_001', 'SE1001', '软件工程'),
  ('course_002', 'DB2001', '数据库原理与应用'),
  ('course_003', 'JA3001', 'Java 程序设计'),
  ('course_004', 'FE4001', 'Web 前端开发'),
  ('course_005', 'MS5001', '微服务架构实战'),
  ('course_006', 'QA6001', '软件测试与质量保证');

-- ---------------------------------------------------------------------
-- 项目演示数据（可选，仅用于联调对照；正式环境由接口新增）
-- 三条分别对应：DRAFT 建设中 / REVIEW 待审核 / APPROVED 已通过
-- INSERT INTO `t_project_resource`
--   (`id`, `project_title`, `field_category`, `practice_mode`, `practice_hours`,
--    `course_summary`, `course_summary_ids`, `project_intro`, `practice_env`,
--    `project_status`, `org_code`, `org_name`, `saas_id`, `platform_code`,
--    `creator_id`, `creator_name`, `created_by`, `last_modified_by`)
-- VALUES
--   ('proj_001', '校园二手交易平台', '电子与信息', 'TEAM', 32,
--    'Java 程序设计,Web 前端开发', 'course_003,course_004', '基于 Spring Boot + Vue 的闲置物品交易实训项目',
--    'CODE_EDITOR', 'DRAFT', 'college_cs', '计算机学院', 100001, 'TRAIN', 1001, 'luoxiao', 'admin', 'admin'),
--   ('proj_002', '实训任务管理系统', '电子与信息', 'PERSONAL', 24,
--    '数据库原理与应用', 'course_002', '面向实训场景的任务发布与提交管理系统',
--    'NONE', 'REVIEW', 'college_cs', '计算机学院', 100001, 'TRAIN', 1001, 'luoxiao', 'admin', 'admin'),
--   ('proj_003', '班级宠物园小程序', '电子与信息', 'TEAM', 40,
--    '微服务架构实战', 'course_005', '班级养成类微信小程序，含用户、任务与互动模块',
--    'DEVOPS', 'APPROVED', 'college_cs', '计算机学院', 100001, 'TRAIN', 1002, 'zhangsan', 'admin', 'admin');

-- =====================================================================
-- 状态流转说明
--   新建/编辑保存：project_status = DRAFT（建设中）
--   提交审核：    DRAFT / REJECT -> REVIEW（待审核），写一条 audit_log(audit_action=SUBMIT)
--   审核通过：    REVIEW -> APPROVED（公开，项目广场可见），写 audit_log(APPROVE)
--   审核不通过：  REVIEW -> REJECT（不通过，回到建设中可重新编辑），写 audit_log(REJECT)
-- =====================================================================
