# MEMORY.md

This file stores long-lived shared memory for Codex and Claude Code when working in this repository.

## 记忆基线

- `CLAUDE.md`: Claude Code 侧的主入口与快速索引
- `MEMORY.md`: Codex 和 Claude Code 共用的长期稳定记忆
- `ry-cloud-mall/`: Obsidian 知识库，承载详细文档、日志、ADR 和排障记录

## 稳定项目事实

- 项目为 Maven 多模块微服务架构
- 后端核心版本为 Java 17 + Spring Boot 4.0.3
- 前端为 Vue 2 + Element UI
- 服务治理依赖 Nacos、Sentinel、Redis、Seata
- 认证中心为 `ruoyi-auth`
- 网关入口为 `ruoyi-gateway`
- 会员中心服务为 `ruoyi-user`
- 模块分层为 `ruoyi-api`、`ruoyi-common`、`ruoyi-modules`、`ruoyi-visual`
- Java 代码生成与修改需遵守统一注释规范：文件头包含作者/日期/描述，公共与保护方法补全 Javadoc，复杂逻辑补充行前注释，特殊绕过用 `// NOTE` 或 `// FIXME`

## 更新约定

- 新功能: 更新 `ry-cloud-mall/07-features/`
- 新架构决策: 更新 `ry-cloud-mall/03-adr/`
- 可复用问题解法: 更新 `ry-cloud-mall/08-debugging/`
- 每次重要工作结束: 更新 `ry-cloud-mall/12-daily/`
- 只有高价值、长期稳定的信息才回写到 `MEMORY.md`

## 协作约定

- Codex 和 Claude Code 共同维护 `ry-cloud-mall/`
- `CLAUDE.md` 保持简洁，主要放入口、约束和高频索引
- `MEMORY.md` 保持稳定，避免写入短期任务状态
- 在本仓库内，完成代码编写、重构或修复后，默认自动更新记忆管理：
  - 功能实现更新 `ry-cloud-mall/07-features/`
  - 排障与兼容性更新 `ry-cloud-mall/08-debugging/`
  - 当日工作记录更新 `ry-cloud-mall/12-daily/`
  - 长期稳定规则或架构事实回写 `MEMORY.md`
