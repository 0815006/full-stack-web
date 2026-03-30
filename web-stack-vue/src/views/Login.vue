<template>
  <div class="login-container">
    <el-card class="login-card">
      <template #header>
        <h2>2026 全栈 Demo 登录</h2>
      </template>
      <el-form :model="loginForm" label-width="80px">
        <el-form-item label="用户名">
          <el-input v-model="loginForm.username" placeholder="admin" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="loginForm.password" type="password" placeholder="admin123" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleLogin" :loading="loading" style="width: 100%">登录</el-button>
        </el-form-item>
      </el-form>
      <div class="security-info">
        <p><el-icon><Lock /></el-icon> 安全策略：前端 SHA-256 + 后端 BCrypt</p>
      </div>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { Lock } from '@element-plus/icons-vue';
import { login } from '../api/auth';
import { encryptPassword } from '../utils/crypto';

const router = useRouter();
const loading = ref(false);

const loginForm = reactive({
  username: '',
  password: ''
});

const handleLogin = async () => {
  if (!loginForm.username || !loginForm.password) {
    return ElMessage.warning('请输入用户名和密码');
  }

  loading.value = true;
  try {
    // 前端 SHA-256 加密：password + username
    const hashedPassword = encryptPassword(loginForm.password, loginForm.username);
    
    const res: any = await login({
      username: loginForm.username,
      password: hashedPassword
    });

    if (res.code === 200) {
      localStorage.setItem('token', res.data.token);
      ElMessage.success('登录成功');
      router.push('/');
    }
  } catch (error) {
    console.error(error);
  } finally {
    loading.value = false;
  }
};
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background-color: #f5f7fa;
}
.login-card {
  width: 400px;
}
.security-info {
  margin-top: 20px;
  font-size: 12px;
  color: #909399;
  text-align: center;
}
</style>
