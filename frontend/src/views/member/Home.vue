<template>
  <div class="page-card">
    <h2>会员首页</h2>
    <el-descriptions v-if="member" :column="2" border style="margin-top: 20px">
      <el-descriptions-item label="账号">{{ member.memberAccount }}</el-descriptions-item>
      <el-descriptions-item label="姓名">{{ member.memberName }}</el-descriptions-item>
      <el-descriptions-item label="性别">{{ member.memberGender }}</el-descriptions-item>
      <el-descriptions-item label="年龄">{{ member.memberAge }}</el-descriptions-item>
      <el-descriptions-item label="身高">{{ member.memberHeight }} cm</el-descriptions-item>
      <el-descriptions-item label="体重">{{ member.memberWeight }} kg</el-descriptions-item>
      <el-descriptions-item label="卡类型">{{ cardClassLabel(member.cardClass) }}</el-descriptions-item>
      <el-descriptions-item label="剩余次数">{{ member.cardNextClass }}</el-descriptions-item>
      <el-descriptions-item label="办卡时间">{{ member.cardTime }}</el-descriptions-item>
    </el-descriptions>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { getMemberMain } from '@/api'

const member = ref<{
  memberAccount: number
  memberName: string
  memberGender: string
  memberAge: number
  memberHeight: number
  memberWeight: number
  cardClass: number
  cardNextClass: number
  cardTime: string
} | null>(null)

function cardClassLabel(v: number) {
  return ({ 1: '次卡', 2: '月卡', 3: '季卡' } as Record<number, string>)[v] || v
}

onMounted(async () => {
  const { data } = await getMemberMain()
  member.value = data.member
})
</script>
