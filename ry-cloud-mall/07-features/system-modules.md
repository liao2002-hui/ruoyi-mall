# 系统模块总览

## 顶层结构

- `ruoyi-ui`: 前端框架
- `ruoyi-gateway`: 网关模块
- `ruoyi-auth`: 认证中心
- `ruoyi-user`: 会员中心服务
- `ruoyi-api`: 接口模块
- `ruoyi-common`: 通用模块
- `ruoyi-modules`: 业务模块
- `ruoyi-visual`: 图形化管理模块

## 顶层独立业务服务

- `ruoyi-user`: 会员中心服务
  - 当前已实现会员登录、注册、资料维护、收货地址管理
  - 详细说明见 [[07-features/ruoyi-user-module]]

## ruoyi-api

- `ruoyi-api-system`: 系统接口

## ruoyi-common

- `ruoyi-common-core`: 核心模块
- `ruoyi-common-datascope`: 权限范围
- `ruoyi-common-datasource`: 多数据源
- `ruoyi-common-log`: 日志记录
- `ruoyi-common-redis`: 缓存服务
- `ruoyi-common-seata`: 分布式事务
- `ruoyi-common-security`: 安全模块
- `ruoyi-common-sensitive`: 数据脱敏
- `ruoyi-common-swagger`: 系统接口文档支持

## ruoyi-modules

- `ruoyi-system`: 系统模块 [9201]
- `ruoyi-gen`: 代码生成 [9202]
- `ruoyi-job`: 定时任务 [9203]
- `ruoyi-file`: 文件服务 [9300]

## ruoyi-visual

- `ruoyi-monitor`: 监控中心 [9100]

## 文档使用方式

- 新功能请按模块新增单独文档
- 影响多个模块时补充关联关系和依赖服务
