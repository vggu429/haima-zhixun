# 学生项目详情页面 API 接口说明文档

## 页面功能概述

学生项目详情页面展示学生在项目中的综合信息，包括：
- 基本信息：姓名、学院、专业、班级、项目岗位
- 能力评分趋势变化（折线图）
- 任务完成情况（应提交/实际提交数量及百分比）
- 能力阶段评价占比（饼图）
- 学生项目画像（标签云）
- 导师综合评语（企业导师和校内导师）
- 总分和能力阶段

---

## 接口列表

### 1. 获取学生基本信息和项目岗位

**接口路径：** `POST /api/statistic/student/detail`

**接口编号：** 004XXX（新增）

**功能描述：** 获取学生在项目中的基本信息，包括姓名、学院、专业、班级、项目岗位、当前能力阶段、总分等

**请求参数：**
```json
{
  "materialId": 789,  // 项目ID（必填）
  "studentId": 456    // 学生ID（必填）
}
```

**响应数据：**
```json
{
  "code": 200,
  "data": {
    "id": 123,
    "studentId": 456,
    "studentName": "张同学",
    "studentNo": "2023001",
    "collegeName": "工程学院",
    "studentMajor": "数字媒体技术",
    "clazzName": "数媒2301",
    "positionName": "前端开发",
    "phaseName": "独立",
    "mentorScore": 92,
    "avatar": "http://xxx/avatar.jpg",
    "evaluationStatus": "2"
  }
}
```

**涉及表：**
- `conf_material_student_relation` - 项目学生关系表

**SQL 查询逻辑：**
```sql
-- 查询学生在项目中的基本信息
SELECT 
  r.id,
  r.student_id,
  r.student_name,
  r.student_no,
  r.college_name,
  r.student_major,
  r.clazz_name,
  r.position_name,
  r.phase_name,
  r.mentor_score,
  r.avatar,
  r.evaluation_status
FROM conf_material_student_relation r
WHERE r.material_id = #{materialId}
  AND r.student_id = #{studentId}
  AND r.del_flag = '0'
LIMIT 1
```

---

### 2. 获取能力评分趋势变化数据

**接口路径：** `POST /api/statistic/score/trend`

**接口编号：** 011XXX（新增）

**功能描述：** 获取学生在项目各阶段（每周/每阶段）的能力评分变化趋势，用于绘制折线图

**请求参数：**
```json
{
  "materialId": 789,   // 项目ID（必填）
  "studentId": 456     // 学生ID（必填）
}
```

**响应数据：**
```json
{
  "code": 200,
  "data": {
    "scoreTrend": [
      {"week": "第一周", "score": 75, "phase": "见习"},
      {"week": "第二周", "score": 82, "phase": "见习"},
      {"week": "第三周", "score": 78, "phase": "协助"},
      {"week": "第四周", "score": 85, "phase": "协助"},
      {"week": "第五周", "score": 88, "phase": "独立"},
      {"week": "第六周", "score": 92, "phase": "独立"}
    ],
    "phaseThresholds": {
      "见习": 60,
      "协助": 70,
      "独立": 80,
      "帮带": 90
    }
  }
}
```

**涉及表：**
- `proc_student_phase` - 学生阶段表
- `proc_student_score` - 学生阶段/维度评分信息表
- `conf_phase_config` - 阶段配置表

**SQL 查询逻辑：**
```sql
-- 查询学生各阶段的评分记录（按时间排序）
SELECT 
  p.phase_name,
  p.score,
  p.created_date,
  -- 可选：计算周数（根据created_date与项目开始时间的差值）
  TIMESTAMPDIFF(WEEK, m.start_time, p.created_date) + 1 as week_number
FROM proc_student_phase p
LEFT JOIN conf_project_material m ON p.material_id = m.id
WHERE p.student_info_id = #{studentId}
  AND p.material_id = #{materialId}
  AND p.del_flag = '0'
ORDER BY p.created_date ASC

-- 查询阶段配置阈值
SELECT 
  phase_name,
  min_score,
  max_score
FROM conf_phase_config
WHERE saas_id = #{saasId}
  AND del_flag = '0'
ORDER BY min_score ASC
```

---

### 3. 获取任务完成情况统计

**接口路径：** `POST /api/statistic/task/completion`

**接口编号：** 011XXX（新增）

**功能描述：** 获取学生在项目中应提交的任务数和实际提交的任务数

**请求参数：**
```json
{
  "materialId": 789,   // 项目ID（必填）
  "studentId": 456     // 学生ID（必填）
}
```

**响应数据：**
```json
{
  "code": 200,
  "data": {
    "totalTasks": 20,      // 应提交任务数
    "completedTasks": 18,  // 实际提交数
    "completionRate": 90   // 完成率（百分比）
  }
}
```

**涉及表:**
- `proc_material_task_student_relation` - 定阶任务学生关系表(存储学生在定阶任务下的提交状态)

**SQL 查询逻辑:**
```sql
-- 方案1: 使用一条SQL同时统计总数、完成数和完成率(推荐)
SELECT 
  COUNT(*) as totalTasks,
  SUM(CASE WHEN submission_status = '1' THEN 1 ELSE 0 END) as completedTasks,
  CASE 
    WHEN COUNT(*) > 0 THEN ROUND(
      SUM(CASE WHEN submission_status = '1' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 
      2
    )
    ELSE 0 
  END as completionRate
FROM proc_material_task_student_relation
WHERE student_id = #{studentId}
  AND material_id = #{materialId}
  AND del_flag = '0'

-- 字段说明:
-- submission_status: 提交状态 (0未提交, 1已提交)
-- del_flag: 逻辑删除标记 (0正常, 1删除)
```

---

### 4. 获取能力阶段评价占比

**接口路径：** `POST /api/statistic/stage/distribution`

**接口编号：** 004XXX（新增）

**功能描述：** 获取单个学生在项目中的能力阶段历史分布情况，用于绘制饼图（展示学生在各个能力阶段的停留时长或次数占比）

**请求参数：**
```json
{
  "materialId": 789,   // 项目ID（必填）
  "studentId": 456     // 学生ID（必填）
}
```

**响应数据：**
```json
{
  "code": 200,
  "data": {
    "abilityStages": [
      {"stageName": "见习", "count": 2, "percentage": 20.00},
      {"stageName": "协助", "count": 3, "percentage": 30.00},
      {"stageName": "独立", "count": 4, "percentage": 40.00},
      {"stageName": "帮带", "count": 1, "percentage": 10.00}
    ]
  }
}
```

**涉及表：**
- `proc_student_phase` - 学生阶段表

**SQL 查询逻辑：**
```sql
-- 按能力阶段分组统计学生的阶段记录数量
SELECT 
  phase_name,
  COUNT(*) as count,
  ROUND(
    COUNT(*) * 100.0 / (
      SELECT COUNT(*) 
      FROM proc_student_phase 
      WHERE student_info_id = #{studentId}
        AND material_id = #{materialId}
        AND del_flag = '0'
    ), 
    2
  ) as percentage
FROM proc_student_phase
WHERE student_info_id = #{studentId}
  AND material_id = #{materialId}
  AND del_flag = '0'
GROUP BY phase_name
ORDER BY count DESC
```

**说明：** 此接口用于统计单个学生在项目中各个能力阶段的分布情况，反映学生的成长轨迹。

---

### 5. 获取学生项目画像(标签云)

**接口路径:** `POST /api/statistic/student/portrait`

**接口编号:** 004XXX(新增)

**功能描述:** 根据导师对学生的评价内容提取关键词,生成学生画像标签

**请求参数：**
```json
{
  "materialId": 789,   // 项目ID（必填）
  "studentId": 456     // 学生ID（必填）
}
```

**响应数据:**
```json
{
  "code": 200,
  "data": {
    "portrait": [
      {"tag": "技术扎实", "weight": 9},
      {"tag": "沟通顺畅", "weight": 8},
      {"tag": "学习力强", "weight": 9},
      {"tag": "执行力高", "weight": 10},
      {"tag": "规范性强", "weight": 7},
      {"tag": "逻辑严密", "weight": 8},
      {"tag": "团队核心", "weight": 9},
      {"tag": "抗压性好", "weight": 8}
    ]
  }
}
```

**涉及表:**
- `conf_material_mentor_comment` - 导师评分历史表

**SQL 查询逻辑:**
```sql
-- 查询导师评语(用于后续关键词提取)
SELECT 
  c.comment,
  c.score
FROM conf_material_mentor_comment c
WHERE c.material_id = #{materialId}
  AND c.student_id = #{studentId}
  AND c.del_flag = '0'
ORDER BY c.created_date DESC

-- 注意:标签生成需要在Service层通过文本分析/关键词提取算法实现
-- 建议方案:
-- 1. 从导师评语中提取高频关键词
-- 2. 使用预设的标签词典匹配评语内容
-- 3. 根据评分和出现频率计算权重
-- 4. 返回Top N个标签
```



### 6. 获取导师综合评语

**接口路径：** `POST /api/statistic/mentor/comments`

**接口编号：** 004XXX（新增）

**功能描述：** 获取企业导师和校内导师对该学生的综合评语

**请求参数：**
```json
{
  "materialId": 789,   // 项目ID（必填）
  "studentId": 456     // 学生ID（必填）
}
```

**响应数据：**
```json
{
  "code": 200,
  "data": {
    "comments": [
      {
        "mentorId": 1001,
        "mentorName": "王导师",
        "mentorType": "企业导师",
        "comment": "该生在项目中负责前端架构设计，表现出了极强的专业素养，对复杂交互的实现非常到位。",
        "score": 92,
        "commentDate": "2026-06-08 14:30:00"
      },
      {
        "mentorId": 1002,
        "mentorName": "李老师",
        "mentorType": "校内导师",
        "comment": "学习态度端正，能够很好地将课堂知识应用到实际项目中，是团队的核心骨干。",
        "score": 90,
        "commentDate": "2026-06-08 15:00:00"
      }
    ]
  }
}
```

**涉及表：**
- `conf_material_mentor_comment` - 导师评分历史表
- `conf_material_mentor_relation` - 项目导师关系表
- `edu_teacher_info` - 教师信息表（通过 BasicFeign 调用）

**SQL 查询逻辑：**
```sql
-- 查询导师评语（包含导师类型）
SELECT 
  c.id,
  c.mentor_id,
  c.comment,
  c.score,
  c.created_date as commentDate,
  t.teacher_name as mentorName,
  t.type as mentorType  -- 'enterprise':企业导师, 'school':校内导师
FROM conf_material_mentor_comment c
LEFT JOIN edu_teacher_info t ON c.mentor_id = t.id
WHERE c.material_id = #{materialId}
  AND c.student_id = #{studentId}
  AND c.del_flag = '0'
ORDER BY c.created_date DESC

-- 如果需要获取最新的评语（每个导师只取最新一条）
SELECT 
  c.id,
  c.mentor_id,
  c.comment,
  c.score,
  c.created_date as commentDate,
  t.teacher_name as mentorName,
  t.type as mentorType
FROM conf_material_mentor_comment c
INNER JOIN (
  SELECT mentor_id, MAX(created_date) as max_date
  FROM conf_material_mentor_comment
  WHERE material_id = #{materialId}
    AND student_id = #{studentId}
    AND del_flag = '0'
  GROUP BY mentor_id
) latest ON c.mentor_id = latest.mentor_id 
  AND c.created_date = latest.max_date
LEFT JOIN edu_teacher_info t ON c.mentor_id = t.id
WHERE c.del_flag = '0'
ORDER BY c.created_date DESC
```

---

## 数据表汇总

### 核心业务表

| 表名 | 说明 | 主要用途 |
|------|------|----------|
| `conf_material_student_relation` | 项目学生关系表 | 存储学生与项目的关联关系，包含学生基本信息、岗位、能力阶段、导师评分等 |
| `proc_material_task_student_relation` | 定阶任务学生关系表 | 存储学生与任务的关联关系，包含任务提交状态、定阶状态、成绩等 |
| `proc_student_phase` | 学生阶段表 | 记录学生在各阶段的评分和定阶信息 |
| `proc_student_score` | 学生阶段/维度评分信息表 | 记录学生在各评分维度上的详细得分 |
| `conf_material_mentor_comment` | 导师评分历史表 | 记录导师对学生的评分和评语 |
| `conf_material_mentor_relation` | 项目导师关系表 | 存储导师与项目的关联关系 |
| `conf_phase_config` | 阶段配置表 | 配置各能力阶段的分数范围 |

### 外部服务表（通过 Feign 调用）

| 服务 | 接口 | 说明 |
|------|------|------|
| basic 服务 | `basicFeign.getTeacherInfo()` | 获取当前登录用户（导师）的教师信息 |

---

## 接口调用时序

```
前端页面加载（传入 materialId 和 studentId）
  ├─ 1. 调用 POST /api/statistic/student/detail 获取学生基本信息
  ├─ 2. 调用 POST /api/statistic/score/trend 获取能力评分趋势
  ├─ 3. 调用 POST /api/statistic/task/completion 获取任务完成情况
  ├─ 4. 调用 POST /api/statistic/stage/distribution 获取能力阶段占比
  ├─ 5. 调用 POST /api/statistic/student/portrait 获取学生项目画像
  └─ 6. 调用 POST /api/statistic/mentor/comments 获取导师综合评语
```

**说明：** 所有接口统一归集到 `StatisticController` 控制器中，便于统一管理和维护。

---

## 注意事项

1. **统一参数规范**：所有接口统一使用 `materialId`（项目ID）和 `studentId`（学生ID）作为核心请求参数
2. **数据权限**：所有接口需要根据当前登录用户的 orgCode 和 saasId 进行数据权限过滤
3. **逻辑删除**：查询时需要过滤 del_flag = '0' 的有效数据
4. **最新记录**：对于存在历史版本的数据，需要筛选 is_latest_flag = '1' 的最新记录
5. **导师信息获取**：根据项目规范，获取 mentorId 时必须通过 BasicFeign 调用 basic 服务的 getTeacherInfo 接口，从返回的 EduTeacherInfoDTO 中提取教师 ID
6. **性能优化**：趋势数据和画像数据建议使用 Redis 缓存，缓存时间 5 分钟
7. **空值处理**：当学生未完成任务或未被评价时，相关字段应返回默认值（0 或空字符串）
8. **参数校验**：materialId 和 studentId 均为必填参数，需在 Controller 层进行校验

---

## 需要新增的接口

根据页面需求，以下接口需要新增：

1. ✅ **getStudentScoreTrend** - 获取能力评分趋势变化数据（需新增，参数：materialId + studentId）
2. ✅ **getTaskCompletionStats** - 获取任务完成情况统计（需新增，参数：materialId + studentId）
3. ✅ **getStudentPortrait** - 获取学生项目画像（需新增，参数：materialId + studentId）
4. ✅ **getMentorComments** - 获取导师综合评语（需新增，参数：materialId + studentId）
5. ✅ **getStudentAbilityStageDistribution** - 获取学生能力阶段分布（需新增，参数：materialId + studentId）

已有接口调整：
- ⚠️ **getStudentRelationDetail** - 获取学生详情（已存在，需调整为支持 materialId + studentId 查询）
- ❌ **getStudentAbilityStageStatistics** - 获取能力阶段占比统计（已存在，但用于项目级别统计，不适用于单个学生）

---

## 附录：能力阶段字典

| 阶段名称 | 分数范围 | 说明 |
|---------|---------|------|
| 见习 | 60-69 | 初级阶段，需要导师全程指导 |
| 协助 | 70-79 | 中级阶段，可协助完成任务 |
| 独立 | 80-89 | 高级阶段，可独立完成任务 |
| 帮带 | 90-100 | 专家阶段，可帮带其他学生 |

**注：** 分数范围可在 `conf_phase_config` 表中配置，支持按租户（saasId）自定义。

---

**文档版本：** v1.0  
**生成日期：** 2026-06-08  
**维护人员：** zhachang
