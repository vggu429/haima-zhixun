# 海马智训 · WEB 管理端前端

Vue3 + Vite + TypeScript + Pinia + Vue Router + Naive UI + ECharts 工程，对应实践任务4：项目广场与项目审核页面开发。

## 一、环境要求

- Node.js v20.x 及以上（本机已用 v22 验证）
- 包管理器：pnpm / yarn / npm 均可（仓库附带 `pnpm-lock.yaml`）

## 二、启动

```bash
# 安装依赖
pnpm install

# 本地开发（默认 5173）
pnpm dev

# 类型检查 + 生产构建
pnpm build

# 本地 Mock 服务（前次课教学演示，非验收数据来源）
pnpm mock
```

## 三、目录结构

```
src/
├── api/            # 业务接口层：request 封装、project / dashboard / dict / assistant
├── components/     # 通用组件：basic-form 配置化表单、project 项目卡片
├── composables/    # 组合式函数：useForm、useChart
├── constants/      # 菜单、项目枚举字典（状态 / 方式 / 环境 / 角色）
├── layouts/        # 主布局（侧栏 + 顶栏 + 内容区）
├── router/         # 路由表 + 登录 / 角色守卫
├── stores/         # Pinia：user 用户与菜单、app 字典缓存
├── types/         # 全局类型：OutVo / ResultPage / 项目与审核 DTO
├── utils/          # feedback 提示、treeUtil 树形
└── views/          # 页面：dashboard、project（广场/详情/个人/审核）、assistant、dict
```

## 四、接口对接

- 统一返回封装 `OutVo<T>`：`code / msg / success / data`；分页 `ResultPage<T>`：`page / pageSize / pageCount / totalNumber / data`。
- Axios 拦截器：请求头带 `accessToken / userType / saasId / platformCode`；响应按业务码分流（SUCCESS 拆壳、TOKEN_EXPIRED 无感刷新、REFRESH_TOKEN_ERROR / 401 回登录、LOGIN_OTHER_PLACES / 412 互踢、NO_PERMISSION / 403 跳无权限页）。
- 后端控制器前缀：`/api/projectResource`、`/api/projectAuditLog`、`/api/dashboard`（状态统计 / 趋势 / 待办）、`/api/dict`（应用领域字典）。
- 接口根地址在 `.env.development` 的 `VITE_API_BASE_URL`，联调时改为实训室后端网关地址；**验收数据必须来自真实数据库，禁止使用 Mock 数据交差**。

## 五、主要页面与角色

| 页面 | 路由 | 可见角色 |
| --- | --- | --- |
| 首页看板 | `/dashboard` | 全部登录角色 |
| 项目广场 | `/project/square` | 全部登录角色 |
| 项目简介详情 | `/project/detail/:id` | 全部登录角色 |
| 个人项目 | `/project/mine` | 课程建设者 / 校级管理者 / 管理员 |
| 待审核列表 | `/project/audit` | 院级管理者 / 校级管理者 / 管理员 |
| 审核详情（操作 + 历史） | `/project/audit/:id` | 院级管理者 / 校级管理者 / 管理员 |
| AI 项目助手 | `/assistant` | 全部登录角色 |
| 字典管理 | `/dict/list` | 系统管理员 |

角色码与后端 `RoleEnum` 对齐：`BUILDER` 课程建设者、`MANAGER` 院级管理者、`DIRECTOR` 校级管理者、`ADMIN` 系统管理员（前端保留）。

## 六、打包提交注意

- 提交 GitLab / 压缩包前，**剔除 `node_modules/`、`dist/`、`.vite/` 缓存**（`.gitignore` 已默认排除）。
- 保留 `package.json`、锁文件、`src/` 与配置文件，他人安装依赖后可还原工程。
