# Java Stack Server (2026 全栈稳健版)

这是一个基于 **Java 21** 和 **Spring Boot 3.4** 构建的高性能后端服务。

## 🚀 技术栈

*   **核心框架**：Spring Boot 3.4.x
*   **并发模型**：Java 21 虚拟线程 (Virtual Threads)
*   **权限认证**：Sa-Token (JWT 模式)
*   **持久层**：MyBatis Plus 3.5.x
*   **数据库**：MySQL 8.4
*   **缓存**：Redis 7.2
*   **版本管理**：Flyway (数据库迁移)
*   **代码简化**：Lombok

## 📂 目录结构 (大型项目规范)

```text
src/main/java/com/stack
├── config          # 全局配置 (Sa-Token, MyBatis Plus 等)
├── exception       # 全局异常处理
├── controller      # 接口层 (统一 /api 前缀)
├── service         # 业务逻辑层
├── mapper          # 持久层接口
├── entity          # 数据库实体类
└── common          # 公共组件
    ├── result      # 统一响应体 Result
    └── utils       # 工具类 (加密、安全等)
```

## 🛠️ 快速开始

### 1. 环境准备
*   JDK 21+
*   Maven 3.9+
*   MySQL 8.4+
*   Redis 7.2+

### 2. 数据库配置
修改 `src/main/resources/application.yml` 中的数据库连接信息。

### 3. 常用 Maven 命令
*   **启动应用**：`mvn clean spring-boot:run`
*   **数据库修复**：`mvn flyway:repair` (当 SQL 校验和不匹配时使用)
*   **查看数据库状态**：`mvn flyway:info`
*   **构建分层 JAR**：`mvn clean package` (生成支持 Docker 分层构建的 JAR)

## 📊 监控与运维 (Spring Boot Actuator)

本项目集成了 Actuator 监控组件，可实时查看应用健康状态和性能指标。

### 1. 核心端点
*   **健康检查**：[http://localhost:8080/actuator/health](http://localhost:8080/actuator/health)
    *   可查看数据库、Redis、磁盘空间等健康状态。
*   **版本信息**：[http://localhost:8080/actuator/info](http://localhost:8080/actuator/info)
    *   已集成 Git Commit ID，可直接看到当前运行的代码版本。
*   **性能指标**：[http://localhost:8080/actuator/metrics](http://localhost:8080/actuator/metrics)
    *   可查看内存、CPU、虚拟线程等详细指标。

### 2. 虚拟线程监控
建议通过 Actuator 监控虚拟线程的状态，确保在高并发场景下系统的稳健性。

##  容器化与部署 (2026 稳健版)

### 1. Docker 分层构建
本项目 `Dockerfile` 采用了三阶段构建，利用 `layertools` 提取 JAR 分层。
*   **优势**：业务代码变动时，镜像构建仅需几秒。
*   **启动方式**：使用 `JarLauncher` 引导，确保分层加载效率。

### 2. 版本溯源
打包后会自动生成 `target/classes/git.properties`，包含：
*   `git.commit.id.abbrev`: 提交 ID 缩写
*   `git.branch`: 当前分支
*   `git.commit.time`: 提交时间

## 🔐 初始账号
*   **用户名**：`admin`
*   **密码**：`admin123`
*   **安全策略**：前端 SHA-256 加密 -> 后端 BCrypt 二次哈希存储。

## 📝 开发规范
*   所有接口必须以 `/api` 开头。
*   统一返回 `Result<T>` 格式。
*   禁止手动修改数据库，所有变更必须通过 `src/main/resources/db/migration` 下的 Flyway 脚本实现。
*   敏感字段（如手机号）使用 AES-256-GCM 加密存储。
