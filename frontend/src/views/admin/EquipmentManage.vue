<template>
  <div class="page-card">
    <div class="toolbar">
      <h2>器材管理</h2>
      <el-button type="primary" @click="openDialog()">新增器材</el-button>
    </div>
    <el-table :data="list" stripe border>
      <el-table-column prop="equipmentId" label="编号" width="80" />
      <el-table-column prop="equipmentName" label="名称" />
      <el-table-column prop="equipmentLocation" label="位置" />
      <el-table-column prop="equipmentStatus" label="状态" width="100" />
      <el-table-column prop="equipmentMessage" label="备注" show-overflow-tooltip />
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openDialog(row)">编辑</el-button>
          <el-button link type="danger" @click="handleDelete(row.equipmentId)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="visible" :title="form.equipmentId ? '编辑器材' : '新增器材'" width="520px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="名称"><el-input v-model="form.equipmentName" /></el-form-item>
        <el-form-item label="位置"><el-input v-model="form.equipmentLocation" /></el-form-item>
        <el-form-item label="状态">
          <el-select v-model="form.equipmentStatus">
            <el-option label="正常" value="正常" /><el-option label="维修中" value="维修中" /><el-option label="停用" value="停用" />
          </el-select>
        </el-form-item>
        <el-form-item label="备注"><el-input v-model="form.equipmentMessage" type="textarea" /></el-form-item>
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
import { addEquipment, deleteEquipment, getEquipments, updateEquipment } from '@/api'

interface EquipmentRow {
  equipmentId?: number
  equipmentName: string
  equipmentLocation: string
  equipmentStatus: string
  equipmentMessage: string
}

const list = ref<EquipmentRow[]>([])
const visible = ref(false)
const form = reactive<EquipmentRow>({
  equipmentName: '', equipmentLocation: '', equipmentStatus: '正常', equipmentMessage: '',
})

async function loadData() {
  const { data } = await getEquipments()
  list.value = data.equipmentList || []
}

function openDialog(row?: EquipmentRow) {
  if (row) Object.assign(form, row)
  else Object.assign(form, { equipmentId: undefined, equipmentName: '', equipmentLocation: '', equipmentStatus: '正常', equipmentMessage: '' })
  visible.value = true
}

async function handleSave() {
  if (form.equipmentId) await updateEquipment({ ...form })
  else await addEquipment({ ...form })
  ElMessage.success('保存成功')
  visible.value = false
  loadData()
}

async function handleDelete(equipmentId: number) {
  await ElMessageBox.confirm('确定删除该器材吗？', '提示', { type: 'warning' })
  await deleteEquipment(equipmentId)
  ElMessage.success('删除成功')
  loadData()
}

onMounted(loadData)
</script>
