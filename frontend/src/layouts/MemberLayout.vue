<template>
  <el-container class="layout">
    <el-aside width="220px" class="aside">
      <div class="logo">会员中心</div>
      <el-menu :default-active="route.path" router background-color="#2d6a4f" text-color="#fff" active-text-color="#95d5b2">
        <el-menu-item index="/member/home"><el-icon><HomeFilled /></el-icon>首页</el-menu-item>
        <el-menu-item index="/member/profile"><el-icon><User /></el-icon>个人信息</el-menu-item>
        <el-menu-item index="/member/course"><el-icon><Calendar /></el-icon>课程报名</el-menu-item>
        <el-menu-item index="/member/chat"><el-icon><ChatDotRound /></el-icon>AI 健身顾问</el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <span>你好，{{ userStore.displayName }}</span>
        <el-button type="danger" link @click="handleLogout">退出登录</el-button>
      </el-header>
      <el-main><router-view /></el-main>
    </el-container>
  </el-container>
</template>

<script setup lang="ts">
import { useRoute, useRouter } from 'vue-router'
import { logout } from '@/api'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

async function handleLogout() {
  await logout()
  userStore.clearUser()
  router.push('/login')
}
</script>

<style scoped>
.layout { min-height: 100vh; }
.aside { background: #2d6a4f; }
.logo {
  color: #fff;
  font-size: 18px;
  font-weight: bold;
  padding: 20px;
  text-align: center;
  border-bottom: 1px solid rgba(255,255,255,0.1);
}
.header {
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  box-shadow: 0 1px 4px rgba(0,0,0,0.08);
}
</style>
