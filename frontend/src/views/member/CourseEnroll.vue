<template>
  <div>
    <div class="page-card" style="margin-bottom: 16px">
      <div class="toolbar"><h2>可报名课程</h2></div>
      <el-table :data="courses" stripe border>
        <el-table-column prop="courseName" label="课程" />
        <el-table-column prop="coachName" label="教练" width="100" />
        <el-table-column prop="courseTime" label="时间" width="180" />
        <el-table-column prop="courseLocation" label="地点" />
        <el-table-column label="名额" width="100">
          <template #default="{ row }">{{ row.enrolledCount }}/{{ row.maxCapacity }}</template>
        </el-table-column>
        <el-table-column prop="coursePrice" label="价格" width="90" />
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button type="primary" size="small" :disabled="row.courseStatus !== '开放'" @click="handleEnroll(row.courseId)">
              报名
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <div class="page-card">
      <div class="toolbar"><h2>我的报名</h2></div>
      <el-table :data="myOrders" stripe border>
        <el-table-column prop="orderId" label="订单号" width="90" />
        <el-table-column prop="courseName" label="课程" />
        <el-table-column prop="enrollTime" label="报名时间" width="170" />
        <el-table-column prop="orderStatus" label="状态" width="100" />
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button v-if="row.orderStatus === '已报名'" link type="danger" @click="handleCancel(row.orderId)">取消</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { cancelEnrollment, enrollCourse, getCourses, getMyEnrollments } from '@/api'

const courses = ref<Record<string, unknown>[]>([])
const myOrders = ref<Record<string, unknown>[]>([])

async function loadData() {
  const [courseRes, orderRes] = await Promise.all([getCourses(), getMyEnrollments()])
  courses.value = courseRes.data.courseList || []
  myOrders.value = orderRes.data.enrollmentList || []
}

async function handleEnroll(courseId: number) {
  try {
    const { data } = await enrollCourse(courseId)
    if (data.success) {
      ElMessage.success('报名成功')
      loadData()
    } else {
      ElMessage.error(data.message || '报名失败')
    }
  } catch {
    /* handled by interceptor */
  }
}

async function handleCancel(orderId: number) {
  await ElMessageBox.confirm('确定取消报名吗？', '提示', { type: 'warning' })
  await cancelEnrollment(orderId)
  ElMessage.success('已取消')
  loadData()
}

onMounted(loadData)
</script>
