# 系统设计

## 模块层级

系统按 4 类后端聚合模块和 1 个前端模块组织:

- 前端: `ruoyi-ui`
- 网关与认证: `ruoyi-gateway`、`ruoyi-auth`
- 顶层独立业务服务: `ruoyi-user`
- 接口抽象: `ruoyi-api/*`
- 公共能力: `ruoyi-common/*`
- 业务服务: `ruoyi-modules/*`
- 运维可视化: `ruoyi-visual/*`

其中:

- `ruoyi-api-system` 用于系统接口抽象
- `ruoyi-common-*` 只提供复用能力
- `ruoyi-user` 为会员中心独立服务，不归属 `ruoyi-modules`
- `ruoyi-system`、`ruoyi-gen`、`ruoyi-job`、`ruoyi-file` 才是具体业务服务

## 请求流

1. 前端 `ruoyi-ui` 发起请求
2. 请求经过 `ruoyi-gateway`
3. 认证与授权由 `ruoyi-auth` 和公共安全模块协同处理
4. 网关将请求路由到 `ruoyi-user`、`ruoyi-modules/*` 等具体服务
5. 服务通过 `ruoyi-common/*` 复用日志、安全、Redis、数据源等能力
6. 图形化监控由 `ruoyi-visual/ruoyi-monitor` 提供

## 设计特点

- Maven 多模块拆分清晰
- 公共能力集中在 `ruoyi-common/*`
- 顶层可以直接挂载独立业务服务，如 `ruoyi-user`
- 业务服务集中在 `ruoyi-modules/*`
- 接口抽象集中在 `ruoyi-api/*`
- 配置与注册中心统一交给 Nacos
- 网关层承接统一入口和流控治理

## 风险点

- 外部依赖较多，启动顺序会影响排障效率
- 配置大量依赖 Nacos，环境差异需要单独记录
