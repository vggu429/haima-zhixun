# 海马智训 · 智慧实训资源建设与项目广场平台

面向高校实训场景的**项目资源建设、审核与共享平台**，打通「教师建设 → 提交审核 → 公开分发 → 引用沉淀」的完整闭环，并接入 AI 助手辅助项目立项与操作问答。

## 核心功能

- **项目建设**：基本信息、应用领域、教学团队、实训环境、项目资料附件、阶段任务树维护；支持草稿、提交审核、驳回修改、审核通过状态流转。
- **审核流程**：院级管理者审核，记录审核意见与完整审核日志，驳回后可修改再提交。
- **项目广场**：
  - 本校广场 / 全域广场切换，按最新、引用最多排序；
  - `SCHOOL`（本校公开）与 `ALL`（全域公开）两级分发范围，全域广场仅展示全域公开项目；
  - 引用次数真实落库计数，替代仅对当前页排序的前端假排序。
- **我的项目**：按当前登录人隔离数据，支持状态筛选、分页、编辑、提交、复制、上下架。
- **管理后台**：用户、角色、组织机构、数据字典维护。
- **AI 项目助手**：基于 Dify 工作流，支持上传教学大纲自动抽取项目信息并生成结构化 JSON、平台操作 RAG 问答；智能体不可用时后端自动走规则兜底，不阻塞主流程。

## 技术栈

| 端 | 技术 |
| --- | --- |
| 后端 | Java 8、Spring Boot / Spring Cloud、MyBatis-Plus、MySQL / MariaDB、Redis、Nacos、OpenFeign |
| 前端 | Vue 3、TypeScript、Vite、Naive UI、Pinia、Vue Router、ECharts |
| 接口 / AI | RESTful API、OpenAPI 3（Apifox 可导入）、Dify 工作流 |

## 模块结构

```
.
├── Train-Core/          # 后端服务（Maven）
│   ├── src/main/java    # 业务代码
│   ├── src/main/resources/config  # 配置（仅提交 *.example.yml）
│   └── docs             # 接口/库表设计说明、数据库脚本
├── haima-front/         # 前端工程（Vite + Vue3）
├── AI项目助手.yml        # Dify 智能体编排导出，可直接导入
├── 智慧实训平台-Apifox接口集合-openapi.json
└── README.md
```

## 快速开始

### 1. 初始化数据库

准备 MySQL 8 / MariaDB 与 Redis，创建数据库 `train_group3`，按
[`Train-Core/docs/sql/README-初始化顺序.md`](Train-Core/docs/sql/README-初始化顺序.md)
中的顺序执行建表与种子脚本。

### 2. 启动后端

要求 JDK 8、Maven 3.9+。

```bash
cd Train-Core
# 复制示例配置并填入自己的 MySQL / Redis / Nacos 连接信息
cp src/main/resources/config/application-dev.example.yml \
   src/main/resources/config/application-dev.yml
cp src/main/resources/config/bootstrap-dev.example.yml \
   src/main/resources/config/bootstrap-dev.yml

mvn spring-boot:run
# 或 mvn clean package 后 java -jar target/train-core.jar
```

后端默认端口 `8101`。若远程 Nacos 配置不可用，可使用本地外部配置目录覆盖启动参数：

```
--spring.profiles.active=dev
--spring.config.additional-location=file:///path/to/local-config/
```

### 3. 启动前端

要求 Node.js 18+。

```bash
cd haima-front
npm install
npm run dev
```

前端默认运行在 `http://localhost:5173`，开发服务器已将 `/api`、`/uploads` 代理到后端 `8101`。

### 4. 演示账号

种子环境内置三个账号，密码均为 `123456`：

| 账号 | 角色 |
| --- | --- |
| `builder01` | 课程建设者（教师） |
| `edu` | 院级管理者（审核） |
| `admin` | 系统管理员 |

> 以上账号与密码仅用于本地演示，生产部署请替换为真实身份体系并修改密码。

## 接口与智能体

- 根目录 `智慧实训平台-Apifox接口集合-openapi.json` 可直接导入 Apifox / Swagger 调试。
- `AI项目助手.yml` 为 Dify 应用编排：导入后配置自己的模型供应商与知识库即可使用；未配置 Dify 时后端使用内置规则应答。

## 说明

- 仓库中的业务数据均为脚本生成的演示数据。
- 配置中的内网地址、账号、密钥均已脱敏，请勿将真实环境凭据提交到公开仓库。

## 作者

骆潇（[GitHub @vggu429](https://github.com/vggu429)）
