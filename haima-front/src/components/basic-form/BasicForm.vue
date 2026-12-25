<!-- src/components/basic-form/BasicForm.vue —— 第 4 课时 4.2：schema 驱动的动态渲染器 -->
<script setup lang="ts">
import { ref, computed, type Component } from 'vue'
import type { FormInst } from 'naive-ui'
import {
  NForm,
  NFormItem,
  NInput,
  NInputNumber,
  NSelect,
  NDatePicker,
  NSwitch,
  NTimePicker,
} from 'naive-ui'
import type { FormSchema, FormModel } from './types'

const props = defineProps<{ schemas: FormSchema[]; model: FormModel; disabled?: boolean }>()

// 组件映射表：schema 里的字符串 → 真组件。以后支持新控件，只改这里一行
const componentMap: Record<string, Component> = {
  NInput,
  NSelect,
  NInputNumber,
  NDatePicker,
  NSwitch,
  NTimePicker,
}

// 查看态：disabled 为 true 时统一往控件上注 disabled，schema 里不用逐个写
function bindProps(item: FormSchema) {
  const base = item.componentProps ?? {}
  return props.disabled ? { ...base, disabled: true } : base
}

const formRef = ref<FormInst | null>(null)

// 有 ifShow 的项先过滤：隐藏的字段连 DOM 都不渲染，自然也不参与校验
// visibleSchemas 是 computed —— model 一变，依赖它的表单项列表自动重算
const visibleSchemas = computed(() =>
  props.schemas.filter((item) => !item.ifShow || item.ifShow(props.model)),
)

// 注意：Naive 的 validate 校验失败会 reject，错误不在返回值里
async function validate() {
  return formRef.value?.validate()
}

function restoreValidation() {
  formRef.value?.restoreValidation()
}

defineExpose({ validate, restoreValidation }) // 把校验能力交给父组件 / useForm
</script>

<template>
  <n-form ref="formRef" :model="model" label-placement="left" label-width="90">
    <n-form-item
      v-for="item in visibleSchemas"
      :key="item.field"
      :label="item.label"
      :path="item.field"
      :rule="item.rules"
    >
      <!-- 动态组件：is 接到哪个组件就渲染哪个 -->
      <component
        :is="componentMap[item.component]"
        v-model:value="model[item.field]"
        v-bind="bindProps(item)"
      />
    </n-form-item>
  </n-form>
</template>