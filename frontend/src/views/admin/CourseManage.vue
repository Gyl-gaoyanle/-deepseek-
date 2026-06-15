<template>
  <div class="page-card">
    <div class="toolbar">
      <h2>课程管理</h2>
      <el-button type="primary" @click="openDialog()">新增课程</el-button>
    </div>
    <el-table :data="list" stripe border>
      <el-table-column prop="courseId" label="编号" width="80" />
      <el-table-column prop="courseName" label="课程名称" />
      <el-table-column prop="coachName" label="教练" width="100" />
      <el-table-column prop="courseTime" label="时间" width="180" />
      <el-table-column prop="courseLocation" label="地点" />
      <el-table-column label="报名/上限" width="100">
        <template #default="{ row }">{{ row.enrolledCount }}/{{ row.maxCapacity }}</template>
      </el-table-column>
      <el-table-column prop="coursePrice" label="价格" width="90" />
      <el-table-column prop="courseStatus" label="状态" width="90" />
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openDialog(row)">编辑</el-button>
          <el-button link type="danger" @click="handleDelete(row.courseId)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="visible" :title="form.courseId ? '编辑课程' : '新增课程'" width="560px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="课程名称"><el-input v-model="form.courseName" /></el-form-item>
        <el-form-item label="教练"><el-input v-model="form.coachName" /></el-form-item>
        <el-form-item label="上课时间"><el-input v-model="form.courseTime" /></el-form-item>
        <el-form-item label="地点"><el-input v-model="form.courseLocation" /></el-form-item>
        <el-form-item label="最大人数"><el-input-number v-model="form.maxCapacity" :min="1" /></el-form-item>
        <el-form-item label="价格"><el-input-number v-model="form.coursePrice" :min="0" :precision="2" /></el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.courseStatus"><el-option label="开放" value="开放" /><el-option label="关闭" value="关闭" /></el-select>
        </el-form-item>
        <el-form-item label="备注"><el-input v-model="form.courseMessage" type="textarea" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="visible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { addCourse, deleteCourse, getCourses, updateCourse } from '@/api'

interface CourseRow {
  courseId?: number
  courseName: string
  coachName: string
  courseTime: string
  courseLocation: string
  maxCapacity: number
  enrolledCount?: number
  coursePrice: number
  courseStatus: string
  courseMessage: string
}

const list = ref<CourseRow[]>([])
const visible = ref(false)
const form = reactive<CourseRow>({
  courseName: '', coachName: '', courseTime: '', courseLocation: '',
  maxCapacity: 30, coursePrice: 99, courseStatus: '开放', courseMessage: '',
})

async function loadData() {
  const { data } = await getCourses()
  list.value = data.courseList || []
}

function openDialog(row?: CourseRow) {
  if (row) Object.assign(form, row)
  else Object.assign(form, {
    courseId: undefined, courseName: '', coachName: '', courseTime: '', courseLocation: '',
    maxCapacity: 30, coursePrice: 99, courseStatus: '开放', courseMessage: '',
  })
  visible.value = true
}

async function handleSave() {
  if (form.courseId) await updateCourse({ ...form })
  else await addCourse({ ...form })
  ElMessage.success('保存成功')
  visible.value = false
  loadData()
}

async function handleDelete(courseId: number) {
  await ElMessageBox.confirm('确定删除该课程吗？', '提示', { type: 'warning' })
  await deleteCourse(courseId)
  ElMessage.success('删除成功')
  loadData()
}

onMounted(loadData)
</script>
