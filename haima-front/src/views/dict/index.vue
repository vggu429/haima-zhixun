<!-- src/views/dict/index.vue —— 课后任务 3：字典维护页（复用第 2 章的 BasicForm + useForm） -->
<script setup lang="ts">
import { computed, ref } from 'vue'
import { useMessage } from 'naive-ui'
import BasicForm from '@/components/basic-form/BasicForm.vue'
import { useForm, type BasicFormExpose } from '@/composables/useForm'
import { createDictItem, type CreateDictForm } from '@/api/dict'
import { useAppStore } from '@/stores/app'
import type { FormModel, FormSchema } from '@/components/basic-form/types'

const message = useMessage()
const app = useAppStore()
const loading = ref(false)

// 整页依然只有这一张 schema 表，没有 n-form / n-form-item / v-model
const schemas: FormSchema[] = [
  {
    field: 'type',
    label: '字典类型',
    component: 'NSelect',
    componentProps: {
      options: [
        { label: '项目分类', value: 'category' },
        { label: '实训方式', value: 'method' },
      ],
    },
    rules: { required: true, message: '请选择字典类型', trigger: ['change'] },
  },
  {
    field: 'code',
    label: '代码',
    component: 'NInput',
    componentProps: { placeholder: '存库用的值，例如 CASE' },
    rules: { required: true, message: '请输入代码', trigger: ['input', 'blur'] },
  },
  {
    field: 'label',
    label: '显示文案',
    component: 'NInput',
    componentProps: { placeholder: '界面上看到的中文，例如 案例库' },
    rules: { required: true, message: '请输入显示文案', trigger: ['input', 'blur'] },
  },
  {
    field: 'parentId',
    label: '父级 ID',
    component: 'NInputNumber',
    componentProps: { min: 0, placeholder: '0 表示根节点' },
  },
]

const defaults: FormModel = { type: 'category', code: '', label: '', parentId: 0 }
const { formRef, model, resetFields, handleSubmit } = useForm(schemas, defaults)

function bindForm(el: unknown) {
  formRef.value = (el as BasicFormExpose | null) ?? null
}

// 下面那排标签直接读 store 缓存 —— 刷新缓存后它会自己变，这就是"清缓存生效"的证据
const current = computed(() => app.dictMap['category'] ?? [])

async function submit(m: FormModel) {
  loading.value = true
  try {
    await createDictItem(m as unknown as CreateDictForm)
    // 关键一步：不清缓存的话，所有下拉框还显示旧选项
    await app.reloadDict('category')
    message.success('字典项已添加，缓存已刷新')
    resetFields()
  } catch (e) {
    message.error((e as Error)?.message || '添加失败')
    console.error('[createDictItem]', e)
  } finally {
    loading.value = false
  }
}

// 进页面先拉一次，否则标签区是空的
app.loadDict('category').catch((e) => console.error('[loadDict]', e))
</script>

<template>
  <n-card title="字典维护">
    <BasicForm :ref="bindForm" :schemas="schemas" :model="model" />
    <n-space justify="end" style="margin-top: 16px">
      <n-button @click="resetFields">重 置</n-button>
      <n-button type="primary" :loading="loading" @click="handleSubmit(submit)">添 加</n-button>
    </n-space>
  </n-card>

  <n-card title="当前分类字典（store 缓存里的内容）" style="margin-top: 12px">
    <n-space>
      <n-tag v-for="d in current" :key="d.id" type="info">
        {{ d.label }} · {{ d.code }} · parent {{ d.parentId ?? 0 }}
      </n-tag>
      <span v-if="!current.length" style="color: #999">缓存为空</span>
    </n-space>
  </n-card>
</template>