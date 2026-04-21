# 数据模型

## 当前事实

- 数据初始化脚本位于 `sql/`
- 已发现脚本:
  - `sql/ry_20260402.sql`
  - `sql/ry_config_20260311.sql`
  - `sql/ry_seata_20210128.sql`
  - `sql/quartz.sql`

## 建模方式

- 数据表结构通过 SQL 脚本维护
- 未发现 Flyway 或 Liquibase 迁移体系
- MyBatis `mapper/**/*.xml` 是主要查询落点

## 后续建议

- 重要表关系单独补图到 `02-architecture/diagrams/`
- 把业务模块对应的数据表归档到 [[06-database/schema]]
