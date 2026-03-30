<template>
  <div class="home-container">
    <el-container>
      <el-header>
        <div class="header-content">
          <h1>2026 全栈 Demo 后台</h1>
          <el-button type="danger" @click="handleLogout">退出登录</el-button>
        </div>
      </el-header>
      <el-main v-loading="loading">
        <el-card>
          <template #header>
            <h3>用户信息 (AES-256-GCM 解密展示)</h3>
          </template>
          <el-descriptions :column="1" border>
            <el-descriptions-item label="用户名">{{ userInfo.username }}</el-descriptions-item>
            <el-descriptions-item label="手机号">{{ userInfo.phone }}</el-descriptions-item>
            <el-descriptions-item label="登录次数">
              <el-tag type="success">{{ userInfo.loginCount }} 次</el-tag>
            </el-descriptions-item>
          </el-descriptions>
        </el-card>
      </el-main>
    </el-container>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { getInfo, logout } from '../api/auth';

const router = useRouter();
const loading = ref(false);
const userInfo = ref({
  username: '',
  phone: '',
  loginCount: 0
});

const fetchUserInfo = async () => {
  loading.value = true;
  try {
    const res: any = await getInfo();
    if (res.code === 200) {
      userInfo.value = res.data;
    }
  } catch (error) {
    console.error(error);
  } finally {
    loading.value = false;
  }
};

const handleLogout = async () => {
  try {
    await logout();
    localStorage.removeItem('token');
    ElMessage.success('已退出登录');
    router.push('/login');
  } catch (error) {
    console.error(error);
  }
};

onMounted(() => {
  fetchUserInfo();
});
</script>

<style scoped>
.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #eee;
  padding-bottom: 10px;
}
.home-container {
  padding: 20px;
}
</style>
