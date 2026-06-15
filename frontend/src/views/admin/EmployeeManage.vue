<template>
  <div class="page-card">
    <div class="toolbar">
      <h2>员工管理</h2>
      <el-button type="primary" @click="openDialog()">新增员工</el-button>
    </div>
    <el-table :data="list" stripe border>
      <el-table-column prop="employeeAccount" label="账号" width="120" />
      <el-table-column prop="employeeName" label="姓名" />
      <el-table-column prop="employeeGender" label="性别" width="80" />
      <el-table-column prop="employeeAge" label="年龄" width="80" />
      <el-table-column prop="staff" label="职位" />
      <el-table-column prop="entryTime" label="入职时间" width="120" />
      <el-table-column prop="employeeMessage" label="备注" show-overflow-tooltip />
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openDialog(row)">编辑</el-button>
          <el-button link type="danger" @click="handleDelete(row.employeeAccount)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="visible" :title="form.employeeAccount ? '编辑员工' : '新增员工'" width="520px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="姓名"><el-input v-model="form.employeeName" /></el-form-item>
        <el-form-item label="性别">
          <el-select v-model="form.employeeGender"><el-option label="男" value="男" /><el-option label="女" value="女" /></el-select>
        </el-form-item>
        <el-form-item label="年龄"><el-input-number v-model="form.employeeAge" :min="18" /></el-form-item>
        <el-form-item label="职位"><el-input v-model="form.staff" /></el-form-item>
        <el-form-item label="备注"><el-input v-model="form.employeeMessage" type="textarea" /></el-form-item>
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
import { addEmployee, deleteEmployee, getEmployees, updateEmployee } from '@/api'

interface EmployeeRow {
  employeeAccount?: number
  employeeName: string
  employeeGender: string
  employeeAge: number
  staff: string
  employeeMessage: string
}

const list = ref<EmployeeRow[]>([])
const visible = ref(false)
const form = reactive<EmployeeRow>({
  employeeName: '', employeeGender: '男', employeeAge: 25, staff: '', employeeMessage: '',
})

async function loadData() {
  const { data } = await getEmployees()
  list.value = data.employeeList || []
}

function openDialog(row?: EmployeeRow) {
  if (row) Object.assign(form, row)
  else Object.assign(form, { employeeAccount: undefined, employeeName: '', employeeGender: '男', employeeAge: 25, staff: '', employeeMessage: '' })
  visible.value = true
}

async function handleSave() {
  if (form.employeeAccount) await updateEmployee({ ...form })
  else await addEmployee({ ...form })
  ElMessage.success('保存成功')
  visible.value = false
  loadData()
}

async function handleDelete(employeeAccount: number) {
  await ElMessageBox.confirm('确定删除该员工吗？', '提示', { type: 'warning' })
  await deleteEmployee(employeeAccount)
  ElMessage.success('删除成功')
  loadData()
}

onMounted(loadData)
</script>
