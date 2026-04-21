# RuoYi-Mall 前后端分离版 → 若依微服务版迁移计划

## 背景说明

**当前状态**: RuoYi-Mall 是基于 RuoYi-Vue-SpringBoot3 的单体应用，采用多 Maven 模块结构，包含 `mall-admin`、`mall-mobile`、`mall-framework`、`mall-system`、`mall-common` 等模块，所有业务共享同一个数据库和单一部署单元。

**目标状态**: 迁移为 RuoYi Cloud 微服务架构，引入 Spring Cloud 生态（Nacos、Spring Cloud Gateway、OpenFeign、Sentinel 等），将各业务域拆分为独立微服务，实现水平扩展、故障隔离和团队独立开发。

**迁移原因**: 电商业务规模增长，需要对商品、订单、支付等核心服务独立扩展；团队规模扩大需要服务解耦；提升系统可用性和容错能力。

---

## 架构对比

| 方面 | 当前（单体） | 目标（微服务） |
|-----|------------|-------------|
| 部署单元 | 单个 JAR | 多个独立服务 |
| 认证 | JWT 双过滤器（framework 层内置） | OAuth2+JWT（独立 Auth Service，网关层统一认证） |
| 配置管理 | `application.yml` 本地文件 | Nacos 配置中心（集中管理 + 动态刷新） |
| 服务发现 | 无（单体不需要） | Nacos 注册中心 |
| 服务通信 | 本地方法调用 | OpenFeign RPC |
| 熔断降级 | 无 | Sentinel |
| 数据库 | 单一 MySQL（67张表） | 按服务域分库 |
| 事务 | 本地 ACID 事务 | SAGA 模式 + 消息队列（最终一致性） |

---

## 目标微服务拆分方案

```
ruoyi-mall-cloud (新架构)
├── ruoyi-gateway          # API 网关（新增）- Spring Cloud Gateway
├── ruoyi-auth             # 认证服务（新增）- 从 mall-framework 分离
├── ruoyi-system           # 系统管理（重构）- 从 mall-system 分离
├── ruoyi-product          # 商品服务（新增）- 从 mall-admin 提取
├── ruoyi-merchant         # 商户服务（新增）- 从 mall-admin 提取
├── ruoyi-order            # 订单服务（新增）- 从 mall-mobile 提取
├── ruoyi-payment          # 支付服务（新增）- 从 mall-mobile 提取
├── ruoyi-user             # 会员服务（新增）- 从 mall-mobile 提取
├── ruoyi-marketing        # 营销服务（新增）- 从 mall-mobile 提取
├── ruoyi-common           # 公共模块（保留）- 共享 DTO/工具类
└── ruoyi-framework        # 框架层（重构）- Spring Cloud 配置
```

---

## 实施步骤

### 阶段一：基础设施搭建（约 2 周）

#### 1.1 搭建 Nacos 注册 & 配置中心

- **操作**: 下载并部署 Nacos 2.x（建议 2.3.x 适配 Spring Boot 3）
- **配置**:
  - 创建命名空间：`ruoyi-dev`、`ruoyi-test`、`ruoyi-prod`
  - 将 `application.yml` 和 `application-druid.yml` 中的配置迁移到 Nacos Config
  - 每个服务对应一个 `{service-name}-{env}.yml` 配置文件
- **依赖引入**（父 pom.xml）:
  ```xml
  <spring-cloud.version>2023.0.x</spring-cloud.version>
  <spring-cloud-alibaba.version>2023.0.x</spring-cloud-alibaba.version>
  ```

#### 1.2 搭建 API 网关（ruoyi-gateway）

- **新建模块**: `ruoyi-gateway`，引入 `spring-cloud-starter-gateway`
- **关键职责**:
  - 路由转发（替代原来的直接访问 `:8080`）
  - 统一认证过滤器（替代 `JwtAuthenticationTokenFilter` + `MallJwtAuthenticationTokenFilter`）
  - 请求头注入（将用户信息传递给下游服务）
- **路由配置示例**:
  ```yaml
  spring.cloud.gateway.routes:
    - id: ruoyi-system
      uri: lb://ruoyi-system
      predicates: [Path=/system/**]
    - id: ruoyi-product
      uri: lb://ruoyi-product
      predicates: [Path=/product/**]
    - id: ruoyi-auth
      uri: lb://ruoyi-auth
      predicates: [Path=/auth/**]
      filters: [StripPrefix=1]
  ```
- **关键文件（新建）**:
  - `AuthenticationFilter.java` - 全局认证过滤器
  - `GatewayConfig.java` - 路由配置
  - `application.yml` + `bootstrap.yml`

---

### 阶段二：认证服务独立（约 2 周）

#### 2.1 创建 ruoyi-auth 服务

- **从以下文件提取逻辑**:
  - `mall-framework/.../web/service/SysLoginService.java`
  - `mall-framework/.../security/filter/JwtAuthenticationTokenFilter.java`
  - `mall-framework/.../security/filter/MallJwtAuthenticationTokenFilter.java`
  - `mall-common/.../utils/MallSecurityUtils.java`
  - `mall-common/.../core/domain/model/LoginUser.java`
  - `mall-common/.../core/domain/model/MallLoginUser.java`

- **Auth Service 新结构**:
  ```
  ruoyi-auth/
  ├── AuthController.java              # POST /auth/login, POST /auth/logout
  ├── service/AuthService.java         # 登录验证、Token 生成
  ├── client/SystemServiceClient.java  # OpenFeign 调用 ruoyi-system 获取用户信息
  └── bootstrap.yml                    # Nacos 配置
  ```

- **认证流程变化**:
  - **之前**: 客户端 → `POST /login` → `SysLoginService`（单体内部） → 存 Redis
  - **之后**: 客户端 → 网关 → `POST /auth/login` → Auth Service → 调用 System Service 验证用户 → 生成 Token → 存 Redis

#### 2.2 网关认证过滤器

- **替代原来的**: `JwtAuthenticationTokenFilter` 和 `MallJwtAuthenticationTokenFilter`
- **逻辑**: 所有请求到网关 → 验证 Token（查 Redis）→ 将用户 ID 注入请求头 `X-User-Id`
- **微服务端**: 从请求头读取用户信息，不再依赖 Spring Security Filter

---

### 阶段三：核心业务服务拆分（约 6-8 周）

#### 3.1 拆分 ruoyi-system（系统管理服务）

- **来源**: `mall-system/` + `mall-admin/web/controller/system/`
- **包含**: `sys_*` 17张系统表
- **新数据库**: `ruoyi_system`（保留原 `sys_*` 表）
- **同时对外暴露 OpenFeign 接口**（供其他服务调用用户/权限信息）:
  ```java
  @FeignClient(name = "ruoyi-system")
  public interface SystemServiceClient {
      @GetMapping("/system/user/{id}")
      R<SysUser> getUserById(@PathVariable Long id);
  }
  ```

#### 3.2 拆分 ruoyi-product（商品服务）

- **来源**: `mall-admin/product/`（brands, categories, ProductSpu）
- **包含**: `categories`、`brands`、`product_spu`、`product_sku` 等 8 张表
- **新数据库**: `ruoyi_product`
- **关键注意**: 保持 `VARCHAR(50)` UUID 主键（categories, product_spu, product_sku）

#### 3.3 拆分 ruoyi-merchant（商户服务）

- **来源**: `mall-admin/merchants/`、`shops/`、`finances/`、`withdrawals/`
- **包含**: `merchants`、`shops`、`merchant_finances` 等 6 张商户表
- **新数据库**: `ruoyi_merchant`

#### 3.4 拆分 ruoyi-user（会员服务）

- **来源**: `mall-mobile/user/`、`mall-mobile/cart/`、`mall-mobile/favorite/`
- **包含**: `mall_user`、`user_addresses`、`user_favorites`、`shopping_carts` 等 9 张用户表
- **新数据库**: `ruoyi_user`
- **认证变化**: 替换 `MallSecurityUtils.getMallLoginUser()` 为从请求头 `X-User-Id` 读取

#### 3.5 拆分 ruoyi-order（订单服务）

- **来源**: `mall-mobile/order/`
- **包含**: `orders`、`order_items`、`order_logs`、`order_aftersales`、`order_aftersale_logs` 5 张表
- **新数据库**: `ruoyi_order`
- **服务依赖**:
  - 调用 `ruoyi-product` 获取 SKU 信息
  - 调用 `ruoyi-user` 获取收货地址
  - 发消息给 `ruoyi-payment` 触发支付

#### 3.6 拆分 ruoyi-payment（支付服务）

- **来源**: `mall-mobile/payment/`、`mall-mobile/order/domain/Payment.java`
- **包含**: `payments`、`refunds`、`balance_logs` 3 张表
- **新数据库**: `ruoyi_payment`
- **保留**: 支付宝 SDK 集成（`AlipayServiceImpl.java`）

---

### 阶段四：分布式事务处理（约 2 周）

原单体中跨模块的 `@Transactional` 事务需要改为分布式方案：

#### 4.1 识别需要处理的跨服务事务

- **创建订单** = 订单服务（创建订单）+ 商品服务（扣库存）+ 会员服务（扣积分）
- **支付完成** = 支付服务（更新支付状态）+ 订单服务（更新订单状态）

#### 4.2 采用 SAGA 模式 + 消息队列

- **引入**: RabbitMQ 或 RocketMQ
- **流程**: 本地事务 → 发消息 → 下游服务消费 → 成功继续 / 失败发补偿事件
- **关键**: 每个步骤实现对应的补偿（回滚）逻辑

---

### 阶段五：运维与监控（约 1 周）

#### 5.1 分布式日志

- 引入 **SkyWalking** 实现链路追踪
- 统一日志格式，包含 `traceId` 便于问题定位

#### 5.2 熔断降级

- 引入 **Sentinel** 对 OpenFeign 调用进行保护
- 为每个 `@FeignClient` 实现 `fallback` 降级类

#### 5.3 Docker / K8s 部署

- 每个微服务写一个 `Dockerfile`
- 使用 `docker-compose.yml` 编排本地开发环境

---

## 关键文件改动清单

### 需要新建的关键文件

| 文件 | 模块 | 说明 |
|-----|------|------|
| `ruoyi-gateway/.../AuthenticationFilter.java` | gateway | 统一认证过滤器 |
| `ruoyi-auth/.../AuthController.java` | auth | 登录/登出接口 |
| `ruoyi-auth/.../AuthService.java` | auth | 认证逻辑 |
| `ruoyi-*/bootstrap.yml` | 所有服务 | Nacos 注册配置 |
| `ruoyi-*/.../client/*ServiceClient.java` | 各服务 | OpenFeign 客户端 |
| `ruoyi-*/.../fallback/*ServiceFallback.java` | 各服务 | Sentinel 降级类 |

### 需要重构的现有关键文件

| 原文件 | 原模块 | 迁移至 |
|-------|--------|-------|
| `SysLoginService.java` | mall-framework | ruoyi-auth |
| `JwtAuthenticationTokenFilter.java` | mall-framework | ruoyi-gateway（逻辑迁移） |
| `MallJwtAuthenticationTokenFilter.java` | mall-framework | ruoyi-gateway（逻辑迁移） |
| `SecurityConfig.java` | mall-framework | ruoyi-gateway + 各服务简化版 |
| `TokenService.java` | mall-framework | ruoyi-auth |
| `MallTokenService.java` | mall-common | ruoyi-auth |
| `application.yml` / `application-druid.yml` | mall-admin | Nacos 配置中心 |

### 需要保留的公共文件（迁入 ruoyi-common）

- `AjaxResult.java`、`R.java`（统一返回）
- `BaseEntity.java`（基础实体）
- `Constants.java`、`HttpStatus.java`（常量）
- 所有 `utils/` 工具类
- 所有 `annotation/` 注解

---

## 数据库迁移方案

### 按服务域分库

| 新数据库 | 对应表 | 原表数量 |
|---------|------|--------|
| `ruoyi_system` | `sys_*` 系统表 | 17张 |
| `ruoyi_product` | `categories`、`brands`、`product_*` | 8张 |
| `ruoyi_merchant` | `merchants`、`shops`、`merchant_*` | 6张 |
| `ruoyi_order` | `orders`、`order_*` | 5张 |
| `ruoyi_payment` | `payments`、`refunds`、`balance_logs` | 3张 |
| `ruoyi_user` | `mall_user` 及相关 | 9张 |
| `ruoyi_marketing` | 营销相关表 | 若干 |

### 迁移脚本策略

1. 数据同步（`INSERT INTO ruoyi_product.categories SELECT * FROM ruoyi_mall.categories`）
2. 双写验证（新服务写新库，同时写老库，验证一致性）
3. 流量切换（灰度切换到新服务）
4. 停止双写，下线老代码

---

## 渐进式迁移推荐时间线

```
第 1-2 周：基础设施
├── 部署 Nacos（注册中心 + 配置中心）
├── 创建 ruoyi-gateway（路由转发 + 认证）
└── 迁移配置到 Nacos

第 3-4 周：认证独立
├── 创建 ruoyi-auth 服务
├── 网关统一认证替代双过滤器
└── 测试登录/登出流程

第 5-8 周：核心服务拆分
├── ruoyi-system（系统管理）
├── ruoyi-product（商品服务）
├── ruoyi-merchant（商户服务）
└── 各服务间 OpenFeign 调用

第 9-12 周：交易链路服务拆分
├── ruoyi-user（会员服务）
├── ruoyi-order（订单服务）
├── ruoyi-payment（支付服务）
└── 引入 RabbitMQ 处理分布式事务

第 13-14 周：稳定与运维
├── Sentinel 熔断降级配置
├── SkyWalking 链路追踪
├── Docker/K8s 部署配置
└── 全链路压测和性能优化
```

---

## 各阶段验收标准

1. **阶段一（基础设施）**:
   - Nacos 控制台可访问（`http://localhost:8848/nacos`）
   - Gateway 启动成功，路由转发正常
   - 各服务可在 Nacos 中注册

2. **阶段二（认证服务）**:
   - `POST /auth/login` 返回 JWT Token
   - 携带 Token 请求受保护接口成功
   - Token 过期自动刷新机制正常

3. **阶段三（业务服务）**:
   - 每个服务独立启动，Swagger 文档可访问
   - 跨服务 API 调用（如商品详情页调用 SKU 接口）正常
   - 数据库分库后数据完整性验证

4. **阶段四（分布式事务）**:
   - 创建订单时库存正确扣减
   - 下单失败时库存正确回滚
   - 支付回调后订单状态正确更新

5. **整体验收**:
   - 原有 Swagger UI 中的所有接口均可通过网关访问
   - 性能测试（QPS、延迟）达标
   - 无数据丢失或不一致

---

## 重要注意事项

1. **ID 类型保持不变**: `product_spu`、`product_sku`、`categories` 的主键仍使用 `VARCHAR(50)` UUID 格式，Java 类型仍用 `String`
2. **渐进式迁移**: 强烈建议"新旧并行"——旧单体继续运行，新微服务逐步承接流量，避免一次性大迁移风险
3. **接口兼容性**: 网关路由设计要保证前端（Vue3）无需修改或最小化修改 API 路径
4. **事务拆分是最难的**: 优先完成无跨服务事务的简单服务，最后处理订单+支付的分布式事务
5. **Spring Boot 3 兼容性**: 确保 Spring Cloud 版本选 `2023.0.x`（适配 Spring Boot 3.x），Nacos 选 2.3.x+
