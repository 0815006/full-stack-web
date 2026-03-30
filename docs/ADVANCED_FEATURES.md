# 2026 稳健版架构：核心“黑科技”使用指南

本项目集成了多项现代 Java 开发的先进技术，旨在提升性能、部署效率和系统稳健性。以下是这些特性的详细操作步骤。

---

## 1. Java 21 虚拟线程 (Virtual Threads) 🚀

### 验证是否生效
在 Controller 或 Service 中打印当前线程名：
```java
log.info("当前处理线程: {}", Thread.currentThread());
```
**预期输出**：包含 `VirtualThread` 字样，例如 `VirtualThread[#45,tomcat-handler-0]/runnable@ForkJoinPool-1-worker-1`。

### 最佳实践操作
*   **替换 Lock**：如果你的代码中有 `synchronized` 块且包含 I/O 操作，请替换为 `ReentrantLock`：
    ```java
    private final ReentrantLock lock = new ReentrantLock();
    public void doSomething() {
        lock.lock();
        try {
            // 执行 I/O 操作
        } finally {
            lock.unlock();
        }
    }
    ```

---

## 2. Docker 极速分层构建 (Layered Jar) 📦

### 操作步骤
1.  **本地构建分层 JAR**：
    ```bash
    cd java-stack-server
    mvn clean package -DskipTests
    ```
2.  **验证分层结构**：
    ```bash
    java -Djarmode=layertools -jar target/java-stack-server-0.0.1-SNAPSHOT.jar list
    ```
3.  **构建 Docker 镜像**：
    ```bash
    docker build -t java-stack-server:v1 .
    ```
4.  **验证缓存效果**：修改一行业务代码，再次运行上述 `docker build`，你会发现 `dependencies` 层会被直接跳过（Using cache），构建仅需 1-3 秒。

---

## 3. Git 版本溯源 (Git Commit ID) 🛡️

### 操作步骤
1.  **生成属性文件**：运行 `mvn package` 后，查看 `target/classes/git.properties`。
2.  **在代码中获取版本号**：
    ```java
    @Value("${git.commit.id.abbrev}")
    private String commitId;

    @GetMapping("/version")
    public Result<String> getVersion() {
        return Result.success(commitId);
    }
    ```
3.  **通过 Actuator 查看**：访问 `http://localhost:8080/actuator/info`。

---

## 4. Spring Boot Actuator 实时监控 📊

### 核心功能
用于监控应用的健康状态、指标、环境信息等。

### 操作步骤
*   **健康检查**：访问 `http://localhost:8080/actuator/health`。
    *   已配置 `show-details: always`，可查看数据库、Redis 的连接状态。
*   **版本信息**：访问 `http://localhost:8080/actuator/info`。
    *   已集成 Git Commit ID，可直接看到当前运行的代码版本。
*   **性能指标**：访问 `http://localhost:8080/actuator/metrics`。
    *   可查看内存、CPU、线程池等详细指标。

---

## 5. Flyway 数据库版本管理 运维操作 🔐

### 常用操作命令
在 `java-stack-server` 目录下执行：

*   **查看当前版本状态**：
    ```bash
    mvn flyway:info
    ```
*   **修复校验和错误**（当你修改了已提交的 SQL 文件时）：
    ```bash
    mvn flyway:repair
    ```
*   **手动执行迁移**：
    ```bash
    mvn flyway:migrate
    ```

---

## 6. 安全加密流 (Security Flow) 🔐

### 敏感数据加密操作 (AES-256-GCM)
在 Service 中使用 `SecurityUtils`（已内置）进行加解密：

```java
// 1. 加密存储
String encryptedPhone = SecurityUtils.encrypt(user.getPhone());
user.setPhone(encryptedPhone);
userMapper.insert(user);

// 2. 解密读取
String rawPhone = SecurityUtils.decrypt(user.getPhone());
log.info("解密后的手机号: {}", rawPhone);
```

### 前端密码预处理
在 `web-stack-vue/src/utils/crypto.ts` 中已封装：
```typescript
// 登录时的处理逻辑
const encryptedPassword = sha256(password + username);
// 发送 encryptedPassword 给后端
```

---

## 7. 性能监控建议
*   **监控虚拟线程**：建议配合 **Spring Boot Actuator** 使用，可以实时监控虚拟线程的状态和系统健康度。
*   **可视化工具**：使用 `jvisualvm` 或 `jconsole` 连接应用，观察线程数。虚拟线程在高并发下可能会达到数千个，但内存占用极低。
