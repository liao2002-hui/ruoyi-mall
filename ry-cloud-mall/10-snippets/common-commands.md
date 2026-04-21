# 常用命令

```bash
# 后端全量构建
mvn clean install -DskipTests

# 启动认证中心
mvn -pl ruoyi-auth spring-boot:run

# 启动网关
mvn -pl ruoyi-gateway spring-boot:run

# 启动系统模块
mvn -pl ruoyi-modules/ruoyi-system spring-boot:run

# 前端开发
cd ruoyi-ui
npm install
npm run dev

# 前端打包
npm run build:prod
```
