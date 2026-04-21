# API 设计

## 总体约定

- 外部统一入口为网关服务
- 各业务模块保持独立服务边界
- OpenAPI 文档由 Springdoc 负责

## 服务端口

- `ruoyi-gateway`: 8080
- `ruoyi-auth`: 9200
- `ruoyi-system`: 9201
- `ruoyi-gen`: 9202
- `ruoyi-job`: 9203
- `ruoyi-file`: 9300
- `ruoyi-monitor`: 9100

## 待补充

- 网关路由明细
- 认证接口清单
- 系统模块核心 REST 接口
