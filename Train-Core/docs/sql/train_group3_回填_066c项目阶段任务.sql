-- =====================================================================
-- 回填项目 066c3498dd914e84aa21a908b971b6df（家庭健康监测与就医提醒小程序）的阶段任务子级
--
-- 背景：该项目在两层持久化改造前提交，子任务随旧逻辑被丢弃；改造后新提交的项目会
-- 正常落库，本脚本仅把该存量项目的 4 条任务按请求记录补回 t_project_phase。
-- 幂等：先按 project_id 删除 level=2 任务行，再重新插入；阶段行不受影响。
-- =====================================================================

DELETE FROM `t_project_phase`
WHERE `project_id` = '066c3498dd914e84aa21a908b971b6df'
  AND `level` = 2;

INSERT INTO `t_project_phase`
  (`id`, `project_id`, `parent_id`, `level`, `sort_order`, `phase_name`,
   `study_hours`, `phase_description`, `task_description`, `task_type`, `role`,
   `skill_points`, `result_template_url`, `task_status`,
   `task_desc`, `deliverable`, `duration_hours`, `phase_status`,
   `status`, `del_flag`, `saas_id`, `platform_code`, `created_by`, `last_modified_by`)
VALUES
  ('task_1797415746034_lxjtf', '066c3498dd914e84aa21a908b971b6df', 'phase_1797415746034_on324', 2, 0, '完成选题与需求调研',
   NULL, NULL, '提交选题说明与需求清单。', '需求', '个人',
   '需求分析,文档撰写', NULL, 'TODO',
   NULL, NULL, NULL, 'TODO',
   '1', '0', 1, 'TRAIN', 'builder01', 'builder01'),
  ('task_1797415748245_gjf74', '066c3498dd914e84aa21a908b971b6df', 'phase_1797415746034_on324', 2, 1, '输出调研报告',
   NULL, NULL, '1111', '需求', '产品经理',
   '需求分析', NULL, 'TODO',
   NULL, NULL, NULL, 'TODO',
   '1', '0', 1, 'TRAIN', 'builder01', 'builder01'),
  ('task_1797415746034_kkdph', '066c3498dd914e84aa21a908b971b6df', 'phase_1797415746034_l47bh', 2, 0, '完成方案设计与编码实现',
   NULL, NULL, '按设计方案完成核心功能开发。', '开发', '个人',
   '系统设计,编码实现', NULL, 'TODO',
   NULL, NULL, NULL, 'TODO',
   '1', '0', 1, 'TRAIN', 'builder01', 'builder01'),
  ('task_1797415746034_ibjco', '066c3498dd914e84aa21a908b971b6df', 'phase_1797415746034_vsph3', 2, 0, '完成测试验证与成果整理',
   NULL, NULL, '提交测试结果与项目成果材料。', '开发', '个人',
   '测试验收,文档撰写', NULL, 'TODO',
   NULL, NULL, NULL, 'TODO',
   '1', '0', 1, 'TRAIN', 'builder01', 'builder01');
