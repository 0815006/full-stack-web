# 2026 全栈稳健版项目 (Java 21 + Vue 3)

这是一个基于现代技术栈构建的全栈项目，包含后端服务、前端应用以及完整的容器化部署方案。

## 📂 项目结构

*   [`java-stack-server/`](./java-stack-server): 基于 Spring Boot 3.4 和 Java 21 的后端服务。
*   [`web-stack-vue/`](./web-stack-vue): 基于 Vue 3.5 和 Vite 6 的前端应用。
*   [`docker-compose.yml`](./docker-compose.yml): 全栈环境一键部署配置。

---

## 🚀 快速部署 (Docker)

这是最推荐的运行方式，会自动安装并配置 MySQL、Redis、后端和前端。

### 1. 启动环境
在项目根目录下执行：
```bash
docker-compose up -d --build
```

### 2. 访问地址
*   **前端页面**：[http://localhost](http://localhost)
*   **后端接口**：[http://localhost:8080](http://localhost:8080)
*   **MySQL**：`localhost:3306` (用户: `root`, 密码: `root`)
*   **Redis**：`localhost:6379`

### 3. 常用命令
*   **停止并清理**：`docker-compose down -v`
*   **查看日志**：`docker-compose logs -f`

---

## 🛠️ 本地开发

如果你想在本地 IDE 中进行开发，请参考各子目录下的 README：

*   [后端开发指南](./java-stack-server/README.md)
*   [前端开发指南](./web-stack-vue/README.md)

## 🔐 初始账号
*   **用户名**：`admin`
*   **密码**：`admin123`

## 📝 技术规范
本项目严格遵守 [`.roo/rules/rules.md`](./java-stack-server/.roo/rules/rules.md) 中的编码规范。
