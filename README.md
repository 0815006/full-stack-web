# 2026 全栈稳健版项目 (Java 21 + Vue 3)

这是一个基于 **Java 21 (虚拟线程)** 和 **Vue 3 (Vite 6)** 构建的高性能全栈项目。项目采用模块化设计，集成了现代化的 DevOps 流程和安全规范。

---

## 📂 项目结构

*   [`java-stack-server/`](./java-stack-server): **后端服务** (Spring Boot 3.5+, Maven, Java 21)
    *   🚀 **高性能**：开启虚拟线程 (`spring.threads.virtual.enabled: true`)。
    *   🔐 **安全**：Sa-Token 权限管理，BCrypt 密码哈希，AES-256 敏感数据加密。
    *   📦 **稳健**：Flyway 数据库版本管理，MyBatis Plus 3.5.x。
    *   🛠️ **DevOps**：Docker 分层构建 (Layered Jar)，Git Commit ID 溯源。
*   [`web-stack-vue/`](./web-stack-vue): **前端应用** (Vue 3.5+, Vite 6, TypeScript, Element Plus)
    *   ⚡ **极速**：Vite 6 构建，`<script setup>` + TS 语法。
    *   🛡️ **安全**：前端 SHA-256 预加密，Axios 统一拦截器。
*   [`docker-compose.yml`](./docker-compose.yml): **一键部署** (MySQL 8.4, Redis 7.2, Nginx)。

---

## 🚀 部署方案 (Docker Compose)

本项目采用 **Docker Compose** 实现一键全栈部署，包含 MySQL 8.4、Redis 7.2、后端服务和前端 Nginx。

### 1. 环境准备
*   **Docker**: 24.0+
*   **Docker Compose**: 2.20+
*   **内存**: 建议 4GB+ (Java 21 虚拟线程对内存友好，但 MySQL/Redis 需要一定开销)

### 2. 部署步骤
在项目根目录下执行以下命令：

```bash
# 1. 构建并启动所有容器 (后台运行)
docker-compose up -d --build

# 2. 查看启动日志 (确认后端 Started)
docker-compose logs -f app

# 3. 检查容器状态
docker-compose ps
```

### 3. 访问入口
*   **前端应用**: [http://localhost](http://localhost) (Nginx 转发)
*   **后端 API**: [http://localhost:8080/api](http://localhost:8080/api)
*   **数据库**: `localhost:3306` (用户: `root`, 密码: `root`)
*   **Redis**: `localhost:6379`

### 4. 运维与维护
*   **更新代码**: `git pull` -> `docker-compose up -d --build app` (利用分层构建，仅需几秒)
*   **数据库迁移**: 启动时 Flyway 会自动同步 `db/migration` 下的脚本。
*   **停止服务**: `docker-compose down` (保留数据)
*   **彻底清理**: `docker-compose down -v` (删除所有数据卷，**慎用**)

---

## 🛠️ 后端核心特性 (2026 稳健版)

本项目集成了多项现代 Java 开发的先进技术，旨在提升性能、部署效率和系统稳健性。

*   **Java 21 虚拟线程**：开启高性能并发处理。
*   **Docker 分层构建**：实现秒级镜像构建与推送。
*   **Git 版本溯源**：打包自动生成 Commit ID，方便版本追踪。
*   **Flyway 数据库管理**：严谨的数据库版本控制与自动同步。
*   **安全加密流**：前后端协同的 SHA-256 + BCrypt 加密体系。

👉 **[点击查看：核心“黑科技”详细使用指南](./docs/ADVANCED_FEATURES.md)**

---

## 🔐 初始账号
*   **用户名**：`admin`
*   **密码**：`admin123`

## 📝 技术规范
本项目严格遵守 [`.roo/rules/rules.md`](./.roo/rules/rules.md) 中的编码规范。
