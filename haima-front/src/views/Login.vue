<!-- src/views/Login.vue —— 登录页：左侧品牌区 + 右侧账号密码登录（含验证码占位） -->
<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { NInput, NButton, NForm, NFormItem, NModal, NRadioGroup, NRadio, NSpace, useMessage } from 'naive-ui'
import type { FormInst, FormRules } from 'naive-ui'
import { useUserStore } from '@/stores/user'
import { ROLE_TEXT } from '@/constants/project'
import type { RoleCode } from '@/types'

const route = useRoute()
const router = useRouter()
const message = useMessage()
const user = useUserStore()

const formRef = ref<FormInst | null>(null)
const loading = ref(false)

// 多角色选择：账号具备多个角色时，登录后先选角色再进入对应功能页面
const roleVisible = ref(false)
const selectedRole = ref<RoleCode>('BUILDER')

// 记住账号：只存账号，绝不存密码 —— localStorage 是明文的，存密码等于把密码抄在墙上
const REMEMBER_KEY = 'haima-remember-account'
const savedName = localStorage.getItem(REMEMBER_KEY)
const remember = ref(savedName !== null)
const form = reactive({ username: savedName ?? '', password: '', captcha: '' })

const rules: FormRules = {
  username: { required: true, message: '请输入账号', trigger: ['input', 'blur'] },
  password: { required: true, message: '请输入密码', trigger: ['input', 'blur'] },
}

// 演示账号：三类角色，统一口令 123456；点击提示条即回填账号密码
const demoAccounts = [
  { role: '系统管理员', username: 'admin', password: '123456' },
  { role: '院级管理者', username: 'edu', password: '123456' },
  { role: '课程建设者', username: 'builder01', password: '123456' },
]

function fillAccount(account: { username: string; password: string }) {
  form.username = account.username
  form.password = account.password
}

function navigate() {
  const redirect = typeof route.query.redirect === 'string' ? route.query.redirect : '/dashboard'
  router.replace(redirect)
}

async function handleLogin() {
  try {
    await formRef.value?.validate()
  } catch {
    return // 校验失败：Naive 的 validate 会 reject，红字已由表单自己展示
  }

  loading.value = true
  try {
    await user.login(form)

    // 记住账号：只存账号，绝不存密码 —— localStorage 是明文的，存密码等于把密码抄在墙上
    if (remember.value) localStorage.setItem(REMEMBER_KEY, form.username)
    else localStorage.removeItem(REMEMBER_KEY)

    // 多角色账号：先弹出角色选择，选定后再进入对应功能页面
    if (user.availableRoles.length > 1) {
      selectedRole.value = user.role
      roleVisible.value = true
    } else {
      message.success('登录成功')
      navigate()
    }
  } catch (e) {
    message.error((e as Error)?.message || '账号或密码错误')
  } finally {
    loading.value = false
  }
}

function confirmRole() {
  user.switchRole(selectedRole.value)
  roleVisible.value = false
  message.success('登录成功')
  navigate()
}
</script>

<template>
  <div class="login-page">
    <!-- 左侧品牌区 -->
    <div class="brand-side">
      <div class="brand-inner">
        <h1 class="brand-title">海马智训管理平台</h1>
      </div>
    </div>

    <!-- 右侧登录表单 -->
    <div class="form-side">
      <div class="form-card">
        <h2 class="form-title">欢迎登录！</h2>
        <div class="login-tab">
          <span class="tab-active">账号密码登录</span>
        </div>
        <NForm ref="formRef" :model="form" :rules="rules" label-placement="top">
          <NFormItem label="手机号/账号" path="username">
            <NInput v-model:value="form.username" placeholder="请输入手机号/账号" clearable>
              <template #prefix>
                <span class="field-icon">
                  <svg viewBox="0 0 24 24" width="16" height="16" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><circle cx="12" cy="8" r="4" /><path d="M4 21c0-4 4-6 8-6s8 2 8 6" /></svg>
                </span>
              </template>
            </NInput>
          </NFormItem>
          <NFormItem label="密码" path="password">
            <NInput
              v-model:value="form.password"
              type="password"
              show-password-on="click"
              placeholder="请输入密码"
              @keyup.enter="handleLogin"
            >
              <template #prefix>
                <span class="field-icon">
                  <svg viewBox="0 0 24 24" width="16" height="16" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="4" y="11" width="16" height="9" rx="2" /><path d="M8 11V7a4 4 0 0 1 8 0v4" /></svg>
                </span>
              </template>
            </NInput>
          </NFormItem>
          <NFormItem label="验证码">
            <div class="captcha-row">
              <NInput v-model:value="form.captcha" placeholder="请输入验证码" clearable>
                <template #prefix>
                  <span class="field-icon">
                    <svg viewBox="0 0 24 24" width="16" height="16" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="4" y="11" width="16" height="9" rx="2" /><path d="M8 11V7a4 4 0 0 1 8 0v4" /></svg>
                  </span>
                </template>
              </NInput>
              <div class="captcha-img">验证码</div>
            </div>
          </NFormItem>
          <NButton type="primary" block :loading="loading" @click="handleLogin">登 录</NButton>
        </NForm>
        <div class="demo-accounts">
          <p class="demo-title">演示账号（密码均为 123456，点击即可填充）</p>
          <button
            v-for="a in demoAccounts"
            :key="a.username"
            type="button"
            class="demo-item"
            @click="fillAccount(a)"
          >
            <span class="demo-role">{{ a.role }}</span>
            <span class="demo-acc">{{ a.username }} / {{ a.password }}</span>
          </button>
        </div>
        <div class="form-footer">
          <p class="hotline">服务热线：400-123-XXXX</p>
          <p class="copyright">Copyright © 重庆工院数字科技有限公司 版权所有 渝ICP备1234567890号</p>
        </div>
      </div>
    </div>

    <!-- 多角色选择弹窗 -->
    <NModal v-model:show="roleVisible" title="选择进入身份" preset="card" style="max-width: 420px">
      <p class="role-tip">当前账号具备多个身份，请选择要进入的功能角色：</p>
      <NRadioGroup v-model:value="selectedRole" class="role-group">
        <NRadio v-for="r in user.availableRoles" :key="r" :value="r" class="role-radio">
          {{ ROLE_TEXT[r] ?? r }}
        </NRadio>
      </NRadioGroup>
      <template #footer>
        <NSpace justify="end">
          <NButton type="primary" @click="confirmRole">进入系统</NButton>
        </NSpace>
      </template>
    </NModal>
  </div>
</template>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  background: url('/login-bg.png') center / cover no-repeat #eef4ff;
}

/* 左侧品牌 */
.brand-side {
  flex: 1;
  position: relative;
  display: flex;
  align-items: flex-start;
}
.brand-inner {
  padding: 72px 56px;
  text-align: left;
}
.brand-title {
  font-size: 30px;
  font-weight: 700;
  margin: 0;
  color: #172554;
  letter-spacing: 1px;
}

/* 右侧表单 */
.form-side {
  width: 480px;
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 24px 48px;
  background: rgba(238, 244, 255, 0.55);
  border-left: 1px solid rgba(255, 255, 255, 0.65);
}
.form-card {
  width: 100%;
  max-width: 360px;
}
.form-title {
  font-size: 24px;
  font-weight: 600;
  color: #1f2937;
  margin: 0 0 20px;
}
.login-tab {
  margin-bottom: 20px;
}
.tab-active {
  font-size: 15px;
  font-weight: 600;
  color: #2563eb;
  padding-bottom: 6px;
  border-bottom: 2px solid #2563eb;
}
.field-icon {
  display: inline-flex;
  align-items: center;
  color: #94a3b8;
}
.captcha-row {
  display: flex;
  gap: 10px;
  width: 100%;
}
.captcha-img {
  width: 110px;
  height: 34px;
  border-radius: 6px;
  background: #eef2f7;
  color: #94a3b8;
  font-size: 13px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}
.demo-accounts {
  margin-top: 18px;
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.demo-title {
  margin: 0;
  font-size: 12px;
  color: #64748b;
}
.demo-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  padding: 9px 12px;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  background: rgba(255, 255, 255, 0.7);
  cursor: pointer;
  transition: border-color 0.2s, background 0.2s;
}
.demo-item:hover {
  border-color: #2563eb;
  background: #f0f6ff;
}
.demo-role {
  font-size: 13px;
  font-weight: 600;
  color: #1f2937;
}
.demo-acc {
  font-size: 13px;
  color: #2563eb;
  font-family: 'Consolas', 'Monaco', monospace;
}

.form-footer {
  position: absolute;
  bottom: 28px;
  left: 0;
  right: 0;
  text-align: center;
  padding: 0 32px;
}
.hotline {
  margin: 0 0 6px;
  font-size: 13px;
  color: #475569;
}
.copyright {
  margin: 0;
  font-size: 12px;
  color: #64748b;
}

.role-tip {
  margin: 0 0 16px;
  font-size: 14px;
  color: #374151;
}
.role-group {
  display: flex;
  flex-direction: column;
  gap: 14px;
}
.role-radio {
  font-size: 14px;
}

@media (max-width: 900px) {
  .brand-side {
    display: none;
  }
  .form-side {
    width: 100%;
  }
}
</style>
