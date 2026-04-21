# ruoyi-user 模块

## 模块定位

`ruoyi-user` 是会员中心服务，承接商城 C 端会员相关能力，当前以独立微服务形式挂在仓库顶层模块中。

## 当前已实现功能

### 会员认证相关

- 图形验证码获取
- 账号密码登录
- 账号注册并自动登录
- 短信验证码生成并写入 Redis
- 会员端 JWT 生成与 Redis 登录态写入

### 会员资料相关

- 获取当前登录会员资料
- 更新当前登录会员基础资料

### 收货地址相关

- 查询收货地址列表
- 查询默认收货地址
- 根据地址 ID 查询详情
- 新增收货地址
- 更新收货地址
- 删除收货地址
- 设置默认收货地址

## 当前技术实现

- 当前用户读取方式:
  - 通过网关透传请求头
  - 服务侧通过 `MobileSecurityUtils` 从安全上下文读取 `user_id`
- 登录态存储:
  - `MobileTokenService` 生成 JWT
  - Redis 中使用与网关兼容的 token key 结构
- 持久化表:
  - 会员主表: ``user``
  - 收货地址表: `user_address`

## 当前关键文件

- 启动入口: `ruoyi-user/src/main/java/com/ruoyi/user/UserApplication.java`
- 控制器: `ruoyi-user/src/main/java/com/ruoyi/user/controller/MobileUserController.java`
- 登录服务: `ruoyi-user/src/main/java/com/ruoyi/user/service/impl/MobileLoginServiceImpl.java`
- 资料服务: `ruoyi-user/src/main/java/com/ruoyi/user/service/impl/MobileUserServiceImpl.java`
- 地址服务: `ruoyi-user/src/main/java/com/ruoyi/user/service/impl/UserAddressServiceImpl.java`
- 会员映射: `ruoyi-user/src/main/resources/mapper/user/UserMapper.xml`
- 地址映射: `ruoyi-user/src/main/resources/mapper/user/UserAddressMapper.xml`

## 运行依赖

- Nacos 中需要存在 `ruoyi-user-dev.yml`
- 网关需要配置 `ruoyi-user` 路由
- 网关白名单需要放行会员登录、注册、验证码相关接口

## 后续待补

- 收藏功能
- 购物车功能
- 面向订单服务的内部查询接口
- 更完整的会员内部 Feign API 契约
