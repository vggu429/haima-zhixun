-- =====================================================================
-- 海马智训 train_group3 增量脚本：本地演示账号固定用户ID + “我的项目”归属
-- 日期: 2026-12-25
--
-- 背景:
--   本地登录(AuthAccount/LocalTokenService)为三个内置账号固定分配数字ID:
--     admin=9001, edu=9002, builder01=9003。
--   历史种子中 builder01 创建的项目 creator_name='课程建设者'，但 creator_id
--   全为 NULL，导致“我的项目”按登录人过滤时无法命中。本脚本将这 49 条
--   项目幂等回填到 9003，使其覆盖 DRAFT/REVIEW/REJECT/APPROVED 各页签。
--
-- 范围:
--   仅回填 creator_name 精确等于“课程建设者”的记录；creator_name 为空的
--   G3联调/Practice/边界测试等联调垃圾数据不在本次归属范围内。
--
-- 回滚:
--   9003 为新启用的演示ID，回填前不存在 creator_id=9003 的业务数据，可按:
--   UPDATE t_project_resource SET creator_id = NULL
--   WHERE creator_id = 9003 AND creator_name = '课程建设者';
-- =====================================================================

UPDATE t_project_resource
SET creator_id = 9003
WHERE creator_name = '课程建设者'
  AND (creator_id IS NULL OR creator_id <> 9003);

-- 校验：应返回 9003 / 课程建设者，且状态覆盖建设中、待审核、审核不通过、审核通过
SELECT creator_id,
       creator_name,
       project_status,
       COUNT(*) AS cnt
FROM t_project_resource
WHERE creator_id = 9003
GROUP BY creator_id, creator_name, project_status
ORDER BY project_status;
