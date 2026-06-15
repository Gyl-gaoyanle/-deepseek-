<template>
  <div class="page-card chat-page">
    <h2>AI 健身顾问（DeepSeek）</h2>
    <p class="tip">可咨询训练计划、饮食搭配、减脂增肌等问题</p>
    <div class="chat-box" ref="chatBoxRef">
      <div v-for="(msg, idx) in messages" :key="idx" :class="['msg', msg.role]">
        <div class="bubble">{{ msg.content }}</div>
      </div>
      <div v-if="loading" class="msg assistant"><div class="bubble">思考中...</div></div>
    </div>
    <div class="input-row">
      <el-input v-model="input" type="textarea" :rows="3" placeholder="请输入你的问题..." @keydown.ctrl.enter="send" />
      <el-button type="primary" :loading="loading" @click="send">发送 (Ctrl+Enter)</el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { nextTick, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { chatQuery } from '@/api'

interface ChatMsg { role: 'user' | 'assistant'; content: string }

const messages = ref<ChatMsg[]>([
  { role: 'assistant', content: '你好！我是你的健身顾问，有什么训练或饮食问题可以问我。' },
])
const input = ref('')
const loading = ref(false)
const chatBoxRef = ref<HTMLElement>()

async function send() {
  const content = input.value.trim()
  if (!content || loading.value) return
  messages.value.push({ role: 'user', content })
  input.value = ''
  loading.value = true
  await scrollBottom()
  try {
    const { data } = await chatQuery(content)
    if (data.success) {
      messages.value.push({ role: 'assistant', content: data.reply })
    } else {
      ElMessage.error(data.message || '请求失败')
    }
  } finally {
    loading.value = false
    await scrollBottom()
  }
}

async function scrollBottom() {
  await nextTick()
  if (chatBoxRef.value) chatBoxRef.value.scrollTop = chatBoxRef.value.scrollHeight
}
</script>

<style scoped>
.chat-page { display: flex; flex-direction: column; height: calc(100vh - 140px); }
.tip { color: #666; margin: 0 0 12px; }
.chat-box {
  flex: 1;
  overflow-y: auto;
  background: #f9fafb;
  border-radius: 8px;
  padding: 16px;
  margin-bottom: 12px;
}
.msg { display: flex; margin-bottom: 12px; }
.msg.user { justify-content: flex-end; }
.bubble {
  max-width: 75%;
  padding: 10px 14px;
  border-radius: 10px;
  line-height: 1.6;
  white-space: pre-wrap;
}
.msg.user .bubble { background: #409eff; color: #fff; }
.msg.assistant .bubble { background: #fff; border: 1px solid #e4e7ed; }
.input-row { display: flex; gap: 12px; align-items: flex-end; }
.input-row .el-textarea { flex: 1; }
</style>
