-- =====================================================================
-- 增量变更：项目资料「文件说明」持久化 + 项目「引用次数」计数与排序
-- 日期：2026-12-25
-- 库：train_group3（运行库为 MariaDB 11.8，支持 ADD COLUMN IF NOT EXISTS）
-- 说明：
--   1) 建表脚本 train_group3_实验一补充 中本含 file_description，但共享开发库
--      实际为旧表结构（62 行资料无该列），此处幂等补列，与实体 @TableField 对齐。
--   2) cite_count 为引用统计冗余：真实引用动作发生在实训编排域（课程范围外），
--      资源建设域只存统计值并用于「引用最多」排序；演示库用确定性哈希补种子。
-- =====================================================================

-- 1. 项目资料文件说明
ALTER TABLE `t_project_file`
    ADD COLUMN IF NOT EXISTS `file_description` varchar(500) DEFAULT NULL
        COMMENT '文件说明（AI 解析或人工填写）';

-- 2. 项目引用次数
ALTER TABLE `t_project_resource`
    ADD COLUMN IF NOT EXISTS `cite_count` int(11) NOT NULL DEFAULT 0
        COMMENT '引用次数（被实训编排引用的统计冗余，实训域回写）';

-- 3. 演示种子：仅给引用数仍为 0 的已公开项目（APPROVED）按主键哈希补 5~50，
--    非公开状态保持 0；带 cite_count = 0 条件，避免覆盖实训域回写的真实计数。
UPDATE `t_project_resource`
SET `cite_count` = 5 + CAST(CONV(SUBSTRING(MD5(`id`), 1, 8), 16, 10) AS UNSIGNED) % 46
WHERE `project_status` = 'APPROVED'
  AND `cite_count` = 0;
