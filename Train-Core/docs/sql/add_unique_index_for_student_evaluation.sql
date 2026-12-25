-- 为学生评价表添加唯一索引，防止重复提交
-- 同一学生对同一项目子流程只能评价一次

ALTER TABLE proc_material_student_evaluation 
ADD UNIQUE INDEX uk_student_material_process (student_id, material_id, material_process_id);

-- 说明：
-- 1. student_id: 学生ID
-- 2. material_id: 所属实战项目ID
-- 3. material_process_id: 实战项目子流程ID
-- 
-- 这个唯一索引可以确保：
-- - 同一学生对同一项目的同一子流程只能有一条评价记录
-- - 即使代码层面的并发控制失效，数据库层面也能拦截重复提交
-- - 配合代码中的 "for update" 悲观锁查询，提供双重保障
