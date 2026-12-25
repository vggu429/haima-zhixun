-- =====================================================================
-- 阶段任务表 t_project_phase：补齐「阶段 → 任务」两层自关联字段
--
-- 背景：早期库表为扁平阶段表（仅 task_desc / deliverable / duration_hours /
-- phase_status 等阶段级列），子任务（children）未持久化，审核详情无法展开。
-- 本脚本在不删旧列的前提下，补两层自关联与任务级字段，并把存量阶段数据
-- 回填到新列；旧列保留兼容历史读写。
--
-- 层级：level=1 阶段 / level=2 任务；任务行 parent_id 指向所属阶段 id。
-- =====================================================================

ALTER TABLE `t_project_phase`
    ADD COLUMN `parent_id`           varchar(32)   DEFAULT NULL COMMENT '父节点ID（任务指向所属阶段）' AFTER `project_id`,
    ADD COLUMN `level`                int(11)      NOT NULL DEFAULT 1 COMMENT '层级：1 阶段 / 2 任务' AFTER `parent_id`,
    ADD COLUMN `study_hours`          decimal(6,1) DEFAULT NULL COMMENT '建议学时（阶段）' AFTER `phase_name`,
    ADD COLUMN `phase_description`    varchar(1000) DEFAULT NULL COMMENT '阶段描述 / 阶段讲解（阶段）' AFTER `study_hours`,
    ADD COLUMN `task_description`      varchar(1000) DEFAULT NULL COMMENT '任务描述（任务）' AFTER `phase_description`,
    ADD COLUMN `task_type`             varchar(50)   DEFAULT NULL COMMENT '任务类型（任务）' AFTER `task_description`,
    ADD COLUMN `role`                  varchar(100) DEFAULT NULL COMMENT '角色（任务）' AFTER `task_type`,
    ADD COLUMN `skill_points`          varchar(500) DEFAULT NULL COMMENT '能力技能点（任务，逗号分隔）' AFTER `role`,
    ADD COLUMN `result_template_url`   varchar(500) DEFAULT NULL COMMENT '成果物模板地址（任务）' AFTER `skill_points`,
    ADD COLUMN `task_status`           varchar(20)  DEFAULT 'TODO' COMMENT '完成状态：DONE/DOING/TODO/REJECT（阶段/任务）' AFTER `result_template_url`,
    ADD KEY `idx_parent_id` (`parent_id`);

-- 存量阶段行回填：旧列 task_desc / duration_hours / phase_status → 新列
UPDATE `t_project_phase`
SET `level` = 1,
    `phase_description` = `task_desc`,
    `study_hours`       = `duration_hours`,
    `task_status`       = `phase_status`
WHERE `level` = 1;
