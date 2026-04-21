# 开发环境

## 本地基础依赖

- JDK 17
- Maven
- Node.js 与 npm
- MySQL
- Redis
- Nacos

## 项目结构

- 后端根目录: 当前仓库根目录
- 前端目录: `ruoyi-ui`
- SQL 目录: `sql`
- Obsidian Vault: `ry-cloud-mall`

## 启动建议

1. 先准备 MySQL、Redis、Nacos
2. 导入 `sql/` 下所需脚本
3. 启动网关、认证和目标业务模块
4. 启动前端 `ruoyi-ui`
