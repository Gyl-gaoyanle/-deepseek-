<template>
  <div class="login-page">
    <div class="login-card">
      <h1>健身房管理系统</h1>
      <el-tabs v-model="activeTab">
        <el-tab-pane label="管理员登录" name="admin">
          <el-form :model="adminForm" @submit.prevent="handleAdminLogin">
            <el-form-item label="账号">
              <el-input v-model.number="adminForm.adminAccount" placeholder="如 1001" />
            </el-form-item>
            <el-form-item label="密码">
              <el-input v-model="adminForm.adminPassword" type="password" show-password />
            </el-form-item>
            <el-button type="primary" native-type="submit" :loading="loading" style="width: 100%">
              登录
            </el-button>
          </el-form>
        </el-tab-pane>
        <el-tab-pane label="会员登录" name="member">
          <el-form :model="memberForm" @submit.prevent="handleMemberLogin">
            <el-form-item label="账号">
              <el-input v-model.number="memberForm.memberAccount" placeholder="如 20010001" />
            </el-form-item>
            <el-form-item label="密码">
              <el-input v-model="memberForm.memberPassword" type="password" show-password />
            </el-form-item>
            <el-button type="success" native-type="submit" :loading="loading" style="width: 100%">
              登录
            </el-button>
          </el-form>
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { adminLogin, memberLogin } from '@/api'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const userStore = useUserStore()
const activeTab = ref('admin')
const loading = ref(false)

const adminForm = reactive({ adminAccount: 1001, adminPassword: '123456' })
const memberForm = reactive({ memberAccount: 20010001, memberPassword: '123456' })

async function handleAdminLogin() {
  loading.value = true
  try {
    const { data } = await adminLogin(adminForm.adminAccount, adminForm.adminPassword)
    if (data.success) {
      userStore.setUser('admin', '管理员')
      ElMessage.success('登录成功')
      router.push('/admin/dashboard')
    }
  } finally {
    loading.value = false
  }
}

async function handleMemberLogin() {
  loading.value = true
  try {
    const { data } = await memberLogin(memberForm.memberAccount, memberForm.memberPassword)
    if (data.success) {
      userStore.setUser('member', data.memberName || '会员')
      ElMessage.success('登录成功')
      router.push('/member/home')
    }
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #1d3557, #457b9d);
}

.login-card {
  width: 420px;
  background: #fff;
  border-radius: 12px;
  padding: 32px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.15);
}

.login-card h1 {
  text-align: center;
  margin: 0 0 24px;
  color: #1d3557;
  font-size: 24px;
}
</style>
