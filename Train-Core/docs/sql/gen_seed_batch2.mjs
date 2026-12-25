// 第二批演示项目种子数据生成器：跨库补到 ≤80，趋势按峰谷分配日期
// 运行: node gen_seed_batch2.mjs  ->  train_group3_种子_第二批_扩充与趋势.sql
import { writeFileSync } from 'node:fs'
import { dirname, join } from 'node:path'
import { fileURLToPath } from 'node:url'

const OUT = join(dirname(fileURLToPath(import.meta.url)), 'train_group3_种子_第二批_扩充与趋势.sql')

const ORG = {
  CQIE01: '软件工程学院',
  CQIE02: '大数据学院',
  CQIE03: '人工智能学院',
}

// 字段: 标题, 领域, 方式, 学时, 课程id, 课程名, 标签, 团队名(个人为null), 环境, 状态, 学院, 日期, 时刻
const ROWS = [
  ['山地民宿聚落建筑形态设计研究', '建筑设计', 'TEAM', 24, 'course_001', '软件工程', '建筑形态,聚落规划,原型建模', '山地营造组', 'NONE', 'REVIEW', 'CQIE01', '2026-12-12', '09:10'],
  ['校园公共空间适老化改造设计', '建筑设计', 'PERSONAL', 16, 'course_004', 'Web 前端开发', '适老化设计,无障碍改造,方案推演', null, 'NONE', 'DRAFT', 'CQIE03', '2026-12-14', '09:30'],
  ['高校科研经费报销与预算执行分析系统', '财务', 'PERSONAL', 18, 'course_002', '数据库原理与应用', '经费核算,预算执行,数据分析', null, 'CODE_EDITOR', 'APPROVED', 'CQIE02', '2026-12-14', '10:20'],
  ['连锁门店库存与盈利核算辅助分析平台', '财务', 'TEAM', 22, 'course_003', 'Java 程序设计', '库存核算,盈利分析,MySQL', '门店核算组', 'CODE_EDITOR', 'REVIEW', 'CQIE01', '2026-12-16', '10:30'],
  ['互联网医院在线问诊与处方流转记录平台', '医疗', 'TEAM', 26, 'course_003', 'Java 程序设计', '医疗信息化,问诊记录,Spring Boot', '云诊服务组', 'CODE_EDITOR', 'REVIEW', 'CQIE01', '2026-12-12', '10:40'],
  ['家庭用药提醒与相互作用查询助手', '医疗', 'PERSONAL', 12, 'course_004', 'Web 前端开发', '用药提醒,药物查询,小程序', null, 'NONE', 'DRAFT', 'CQIE03', '2026-12-14', '16:10'],
  ['地方戏曲脸谱元素视觉插画设计集', '艺术学', 'PERSONAL', 14, 'course_004', 'Web 前端开发', '视觉插画,脸谱元素,数字创意', null, 'NONE', 'APPROVED', 'CQIE03', '2026-11-24', '14:20'],
  ['沉浸式数字艺术展览交互体验设计', '艺术学', 'TEAM', 20, 'course_005', '微服务架构实战', '数字艺术,交互体验,展陈设计', '幻境策展组', 'DEVOPS', 'APPROVED', 'CQIE02', '2026-12-12', '13:15'],
  ['基于单片机的温湿度采集与无线传输节点', '电子与信息', 'PERSONAL', 16, 'course_003', 'Java 程序设计', '单片机,传感器,无线传输', null, 'CODE_EDITOR', 'REVIEW', 'CQIE03', '2026-12-14', '10:15'],
  ['智能家居设备联动控制原型系统', '电子与信息', 'TEAM', 24, 'course_005', '微服务架构实战', '智能家居,设备联动,场景编排', '智居联动组', 'CODE_EDITOR', 'APPROVED', 'CQIE01', '2026-12-12', '15:30'],
  ['校园无线网络设备状态巡检台账系统', '电子与信息', 'PERSONAL', 10, 'course_002', '数据库原理与应用', '网络巡检,设备台账,状态登记', null, 'NONE', 'REJECT', 'CQIE02', '2026-12-15', '09:25'],
  ['高校体测成绩管理与运动处方推荐平台', '教育与体育', 'TEAM', 22, 'course_002', '数据库原理与应用', '体测管理,运动推荐,数据分析', '体测健康组', 'CODE_EDITOR', 'REVIEW', 'CQIE02', '2026-12-14', '13:40'],
  ['中小学课外阅读打卡与共读交流小程序', '教育与体育', 'PERSONAL', 14, 'course_004', 'Web 前端开发', '阅读打卡,共读交流,小程序', null, 'NONE', 'DRAFT', 'CQIE01', '2026-11-28', '09:40'],
  ['传染病上报与密接追踪管理信息系统', '医药卫生', 'TEAM', 26, 'course_003', 'Java 程序设计', '疫情上报,密接追踪,信息管理', '公卫随访组', 'CODE_EDITOR', 'REVIEW', 'CQIE01', '2026-12-14', '15:25'],
  ['住院患者护理排班与交接班记录系统', '医药卫生', 'PERSONAL', 16, 'course_002', '数据库原理与应用', '护理排班,交接班记录,MySQL', null, 'CODE_EDITOR', 'APPROVED', 'CQIE02', '2026-12-10', '10:20'],
  ['校园教学楼结构安全检测与隐患台账系统', '土木建筑', 'TEAM', 24, 'course_005', '微服务架构实战', '结构检测,隐患台账,安全评估', '建工检测组', 'CODE_EDITOR', 'APPROVED', 'CQIE02', '2026-12-12', '09:50'],
  ['市政道路施工工序进度与质量验收记录', '土木建筑', 'PERSONAL', 18, 'course_002', '数据库原理与应用', '施工进度,质量验收,工序记录', null, 'NONE', 'REVIEW', 'CQIE02', '2026-12-16', '15:10'],
  ['短视频内容脚本策划与发布数据复盘看板', '新闻传播', 'TEAM', 16, 'course_004', 'Web 前端开发', '脚本策划,数据复盘,传播分析', '视听策划组', 'NONE', 'REVIEW', 'CQIE03', '2026-12-14', '11:05'],
  ['校园热点事件专题聚合与传播脉络梳理', '新闻传播', 'PERSONAL', 12, 'course_001', '软件工程', '专题聚合,脉络梳理,舆情分析', null, 'NONE', 'APPROVED', 'CQIE01', '2026-11-24', '16:05'],
  ['实验室危化品全流程溯源与领用登记平台', '资源环境与安全', 'TEAM', 24, 'course_003', 'Java 程序设计', '危化品溯源,领用登记,安全管控', '危化管控组', 'CODE_EDITOR', 'APPROVED', 'CQIE01', '2026-12-12', '14:20'],
  ['城市内涝隐患点排查与预警信息管理系统', '资源环境与安全', 'PERSONAL', 18, 'course_002', '数据库原理与应用', '隐患排查,预警管理, GIS 标注', null, 'CODE_EDITOR', 'APPROVED', 'CQIE02', '2026-12-14', '17:00'],
  ['化工反应过程参数监测与安全联锁记录系统', '生物与化工', 'TEAM', 22, 'course_005', '微服务架构实战', '参数监测,安全联锁,过程记录', '化工监控组', 'CODE_EDITOR', 'REJECT', 'CQIE02', '2026-12-15', '10:50'],
  ['微生物培养实验记录与菌株信息管理助手', '生物与化工', 'PERSONAL', 14, 'course_003', 'Java 程序设计', '实验记录,菌株管理,信息追溯', null, 'NONE', 'DRAFT', 'CQIE01', '2026-12-03', '10:15'],
  ['储能电池充放电曲线监测与健康评估看板', '能源动力与材料', 'PERSONAL', 18, 'course_002', '数据库原理与应用', '储能监测,曲线分析,健康评估', null, 'CODE_EDITOR', 'APPROVED', 'CQIE02', '2026-12-12', '11:40'],
  ['建筑节能材料导热性能测试数据整理平台', '能源动力与材料', 'TEAM', 16, 'course_004', 'Web 前端开发', '节能材料,性能测试,数据整理', '建材测试组', 'NONE', 'APPROVED', 'CQIE03', '2026-12-14', '14:55'],
  ['社区居民诉求登记与办结回访管理平台', '公共管理与服务', 'TEAM', 22, 'course_001', '软件工程', '诉求登记,办结回访,工单管理', '社区服务组', 'DEVOPS', 'REVIEW', 'CQIE01', '2026-12-06', '11:20'],
  ['校园社团活动申报审批与场地借用管理系统', '公共管理与服务', 'TEAM', 20, 'course_003', 'Java 程序设计', '活动申报,审批流转,场地借用', '社团管理组', 'CODE_EDITOR', 'DRAFT', 'CQIE01', '2026-12-06', '13:30'],
  // 以下 5 条落在 30 天窗口前段(11-17~11-23)，避免 30 天趋势前段空平
  ['校园慢行系统景观节点设计', '建筑设计', 'PERSONAL', 14, 'course_004', 'Web 前端开发', '慢行系统,景观节点,方案推演', null, 'NONE', 'APPROVED', 'CQIE03', '2026-11-17', '10:15'],
  ['小企业月度利润表自动汇总助手', '财务', 'TEAM', 16, 'course_002', '数据库原理与应用', '利润汇总,报表生成,数据分析', '账务汇总组', 'CODE_EDITOR', 'REVIEW', 'CQIE02', '2026-11-19', '14:30'],
  ['校园记者站选题报送与稿件归档平台', '新闻传播', 'TEAM', 14, 'course_001', '软件工程', '选题报送,稿件归档,流程管理', '记者站组', 'NONE', 'DRAFT', 'CQIE01', '2026-11-19', '09:50'],
  ['植物提取实验工艺参数记录台账', '生物与化工', 'PERSONAL', 12, 'course_003', 'Java 程序设计', '工艺记录,参数台账,信息追溯', null, 'NONE', 'APPROVED', 'CQIE01', '2026-11-21', '15:40'],
  ['校园失物招领登记与匹配公示平台', '公共管理与服务', 'TEAM', 16, 'course_004', 'Web 前端开发', '失物登记,匹配公示,小程序', '拾遗公示组', 'NONE', 'REVIEW', 'CQIE03', '2026-11-23', '11:25'],
]

const esc = (v) => (v == null ? 'NULL' : `'${String(v).replace(/'/g, "''")}'`)
const APPROVED = '项目资料齐全，方案与功能可行，审核通过。'
const REJECTED = '需求说明不够完整，缺少核心功能演示材料，请补充完善后重新提交。'

const mainRows = []
const relRows = []

ROWS.forEach((r, i) => {
  const [title, field, mode, hours, courseId, courseName, tags, team, env, status, orgCode, date, time] = r
  const id = `seed20261216b_${String(i + 1).padStart(2, '0')}`
  const scope = status === 'APPROVED' ? 'ALL' : 'SCHOOL'
  const submitTimes = status === 'DRAFT' ? 0 : 1
  const auditUser = status === 'DRAFT' || status === 'REVIEW' ? null : 'u2'
  const auditName = auditUser ? '李老师' : null
  const auditTime = auditUser ? `${date} ${status === 'REJECT' ? '17:00:00' : '16:00:00'}` : null
  const auditRemark = status === 'APPROVED' ? APPROVED : status === 'REJECT' ? REJECTED : null
  const datetime = `${date} ${time}:00`
  const intro = `围绕「${title}」开展实训，梳理业务流程与核心需求，完成方案设计、功能实现与成果整理，形成可演示的项目成果。`

  mainRows.push(`('${id}', ${esc(title)}, ${esc(field)}, ${esc(mode)}, ${hours},
 ${esc(courseName)}, ${esc(courseId)}, ${esc(tags)}, NULL, ${esc(intro)},
 NULL, ${esc(team)}, ${esc(env)}, ${esc(status)}, ${submitTimes},
 ${esc(auditUser)}, ${esc(auditName)}, ${auditTime ? esc(auditTime) : 'NULL'}, ${esc(auditRemark)},
 ${esc(ORG[orgCode])}, ${esc(orgCode)}, 1, 'TRAIN', NULL, '课程建设者',
 '1', '0', 'builder01', '${datetime}', 'builder01', '${datetime}',
 ${esc(scope)})`)

  relRows.push(`('seed_relb_${String(i + 1).padStart(2, '0')}', '${id}', ${esc(courseId)}, ${esc(courseName)}, ${esc(orgCode)}, 1, 'TRAIN',
 '1', '0', 'builder01', '${datetime}', 'builder01', '${datetime}')`)
})

const sql = `-- =============================================================================
-- 第二批演示项目种子（扩充数量 + 趋势起伏）
-- 库: train_group3 ｜ 本批 ${ROWS.length} 条，跨库总数控制在 80 以内
-- 可重复执行: 先按 seed20261216b_ 前缀清理
-- =============================================================================

SET NAMES utf8mb4;

DELETE r FROM t_project_course_rel r
WHERE r.project_id LIKE 'seed20261216b_%';

DELETE FROM t_project_resource
WHERE id LIKE 'seed20261216b_%';

INSERT INTO t_project_resource
(id, project_title, field_category, practice_mode, practice_hours,
 course_summary, course_summary_ids, tech_tags, cover_image, project_intro,
 intro_video, team_name, practice_env, project_status, submit_times,
 audit_user_id, audit_user_name, audit_time, audit_remark,
 org_name, org_code, saas_id, platform_code, creator_id, creator_name,
 status, del_flag, created_by, created_date, last_modified_by, last_modified_date,
 public_scope)
VALUES
${mainRows.join(',\n')};

INSERT INTO t_project_course_rel
(id, project_id, course_id, course_name, org_code, saas_id, platform_code,
 status, del_flag, created_by, created_date, last_modified_by, last_modified_date)
VALUES
${relRows.join(',\n')};
`

writeFileSync(OUT, sql, 'utf8')
console.log('written:', OUT, 'rows:', ROWS.length)
