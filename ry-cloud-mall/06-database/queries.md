# 查询与 Mapper

## 现状

- MyBatis Mapper XML 是主要查询定义位置
- 模块级查询分布在各服务自己的 `mapper/` 目录

## 维护建议

- 复杂 SQL 在变更后记录用途和风险
- 典型查询可同步到 [[10-snippets/common-commands]] 或单独新增 SQL 笔记
