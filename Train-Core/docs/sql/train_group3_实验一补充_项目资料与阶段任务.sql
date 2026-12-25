-- =====================================================================
-- 实验一补充：项目资料附件表 + 阶段任务表
-- 目标库：train_group3
-- 配套服务：Train-Core
-- 说明：主表 t_project_resource 之外，新增两张子表承载"上传资料"与"任务阶段"两步产物。
--       命名与字段口径与 t_project_resource 保持一致：6 个审计字段 + org_code/org_name +
--       saas_id/platform_code；阶段任务表自关联 parent_id，level=1 阶段 / level=2 任务。
-- =====================================================================

-- ---------------------------------------------------------------------
-- 1. 项目资料附件表 t_project_file
--    封面图、说明视频仍由主表 cover_image / intro_video 冗余；本表登记独立上传的资料项。
--    file_type：IMAGE 图片 / VIDEO 视频 / FILE 附件
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `t_project_file`;
CREATE TABLE `t_project_file` (
  `id`                varchar(32)   NOT NULL COMMENT '主键ID',
  `project_id`        varchar(32)   NOT NULL COMMENT '关联项目ID（t_project_resource.id）',
  `file_name`         varchar(200)  NOT NULL COMMENT '资料名称',
  `file_description`  varchar(500)  DEFAULT NULL COMMENT '文件说明',
  `file_size`         bigint(20)    DEFAULT NULL COMMENT '文件大小（字节）',
  `file_type`         varchar(20)   DEFAULT 'FILE' COMMENT '资料类型：IMAGE/VIDEO/FILE',
  `file_extension`    varchar(20)   DEFAULT NULL COMMENT '文件后缀（不含点号）',
  `file_url`          varchar(500)  NOT NULL COMMENT '文件访问URL',
  `sort_order`        int(11)       DEFAULT 0 COMMENT '排序号',
  `org_code`          varchar(50)   DEFAULT NULL COMMENT '数据权限编码（学院编码，预留）',
  `saas_id`           bigint(20)    NOT NULL COMMENT '租户ID',
  `platform_code`     varchar(50)   NOT NULL COMMENT '逻辑平台编码',
  `status`            char(1)       NOT NULL DEFAULT '1' COMMENT '状态（1启用/有效，0禁用/无效）',
  `del_flag`          char(1)       NOT NULL DEFAULT '0' COMMENT '逻辑删除标记（1已删除，0未删除）',
  `created_by`        varchar(50)   NOT NULL COMMENT '创建人用户账号',
  `created_date`      timestamp     NOT NULL DEFAULT current_timestamp() COMMENT '创建时间',
  `last_modified_by`  varchar(50)   NOT NULL COMMENT '修改人用户账号',
  `last_modified_date` timestamp    NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp() COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_project_id` (`project_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='项目资料附件表';

-- ---------------------------------------------------------------------
-- 2. 阶段任务表 t_project_phase（自关联两层：阶段 → 任务）
--    level=1 阶段：phase_name、study_hours、phase_description
--    level=2 任务：parent_id 指向阶段；task_description、task_type、role、skill_points、result_template_url
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS `t_project_phase`;
CREATE TABLE `t_project_phase` (
  `id`                  varchar(32)   NOT NULL COMMENT '主键ID',
  `project_id`          varchar(32)   NOT NULL COMMENT '关联项目ID（t_project_resource.id）',
  `parent_id`           varchar(32)   DEFAULT NULL COMMENT '父节点ID（任务指向所属阶段）',
  `level`               int(11)       NOT NULL DEFAULT 1 COMMENT '层级：1 阶段 / 2 任务',
  `sort_order`          int(11)       DEFAULT 0 COMMENT '排序号',
  `phase_name`          varchar(100)  NOT NULL COMMENT '阶段/任务名称',
  `study_hours`        decimal(6,1)  DEFAULT NULL COMMENT '建议学时（阶段）',
  `phase_description`  varchar(1000) DEFAULT NULL COMMENT '阶段描述 / 阶段讲解（阶段）',
  `task_description`   varchar(1000) DEFAULT NULL COMMENT '任务描述（任务）',
  `task_type`           varchar(50)   DEFAULT NULL COMMENT '任务类型（任务）',
  `role`                varchar(100)  DEFAULT NULL COMMENT '角色（任务）',
  `skill_points`        varchar(500)  DEFAULT NULL COMMENT '能力技能点（任务，逗号分隔）',
  `result_template_url` varchar(500)  DEFAULT NULL COMMENT '成果物模板地址（任务）',
  `task_status`         varchar(20)   DEFAULT 'TODO' COMMENT '完成状态：DONE/DOING/TODO/REJECT',
  `org_code`            varchar(50)   DEFAULT NULL COMMENT '数据权限编码（学院编码，预留）',
  `saas_id`             bigint(20)    NOT NULL COMMENT '租户ID',
  `platform_code`      varchar(50)   NOT NULL COMMENT '逻辑平台编码',
  `status`             char(1)       NOT NULL DEFAULT '1' COMMENT '状态（1启用/有效，0禁用/无效）',
  `del_flag`            char(1)       NOT NULL DEFAULT '0' COMMENT '逻辑删除标记（1已删除，0未删除）',
  `created_by`          varchar(50)   NOT NULL COMMENT '创建人用户账号',
  `created_date`        timestamp     NOT NULL DEFAULT current_timestamp() COMMENT '创建时间',
  `last_modified_by`    varchar(50)   NOT NULL COMMENT '修改人用户账号',
  `last_modified_date`  timestamp     NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp() COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `idx_project_id` (`project_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='阶段任务表（阶段 → 任务两层）';
