# 数据库脚本初始化顺序（train_group3）

> 适用：海马智训平台 Train-Core（MariaDB 11.x / MySQL 8 兼容）。
> 本目录脚本是在课程共享开发库 `train_group3` 上**按实验进度增量累积**的，并非从零设计的一键全量建库脚本。面试/演示优先使用已迁移完成的现有库；确需重建时，先备份，并按下列顺序执行。

## 一、执行顺序

| 序号 | 脚本（相对 `Train-Core/`） | 作用 | 幂等性 |
| --- | --- | --- | --- |
| 1 | `train_group3_实验一建表.sql` | 实验一核心业务表（项目资源主表等） | 建表 DDL，通常仅执行一次 |
| 2 | `docs/sql/train_group3_实验一补充_项目资料与阶段任务.sql` | 项目附件资料、阶段任务相关表 | 仅执行一次 |
| 3 | `docs/sql/train_group3_补充_阶段任务两层结构.sql` | 阶段—子任务两层结构字段补充 | 仅执行一次 |
| 4 | `docs/sql/train_group3_实验六补充_管理员与评分模板.sql` | 管理员侧能力与评分模板表/初始数据 | 仅执行一次 |
| 5 | `docs/sql/train_group3_种子_演示项目覆盖各领域.sql` | 各应用领域演示项目（第一批） | 种子数据，**勿重复执行** |
| 6 | `docs/sql/train_group3_种子_第二批_扩充与趋势.sql` | 第二批演示数据与趋势统计样本 | 种子数据，**勿重复执行** |
| 7 | `docs/sql/train_group3_回填_066c项目阶段任务.sql` | 为指定历史项目回填阶段任务树 | 仅执行一次 |
| 8 | `docs/sql/train_group3_补充_文件说明与引用计数.sql` | `t_project_file.file_description`、`t_project_resource.cite_count` 列补齐，并为已公开项目生成演示引用数 | 幂等，可重复执行 |
| 9 | `docs/sql/train_group3_补充_演示账号ID与项目归属.sql` | 固定演示账号 ID（builder01=9003 等），把 49 条“课程建设者”项目归属到 9003，支撑“我的项目”按登录人过滤 | 幂等，可重复执行 |

> 说明：序号 8、9 为 2026-12-25 面试完善阶段新增，均为 `ADD COLUMN IF NOT EXISTS` / 带条件 `UPDATE`，可安全重复执行；其余早期脚本按课程节点只执行一次，重复导入种子可能产生重复数据。

## 二、不参与初始化的文件

- `backup_before_seed_20261216.sql`：导入第二批种子前的**数据备份**，不是初始化脚本，不要在新库执行。
- `add_unique_index_for_student_evaluation.sql`：更早实验（评教模块）的唯一索引补丁，仅当对应旧表缺少该索引时按需执行；海马主业务库通常已包含，不属于本项目初始化主链路。

## 三、执行方式

命令行（PowerShell，注意指定 `utf8mb4`，避免中文种子乱码）：

```powershell
$mysql = "D:\develop\MySQL\bin\mysql.exe"
$args = @("-h","<DB_HOST>","-P","3306","-u","<USER>","-p<PASSWORD>",
          "--default-character-set=utf8mb4","train_group3")

# 按上表顺序逐个导入，例如：
Get-Content -Raw -Encoding UTF8 "train_group3_实验一建表.sql" | & $mysql @args
Get-Content -Raw -Encoding UTF8 "docs\sql\train_group3_实验一补充_项目资料与阶段任务.sql" | & $mysql @args
# ...依次执行到序号 9
```

或登录 MySQL 后使用 `source`：

```sql
SET NAMES utf8mb4;
USE train_group3;
SOURCE train_group3_实验一建表.sql;
-- 其余按顺序 SOURCE docs/sql/...
```

## 四、注意事项

1. **框架表**：用户/权限、Liquibase 变更记录等框架表可能由应用启动时的 Liquibase/JPA 自动维护。若从完全空库重建，建议先让 Train-Core 以 dev 配置成功启动一次，再导入业务脚本与种子，避免缺表。
2. **执行前备份**：对共享库执行序号 5、6 等种子脚本前，先参考 `backup_before_seed_20261216.sql` 做整库或相关表备份。
3. **演示账号**：`admin / edu / builder01`，口令均为 `123456`（本地令牌登录，不依赖远程认证中心）。账号 ID 固定为 `9001 / 9002 / 9003`，由后端 `AuthAccount` 签发进 JWT；序号 9 脚本只对齐业务数据的 `creator_id`，不写账号表。
4. **回滚**：
   - 序号 9 的归属回填可按脚本注释将 `creator_id=9003 AND creator_name='课程建设者'` 的记录重置为 `NULL`。
   - 序号 8 新增列保留不影响旧代码；如需回退引用演示数，可将 `cite_count` 清零，列无需删除。
