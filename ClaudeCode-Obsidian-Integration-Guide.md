# 	Claude Code + Obsidian 集成方案

## 概述

本方案将 Codex、Claude Code 的项目记忆管理与 Obsidian 知识库深度集成，实现高效的开发知识管理系统。

## 核心理念

- **CLAUDE.md**: Claude Code 的主入口文件，存放核心指令和快速索引
- **MEMORY.md**: Codex 和 Claude Code 共用的长期稳定记忆文件
- **Obsidian Vault**: 详细的知识库，存放完整文档和知识图谱
- **双向协同**: `MEMORY.md + CLAUDE.md + Obsidian Vault` 共同维护项目记忆

## 目录结构

```
your-project/
├── CLAUDE.md                    # Claude Code 主配置文件
├── MEMORY.md                    # Codex + Claude Code 共享记忆文件
├── docs/                        # Obsidian Vault 根目录
│   ├── .obsidian/              # Obsidian 配置（自动生成）
│   ├── 00-index/               # 索引和导航
│   │   ├── README.md           # Vault 入口
│   │   └── quick-links.md      # 常用链接
│   ├── 01-tech-stack/          # 技术栈
│   │   ├── languages.md
│   │   ├── frameworks.md
│   │   ├── libraries.md
│   │   └── tools.md
│   ├── 02-architecture/        # 架构设计
│   │   ├── overview.md
│   │   ├── system-design.md
│   │   ├── data-model.md
│   │   ├── api-design.md
│   │   └── diagrams/
│   ├── 03-adr/                 # Architecture Decision Records
│   │   ├── template.md
│   │   ├── 001-tech-stack-selection.md
│   │   ├── 002-state-management.md
│   │   └── 003-testing-strategy.md
│   ├── 04-patterns/            # 代码模式和规范
│   │   ├── code-style.md
│   │   ├── naming-conventions.md
│   │   ├── error-handling.md
│   │   ├── testing-patterns.md
│   │   └── security-practices.md
│   ├── 05-api/                 # API 文档
│   │   ├── rest-endpoints.md
│   │   ├── graphql-schema.md
│   │   ├── websocket-events.md
│   │   └── authentication.md
│   ├── 06-database/            # 数据库
│   │   ├── schema.md
│   │   ├── migrations.md
│   │   └── queries.md
│   ├── 07-features/            # 功能模块文档
│   │   ├── user-auth.md
│   │   ├── payment.md
│   │   └── notifications.md
│   ├── 08-debugging/           # 调试和问题解决
│   │   ├── common-issues.md
│   │   ├── performance-optimization.md
│   │   ├── error-logs.md
│   │   └── troubleshooting-guide.md
│   ├── 09-setup/               # 环境配置
│   │   ├── dev-environment.md
│   │   ├── dependencies.md
│   │   ├── deployment.md
│   │   └── ci-cd.md
│   ├── 10-snippets/            # 代码片段库
│   │   ├── utils.md
│   │   ├── hooks.md
│   │   ├── components.md
│   │   └── sql-queries.md
│   ├── 11-learning/            # 学习笔记
│   │   ├── tutorials.md
│   │   ├── best-practices.md
│   │   └── resources.md
│   ├── 12-daily/               # 开发日志
│   │   ├── 2026-03/
│   │   │   ├── 2026-03-09.md
│   │   │   └── 2026-03-10.md
│   │   └── templates/
│   │       └── daily-note.md
│   └── 99-templates/           # Obsidian 模板
│       ├── adr-template.md
│       ├── feature-template.md
│       └── bug-report-template.md
├── src/                        # 源代码
└── tests/                      # 测试代码
```

## CLAUDE.md 模板

```markdown
# CLAUDE.md

This file provides guidance to Claude Code when working with code in this repository.

## 快速上下文

这是一个 [项目类型] 项目，使用 [主要技术栈]。

## 记忆协作

- `MEMORY.md`: 长期稳定记忆
- `docs/`: 详细知识库

## 技术栈

- **语言**: TypeScript/JavaScript/Python/etc
- **框架**: React/Vue/Next.js/Django/etc
- **数据库**: PostgreSQL/MongoDB/etc
- **部署**: Vercel/AWS/Docker/etc

详细信息: [[docs/01-tech-stack/overview.md]]

## 架构概览

[简要描述系统架构，2-3 句话]

完整架构文档: [[docs/02-architecture/overview.md]]

## 开发规范

### 代码风格
- 遵循 [[docs/04-patterns/code-style.md]]
- 命名规范: [[docs/04-patterns/naming-conventions.md]]

### 错误处理
- 统一错误处理模式: [[docs/04-patterns/error-handling.md]]

### 测试策略
- 测试规范: [[docs/04-patterns/testing-patterns.md]]
- 覆盖率要求: 80%+

## 常用命令

```bash
# 开发
npm run dev

# 测试
npm test
npm run test:coverage

# 构建
npm run build

# 部署
npm run deploy
```

## API 文档

- REST API: [[docs/05-api/rest-endpoints.md]]
- 认证方式: [[docs/05-api/authentication.md]]

## 关键决策

最新的架构决策记录请查看: [[docs/03-adr/]]

重要决策:
- [[docs/03-adr/001-tech-stack-selection.md]]
- [[docs/03-adr/002-state-management.md]]

## 常见问题

遇到问题先查看: [[docs/08-debugging/common-issues.md]]

## 环境配置

- 开发环境设置: [[docs/09-setup/dev-environment.md]]
- 依赖管理: [[docs/09-setup/dependencies.md]]

## 注意事项

- [列出项目特定的重要注意事项]
- [例如: 不要直接修改 generated/ 目录下的文件]
- [例如: 所有 API 调用必须包含错误处理]

## 文档索引

完整文档位于 `docs/` 目录，使用 Obsidian 打开以获得最佳体验。

快速导航: [[docs/00-index/quick-links.md]]
```

## Obsidian 配置建议

### 推荐插件

1. **核心插件**
   - Daily notes (日常笔记)
   - Templates (模板)
   - Graph view (知识图谱)
   - Backlinks (反向链接)
   - Outline (大纲)

2. **社区插件**
   - **Templater**: 高级模板功能
   - **Dataview**: 数据查询和展示
   - **Calendar**: 日历视图
   - **Kanban**: 看板管理
   - **Advanced Tables**: 表格编辑
   - **Excalidraw**: 绘图工具
   - **Git**: 自动同步到 Git
   - **Code Block**: 代码高亮增强

### Obsidian 设置建议

在 `.obsidian/` 目录下配置：

**核心设置**:
- 使用 Wiki 链接: `[[]]`
- 新建笔记位置: 当前文件夹
- 附件位置: `docs/attachments/`

**Daily Notes 设置**:
- 日期格式: `YYYY-MM-DD`
- 新笔记位置: `docs/12-daily/YYYY-MM/`
- 模板: `docs/99-templates/daily-note.md`

## 工作流程

### 1. 项目初始化

```bash
# 创建项目目录结构
mkdir -p docs/{00-index,01-tech-stack,02-architecture,03-adr,04-patterns,05-api,06-database,07-features,08-debugging,09-setup,10-snippets,11-learning,12-daily,99-templates}

# 执行 Claude Code /init 生成 CLAUDE.md
# 创建共享记忆文件
touch MEMORY.md

# 如果已存在，则在现有文件基础上补充项目上下文

# 在 Obsidian 中打开 docs/ 目录作为 vault
```

### 2. 日常开发流程

**开始新功能开发**:
1. 在 Obsidian 中创建功能文档: `docs/07-features/new-feature.md`
2. 记录设计思路、API 设计、数据模型
3. 如有架构决策，创建 ADR: `docs/03-adr/00X-decision.md`
4. 在 CLAUDE.md 中添加快速引用（如果是核心功能）
5. 使用 Claude Code 开始编码

**遇到问题时**:
1. 在 `docs/08-debugging/` 记录问题和解决方案
2. 使用 Obsidian 的双向链接关联相关文档
3. 更新 `common-issues.md`

**每日结束**:
1. 在 `docs/12-daily/` 创建当日笔记
2. 记录完成的工作、遇到的问题、明天的计划
3. 使用标签标记重要内容: `#bug` `#feature` `#optimization`

### 3. Claude Code 使用技巧

**在对话中引用文档**:
```
请参考 docs/04-patterns/error-handling.md 中的错误处理模式来实现这个功能
```

**让 Claude 更新文档**:
```
请将这个解决方案记录到 docs/08-debugging/common-issues.md
```

**查询项目信息**:
```
根据 CLAUDE.md 和相关文档，这个项目的认证方式是什么？
```

## ADR (Architecture Decision Record) 模板

在 `docs/99-templates/adr-template.md`:

```markdown
# ADR-XXX: [决策标题]

## 状态
[提议 | 已接受 | 已废弃 | 已替代]

## 日期
YYYY-MM-DD

## 上下文
[描述需要做出决策的背景和问题]

## 决策
[描述做出的决策]

## 理由
[解释为什么做出这个决策]

## 考虑的方案

### 方案 1: [名称]
- 优点:
- 缺点:

### 方案 2: [名称]
- 优点:
- 缺点:

## 后果

### 正面影响
-

### 负面影响
-

### 风险
-

## 相关决策
- [[docs/03-adr/XXX-related-decision.md]]

## 参考资料
-
```

## Daily Note 模板

在 `docs/99-templates/daily-note.md`:

```markdown
# {{date:YYYY-MM-DD}}

## 今日目标
- [ ]

## 完成的工作

### 功能开发
-

### Bug 修复
-

### 代码审查
-

## 遇到的问题

### 问题 1
**描述**:
**解决方案**:
**相关文档**: [[]]

## 学到的东西
-

## 明天计划
- [ ]

## 笔记
-

---
Tags: #daily-note
```

## Feature 文档模板

在 `docs/99-templates/feature-template.md`:

```markdown
# Feature: [功能名称]

## 概述
[简要描述这个功能]

## 需求
-
-

## 技术设计

### API 设计
```typescript
// API 接口定义
```

### 数据模型
```typescript
// 数据结构定义
```

### 组件结构
-

## 实现步骤
- [ ] 步骤 1
- [ ] 步骤 2
- [ ] 步骤 3

## 测试计划
- [ ] 单元测试
- [ ] 集成测试
- [ ] E2E 测试

## 相关文档
- [[docs/02-architecture/]]
- [[docs/05-api/]]

## 注意事项
-

---
Status: [[planning|in-progress|completed]]
Tags: #feature
```

## 最佳实践

### 1. 文档组织原则

- **保持 CLAUDE.md 简洁**: 只放核心信息和快速索引
- **详细内容放 Obsidian**: 完整的设计文档、决策过程、学习笔记
- **使用双向链接**: 建立知识网络，方便查找相关内容
- **定期整理**: 每周回顾和更新文档

### 2. 命名规范

- **文件名**: 使用小写字母和连字符，如 `error-handling.md`
- **ADR 编号**: 使用三位数字，如 `001-decision-name.md`
- **日期格式**: 统一使用 `YYYY-MM-DD`

### 3. 标签系统

建议使用的标签:
- `#feature`: 功能相关
- `#bug`: Bug 相关
- `#optimization`: 性能优化
- `#refactor`: 重构
- `#learning`: 学习笔记
- `#todo`: 待办事项
- `#important`: 重要内容

### 4. 版本控制

**Git 配置**:

`.gitignore` 添加:
```
# Obsidian
.obsidian/workspace.json
.obsidian/workspace-mobile.json
.trash/
```

保留的 Obsidian 配置:
```
.obsidian/app.json
.obsidian/appearance.json
.obsidian/core-plugins.json
.obsidian/community-plugins.json
```

### 5. 团队协作

- **统一模板**: 团队成员使用相同的文档模板
- **定期同步**: 使用 Git 同步文档变更
- **代码审查**: 重要的架构决策需要团队讨论并记录 ADR
- **知识分享**: 定期整理和分享有价值的文档

## 高级技巧

### 1. Dataview 查询示例

在 Obsidian 中使用 Dataview 插件查询文档:

**查询所有待办功能**:
```dataview
TABLE status, file.ctime as "创建时间"
FROM "docs/07-features"
WHERE contains(status, "in-progress")
SORT file.ctime DESC
```

**查询最近的 ADR**:
```dataview
TABLE status, date
FROM "docs/03-adr"
SORT date DESC
LIMIT 5
```

**查询本周的开发日志**:
```dataview
LIST
FROM "docs/12-daily"
WHERE file.ctime >= date(today) - dur(7 days)
SORT file.name DESC
```

### 2. Templater 脚本示例

自动生成 ADR 编号:

```javascript
<%*
const adrFolder = "docs/03-adr";
const files = app.vault.getMarkdownFiles()
  .filter(f => f.path.startsWith(adrFolder))
  .map(f => f.basename)
  .filter(name => /^\d{3}-/.test(name))
  .map(name => parseInt(name.substring(0, 3)))
  .sort((a, b) => b - a);

const nextNumber = files.length > 0 ? files[0] + 1 : 1;
const paddedNumber = String(nextNumber).padStart(3, '0');
tR += paddedNumber;
%>
```

### 3. 与 Claude Code 的深度集成

**在 CLAUDE.md 中使用条件引用**:

```markdown
## 当前开发重点

正在开发: [[docs/07-features/user-authentication.md]]

相关文档:
- 架构设计: [[docs/02-architecture/auth-flow.md]]
- API 文档: [[docs/05-api/auth-endpoints.md]]
- 安全规范: [[docs/04-patterns/security-practices.md]]
```

**让 Claude 自动更新文档**:

在与 Claude Code 对话时:
```
完成这个功能后，请更新以下文档:
1. docs/07-features/user-authentication.md - 标记为已完成
2. docs/12-daily/2026-03-09.md - 记录今天完成的工作
3. docs/08-debugging/common-issues.md - 如果遇到了值得记录的问题
```

## 示例项目

### 完整的 CLAUDE.md 示例

```markdown
# Project: TaskMaster Pro

## 快速上下文

这是一个现代化的任务管理 Web 应用，使用 Next.js 14 + TypeScript + PostgreSQL 构建。

## 技术栈

- **前端**: Next.js 14, React 18, TypeScript, Tailwind CSS
- **后端**: Next.js API Routes, Prisma ORM
- **数据库**: PostgreSQL 15
- **认证**: NextAuth.js
- **部署**: Vercel
- **测试**: Jest, React Testing Library, Playwright

详细信息: [[docs/01-tech-stack/overview.md]]

## 架构概览

采用 App Router 架构，服务端组件为主，客户端组件按需使用。使用 Prisma 作为 ORM，PostgreSQL 作为主数据库。认证通过 NextAuth.js 实现，支持 OAuth 和邮箱登录。

完整架构文档: [[docs/02-architecture/overview.md]]

## 开发规范

### 代码风格
- 使用 ESLint + Prettier
- 遵循 [[docs/04-patterns/code-style.md]]
- 组件命名: PascalCase，文件名: kebab-case

### 错误处理
- 统一使用 Result 模式: [[docs/04-patterns/error-handling.md]]
- API 错误码规范: [[docs/05-api/error-codes.md]]

### 测试策略
- 单元测试覆盖率 > 80%
- 关键流程必须有 E2E 测试
- 测试规范: [[docs/04-patterns/testing-patterns.md]]

## 常用命令

```bash
# 开发
npm run dev              # 启动开发服务器 (localhost:3000)
npm run db:studio        # 打开 Prisma Studio

# 测试
npm test                 # 运行单元测试
npm run test:e2e         # 运行 E2E 测试
npm run test:coverage    # 生成覆盖率报告

# 数据库
npm run db:migrate       # 运行数据库迁移
npm run db:seed          # 填充测试数据

# 构建
npm run build            # 生产构建
npm run start            # 启动生产服务器

# 代码质量
npm run lint             # 运行 ESLint
npm run type-check       # TypeScript 类型检查
```

## API 文档

- REST API: [[docs/05-api/rest-endpoints.md]]
- 认证流程: [[docs/05-api/authentication.md]]
- WebSocket 事件: [[docs/05-api/websocket-events.md]]

## 数据库

- Schema 设计: [[docs/06-database/schema.md]]
- 迁移记录: [[docs/06-database/migrations.md]]
- 常用查询: [[docs/10-snippets/sql-queries.md]]

## 关键决策

- [[docs/03-adr/001-nextjs-app-router.md]] - 选择 App Router
- [[docs/03-adr/002-prisma-orm.md]] - 使用 Prisma 作为 ORM
- [[docs/03-adr/003-nextauth.md]] - 认证方案选择

## 当前开发重点

正在开发: [[docs/07-features/real-time-collaboration.md]]

## 常见问题

- Prisma 客户端问题: [[docs/08-debugging/prisma-issues.md]]
- 部署问题: [[docs/08-debugging/deployment-issues.md]]
- 性能优化: [[docs/08-debugging/performance-optimization.md]]

## 环境配置

- 开发环境: [[docs/09-setup/dev-environment.md]]
- 环境变量: [[docs/09-setup/environment-variables.md]]
- Docker 配置: [[docs/09-setup/docker-setup.md]]

## 注意事项

- ⚠️ 不要直接修改 `prisma/migrations/` 目录
- ⚠️ 所有 API 路由必须包含认证检查
- ⚠️ 客户端组件使用 'use client' 指令
- ⚠️ 敏感信息使用环境变量，不要硬编码

## 文档索引

完整文档位于 `docs/` 目录，使用 Obsidian 打开以获得最佳体验。

快速导航: [[docs/00-index/quick-links.md]]
```

## 总结

这套集成方案的核心优势:

1. **清晰的职责分离**: CLAUDE.md 负责快速索引，Obsidian 负责详细文档
2. **强大的知识管理**: 利用 Obsidian 的双向链接和图谱功能
3. **高效的开发流程**: Claude Code 可以快速访问项目上下文
4. **团队协作友好**: 文档版本控制，易于分享和同步
5. **可扩展性**: 随着项目增长，文档结构可以灵活调整

## 下一步

1. 根据你的项目创建目录结构
2. 编写初始的 CLAUDE.md
3. 在 Obsidian 中打开 `docs/` 目录
4. 安装推荐的插件
5. 开始使用 Claude Code 进行开发，同时在 Obsidian 中记录知识

---

**版本**: 1.0
**更新日期**: 2026-03-09
**作者**: Claude Opus 4.6
