<!-- src/App.vue -->
<!-- 第 2 章 1.7：三层 Provider 必须包住 RouterView，所有页面才拿得到 message / dialog -->
<script setup lang="ts">
import { computed } from 'vue'

// 全局主色保持 #2563eb；其余取值与 styles/tokens.css 的令牌一一对应（Naive 主题需要字面量色值）
const themeOverrides = computed(() => ({
  common: {
    // 品牌主色（不变）
    primaryColor: '#2563eb',
    primaryColorHover: '#3b73f0',
    primaryColorPressed: '#1d4ed8',
    primaryColorSuppl: '#2563eb',
    borderRadius: '6px',
    // 字体与字号：对齐 --font-sans / --fs-body
    fontFamily:
      "'HarmonyOS Sans SC', 'PingFang SC', 'Microsoft YaHei', system-ui, -apple-system, 'Segoe UI', Roboto, sans-serif",
    fontSize: '14px',
    fontSizeSmall: '13px',
    fontSizeMini: '12px',
    lineHeight: '1.6',
    // 文本层级：对齐 --text-1 / --text-2 / --text-3
    textColorBase: '#111827',
    textColor1: '#111827',
    textColor2: '#4b5563',
    textColor3: '#6b7280',
    // 背景与描边：对齐 --bg-* / --border*
    bodyColor: '#f6f8fb',
    cardColor: '#ffffff',
    modalColor: '#ffffff',
    popoverColor: '#ffffff',
    borderColor: '#e5e7eb',
    dividerColor: '#eef2f7',
  },
  Layout: {
    siderColor: '#ffffff',
    headerColor: '#ffffff',
  },
  Card: {
    borderRadius: '12px',
    paddingMedium: '20px 24px',
    borderColor: '#eef2f7',
  },
  DataTable: {
    thColor: '#f8fafc',
    thTextColor: '#6b7280',
    thFontWeight: '500',
    tdColorHover: '#f8fafc',
    borderColor: '#eef2f7',
  },
  Menu: {
    itemTextColor: '#4b5563',
    itemIconColor: '#6b7280',
    itemTextColorHover: '#2563eb',
    itemIconColorHover: '#2563eb',
    itemTextColorActive: '#2563eb',
    itemIconColorActive: '#2563eb',
    itemColorActive: 'rgba(37, 99, 235, 0.1)',
    itemColorActiveHover: 'rgba(37, 99, 235, 0.14)',
    itemBorderRadius: '8px',
  },
  Tag: {
    borderRadius: '4px',
  },
  Button: {
    fontWeight: '500',
  },
}))
</script>

<template>
  <n-config-provider :theme-overrides="themeOverrides">
    <n-message-provider>
      <n-dialog-provider>
        <RouterView />
      </n-dialog-provider>
    </n-message-provider>
  </n-config-provider>
</template>
