<template>
  <div class="page-card">
    <div class="toolbar"><h2>报名订单</h2></div>
    <el-table :data="list" stripe border>
      <el-table-column prop="orderId" label="订单号" width="90" />
      <el-table-column prop="memberAccount" label="会员账号" width="120" />
      <el-table-column prop="memberName" label="会员姓名" />
      <el-table-column prop="courseId" label="课程编号" width="100" />
      <el-table-column prop="courseName" label="课程名称" />
      <el-table-column prop="enrollTime" label="报名时间" width="170" />
      <el-table-column prop="orderStatus" label="状态" width="100" />
      <el-table-column label="操作" width="120" fixed="right">
        <template #default="{ row }">
          <el-button v-if="row.orderStatus === '已报名'" link type="danger" @click="handleCancel(row.orderId)">
            取消订单
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { cancelEnrollment, getEnrollments } from '@/api'

interface EnrollmentRow {
  orderId: number
  memberAccount: number
  memberName: string
  courseId: number
  courseName: string
  enrollTime: string
  orderStatus: string
}

const list = ref<EnrollmentRow[]>([])

async function loadData() {
  const { data } = await getEnrollments()
  list.value = data.enrollmentList || []
}

async function handleCancel(orderId: number) {
  await ElMessageBox.confirm('确定取消该报名订单吗？', '提示', { type: 'warning' })
  await cancelEnrollment(orderId)
  ElMessage.success('已取消')
  loadData()
}

onMounted(loadData)
</script>
