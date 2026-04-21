# CLAUDE.md

This file provides guidance to Claude Code when working with code in this repository.

## 快速上下文

这是一个基于 Spring Boot 4、Spring Cloud、Spring Cloud Alibaba 和 Vue 2/Element UI 的前后端分离微服务项目。

长期项目记忆由 `MEMORY.md + CLAUDE.md + ry-cloud-mall/` 共同组成。

## 技术栈

- 后端: Java 17, Spring Boot 4.0.3, Spring Cloud 2025.1.0, Spring Cloud Alibaba 2025.1.0.0
- 前端: Vue 2.6.12, Vue Router 3, Vuex 3, Element UI 2.15.14, Vue CLI 4
- 数据访问: MyBatis Spring Boot 4.0.1, PageHelper, Druid, Dynamic Datasource
- 基础设施: Nacos, Redis, Sentinel, Seata, Spring Boot Admin
- API 文档: Springdoc OpenAPI 3.0.2

详细文档:
- `ry-cloud-mall/01-tech-stack/overview.md`
- `ry-cloud-mall/02-architecture/overview.md`

## 架构概览

RuoYi-Cloud 是一个 Maven 多模块微服务项目，结构需要按“顶层聚合模块 -> 子模块”理解，而不是把所有服务放在同一层。

```text
com.ruoyi
├── ruoyi-ui                              # 前端框架 [80]
├── ruoyi-gateway                         # 网关模块 [8080]
├── ruoyi-auth                            # 认证中心 [9200]
├── ruoyi-user                            # 会员中心服务 [9305]
├── ruoyi-api                             # 接口模块
│   └── ruoyi-api-system                  # 系统接口
├── ruoyi-common                          # 通用模块
│   ├── ruoyi-common-core                 # 核心模块
│   ├── ruoyi-common-datascope            # 权限范围
│   ├── ruoyi-common-datasource           # 多数据源
│   ├── ruoyi-common-log                  # 日志记录
│   ├── ruoyi-common-redis                # 缓存服务
│   ├── ruoyi-common-seata                # 分布式事务
│   ├── ruoyi-common-security             # 安全模块
│   ├── ruoyi-common-sensitive            # 数据脱敏
│   └── ruoyi-common-swagger             # 系统接口文档支持
├── ruoyi-modules                         # 业务模块
│   ├── ruoyi-system                      # 系统模块 [9201]
│   ├── ruoyi-gen                         # 代码生成 [9202]
│   ├── ruoyi-job                         # 定时任务 [9203]
│   └── ruoyi-file                        # 文件服务 [9300]
├── ruoyi-visual                          # 图形化管理模块
│   └── ruoyi-monitor                     # 监控中心 [9100]
```

结构速记:
- `ruoyi-user` 是顶层独立业务服务，承接商城会员中心能力
- `ruoyi-api/*` 提供跨模块接口抽象
- `ruoyi-common/*` 提供公共能力
- `ruoyi-modules/*` 提供业务服务
- `ruoyi-visual/*` 提供图形化运维能力

## 记忆管理规则

- `CLAUDE.md` 是 Claude Code 侧的主入口文件
- `MEMORY.md` 是 Codex 和 Claude Code 共用的长期稳定记忆文件
- `CLAUDE.md` 保留快速索引和高频约束
- 长文档、设计、问题记录、开发日志写在 `ry-cloud-mall/`
- 完成功能或修复问题后，优先更新:
  - `ry-cloud-mall/07-features/`
  - `ry-cloud-mall/08-debugging/`
  - `ry-cloud-mall/12-daily/`
- 长期稳定事实回写到 `MEMORY.md`
- 在本仓库内，代码任务完成后默认自动执行记忆同步，不需要用户逐次提醒

## 常用命令

```bash
# 后端构建
mvn clean install -DskipTests

# 单模块启动示例
mvn -pl ruoyi-auth spring-boot:run
mvn -pl ruoyi-gateway spring-boot:run
mvn -pl ruoyi-modules/ruoyi-system spring-boot:run

# 前端
cd ruoyi-ui
npm install
npm run dev
npm run build:prod
```

## 关键注意事项

- 多个服务通过 Nacos 读取配置，启动前先确认注册中心和配置中心可用
- Redis 是认证链路的重要依赖
- SQL 初始化脚本位于 `sql/`
- 不要把临时排障信息长期堆在 `CLAUDE.md`，应写入 Vault 后保留索引

## 文档索引

- Vault 入口: `ry-cloud-mall/00-index/README.md`
- 快速导航: `ry-cloud-mall/00-index/quick-links.md`
- 共享长期记忆: `MEMORY.md`
- 每日记录: `ry-cloud-mall/12-daily/2026-04/2026-04-08.md`
