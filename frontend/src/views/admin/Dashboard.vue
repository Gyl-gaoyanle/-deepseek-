<template>
  <div class="page-card">
    <h2>数据概览</h2>
    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="6" v-for="item in cards" :key="item.label">
        <el-card shadow="hover">
          <div class="stat-value">{{ item.value }}</div>
          <div class="stat-label">{{ item.label }}</div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { getAdminMain } from '@/api'

const cards = ref([
  { label: '会员总数', value: 0 },
  { label: '员工总数', value: 0 },
  { label: '器材总数', value: 0 },
  { label: '课程总数', value: 0 },
])

onMounted(async () => {
  const { data } = await getAdminMain()
  cards.value = [
    { label: '会员总数', value: data.memberTotal ?? 0 },
    { label: '员工总数', value: data.employeeTotal ?? 0 },
    { label: '器材总数', value: data.equipmentTotal ?? 0 },
    { label: '课程总数', value: data.courseTotal ?? 0 },
  ]
})
</script>

<style scoped>
.stat-value { font-size: 32px; font-weight: bold; color: #1d3557; }
.stat-label { margin-top: 8px; color: #666; }
</style>
