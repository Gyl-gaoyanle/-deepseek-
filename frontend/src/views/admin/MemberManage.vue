<template>
  <div class="page-card">
    <div class="toolbar">
      <h2>会员管理</h2>
      <el-button type="primary" @click="openDialog()">新增会员</el-button>
    </div>
    <el-table :data="list" stripe border>
      <el-table-column prop="memberAccount" label="账号" width="120" />
      <el-table-column prop="memberName" label="姓名" />
      <el-table-column prop="memberGender" label="性别" width="80" />
      <el-table-column prop="memberAge" label="年龄" width="80" />
      <el-table-column prop="memberPhone" label="手机号" width="130" />
      <el-table-column prop="cardClass" label="卡类型" width="100">
        <template #default="{ row }">{{ cardClassLabel(row.cardClass) }}</template>
      </el-table-column>
      <el-table-column prop="cardNextClass" label="剩余次数" width="100" />
      <el-table-column label="操作" width="160" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openDialog(row)">编辑</el-button>
          <el-button link type="danger" @click="handleDelete(row.memberAccount)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="visible" :title="form.memberAccount ? '编辑会员' : '新增会员'" width="520px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="姓名"><el-input v-model="form.memberName" /></el-form-item>
        <el-form-item label="性别">
          <el-select v-model="form.memberGender"><el-option label="男" value="男" /><el-option label="女" value="女" /></el-select>
        </el-form-item>
        <el-form-item label="年龄"><el-input-number v-model="form.memberAge" :min="1" /></el-form-item>
        <el-form-item label="身高(cm)"><el-input-number v-model="form.memberHeight" :min="1" /></el-form-item>
        <el-form-item label="体重(kg)"><el-input-number v-model="form.memberWeight" :min="1" /></el-form-item>
        <el-form-item label="手机号"><el-input v-model.number="form.memberPhone" /></el-form-item>
        <el-form-item label="卡类型">
          <el-select v-model="form.cardClass">
            <el-option label="次卡" :value="1" /><el-option label="月卡" :value="2" /><el-option label="季卡" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="剩余次数"><el-input-number v-model="form.cardNextClass" :min="0" /></el-form-item>
        <el-form-item v-if="!form.memberAccount" label="初始密码"><el-input v-model="form.memberPassword" /></el-form-item>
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
import { addMember, deleteMember, getMembers, updateMember } from '@/api'

interface MemberRow {
  memberAccount?: number
  memberPassword?: string
  memberName: string
  memberGender: string
  memberAge: number
  memberHeight: number
  memberWeight: number
  memberPhone: number
  cardClass: number
  cardNextClass: number
}

const list = ref<MemberRow[]>([])
const visible = ref(false)
const form = reactive<MemberRow>({
  memberName: '', memberGender: '男', memberAge: 25, memberHeight: 170,
  memberWeight: 65, memberPhone: 0, cardClass: 1, cardNextClass: 30, memberPassword: '123456',
})

function cardClassLabel(v: number) {
  return ({ 1: '次卡', 2: '月卡', 3: '季卡' } as Record<number, string>)[v] || v
}

async function loadData() {
  const { data } = await getMembers()
  list.value = data.memberList || []
}

function openDialog(row?: MemberRow) {
  if (row) Object.assign(form, { ...row, memberPassword: undefined })
  else Object.assign(form, {
    memberAccount: undefined, memberName: '', memberGender: '男', memberAge: 25,
    memberHeight: 170, memberWeight: 65, memberPhone: 0, cardClass: 1, cardNextClass: 30, memberPassword: '123456',
  })
  visible.value = true
}

async function handleSave() {
  if (form.memberAccount) await updateMember({ ...form })
  else await addMember({ ...form })
  ElMessage.success('保存成功')
  visible.value = false
  loadData()
}

async function handleDelete(memberAccount: number) {
  await ElMessageBox.confirm('确定删除该会员吗？', '提示', { type: 'warning' })
  await deleteMember(memberAccount)
  ElMessage.success('删除成功')
  loadData()
}

onMounted(loadData)
</script>
