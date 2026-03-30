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
修改 `src/main/resources/application.yml` 中的数据库连接信息：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/stack_db?createDatabaseIfNotExist=true
    username: root
    password: your_password
```

### 3. 启动应用
```bash
mvn clean spring-boot:run
```

## 🔐 初始账号
*   **用户名**：`admin`
*   **密码**：`admin123`
*   **安全策略**：前端 SHA-256 加密 -> 后端 BCrypt 二次哈希存储。

## 📝 开发规范
*   所有接口必须以 `/api` 开头。
*   统一返回 `Result<T>` 格式。
*   禁止手动修改数据库，所有变更必须通过 `src/main/resources/db/migration` 下的 Flyway 脚本实现。
*   敏感字段（如手机号）使用 AES-256-GCM 加密存储。
