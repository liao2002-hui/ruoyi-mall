# 架构概览

RuoYi-Cloud 采用前后端分离的微服务架构。理解这个系统时，关键不是只记单个服务名，而是先看清楚顶层聚合模块，再看每个聚合模块下面的子模块职责。

## 系统结构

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

## 分层说明

- `ruoyi-ui` 是前端管理端入口
- `ruoyi-gateway` 是统一流量入口，负责请求转发和网关治理
- `ruoyi-auth` 负责认证授权相关能力
- `ruoyi-user` 是顶层独立会员中心服务，负责会员认证、资料维护、收货地址等 C 端能力
- `ruoyi-api/*` 负责服务间共享接口定义
- `ruoyi-common/*` 负责沉淀公共能力，不直接承载业务服务
- `ruoyi-modules/*` 负责具体业务服务
- `ruoyi-visual/*` 负责监控等可视化运维能力

## 关键提醒

- `ruoyi-job` 和 `ruoyi-file` 属于 `ruoyi-modules`，不是 `ruoyi-common`
- 仓库实际模块名是 `ruoyi-common-swagger`，不是 `ruoyi-common-swagob`

## 相关文档

- [[02-architecture/system-design]]
- [[02-architecture/api-design]]
- [[02-architecture/data-model]]
