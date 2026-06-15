<template>
  <el-container class="layout">
    <el-aside width="220px" class="aside">
      <div class="logo">健身房管理</div>
      <el-menu :default-active="route.path" router background-color="#1d3557" text-color="#fff" active-text-color="#ffd166">
        <el-menu-item index="/admin/dashboard"><el-icon><DataAnalysis /></el-icon>数据概览</el-menu-item>
        <el-menu-item index="/admin/member"><el-icon><User /></el-icon>会员管理</el-menu-item>
        <el-menu-item index="/admin/employee"><el-icon><Avatar /></el-icon>员工管理</el-menu-item>
        <el-menu-item index="/admin/equipment"><el-icon><Box /></el-icon>器材管理</el-menu-item>
        <el-menu-item index="/admin/course"><el-icon><Calendar /></el-icon>课程管理</el-menu-item>
        <el-menu-item index="/admin/enrollment"><el-icon><Tickets /></el-icon>报名订单</el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <span>欢迎，{{ userStore.displayName }}</span>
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
.aside { background: #1d3557; }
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
