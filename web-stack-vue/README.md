# Web Stack Vue (2026 全栈稳健版)

这是一个基于 **Vue 3.5** 和 **Vite 6** 构建的现代化前端应用。

## 🚀 技术栈

*   **核心框架**：Vue 3.5+ (Composition API + `<script setup>`)
*   **构建工具**：Vite 6
*   **编程语言**：TypeScript
*   **UI 组件库**：Element Plus
*   **网络请求**：Axios
*   **路由管理**：Vue Router
*   **加密工具**：CryptoJS (SHA-256)

## 📂 目录结构

```text
src
├── api             # 集中化接口管理
├── assets          # 静态资源 (图片、图标)
├── components      # 公用组件
├── router          # 路由配置
├── utils           # 工具类 (Axios 封装、加密等)
├── views           # 页面视图
└── App.vue         # 根组件
```

## 🛠️ 快速开始

### 1. 安装依赖
```bash
npm install
```

### 2. 启动开发服务器
```bash
npm run dev
```

### 3. 构建生产版本
```bash
npm run build
```

## 🔐 安全与规范

*   **前端加密**：登录时对 `password + username` 进行 **SHA-256** 处理，确保明文密码不离开浏览器。
*   **API 管理**：所有接口请求必须定义在 `src/api/` 目录下，禁止在页面中直接调用 `axios`。
*   **响应处理**：统一识别后端 `Result` 结构，自动处理 `code !== 200` 的错误提示。
*   **加载反馈**：关键请求必须配合 `v-loading` 指令提供用户反馈。

## 🌐 代理配置
开发环境下，所有 `/api` 请求将通过 Vite 代理转发至后端服务（默认 `http://localhost:8080`）。配置详见 `vite.config.ts`。
