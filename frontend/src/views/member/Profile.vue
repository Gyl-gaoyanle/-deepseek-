<template>
  <div class="page-card">
    <h2>个人信息</h2>
    <el-form v-if="form.memberAccount" :model="form" label-width="100px" style="max-width: 520px; margin-top: 20px">
      <el-form-item label="账号"><el-input v-model="form.memberAccount" disabled /></el-form-item>
      <el-form-item label="姓名"><el-input v-model="form.memberName" /></el-form-item>
      <el-form-item label="性别">
        <el-select v-model="form.memberGender"><el-option label="男" value="男" /><el-option label="女" value="女" /></el-select>
      </el-form-item>
      <el-form-item label="年龄"><el-input-number v-model="form.memberAge" :min="1" /></el-form-item>
      <el-form-item label="身高(cm)"><el-input-number v-model="form.memberHeight" :min="1" /></el-form-item>
      <el-form-item label="体重(kg)"><el-input-number v-model="form.memberWeight" :min="1" /></el-form-item>
      <el-form-item label="手机号"><el-input v-model.number="form.memberPhone" /></el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSave">保存修改</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import { getMemberMain, updateProfile } from '@/api'

const form = reactive({
  memberAccount: 0,
  memberName: '',
  memberGender: '男',
  memberAge: 25,
  memberHeight: 170,
  memberWeight: 65,
  memberPhone: 0,
  cardClass: 1,
  cardNextClass: 0,
})

onMounted(async () => {
  const { data } = await getMemberMain()
  Object.assign(form, data.member)
})

async function handleSave() {
  await updateProfile({ ...form })
  ElMessage.success('个人信息已更新')
}
</script>
