// src/components/basic-form/types.ts
// 第 4 课时 4.1：把"一个字段能配什么"用类型说清楚
import type { FormItemRule } from 'naive-ui'

export interface FormSchema {
  field: string // 绑定 model 的键名
  label: string // 表单项左侧文字
  // 用字符串字面量而不是直接放组件对象：
  // ① 配置可序列化（将来能存 JSON、能从后端下发）
  // ② 写错控件名 TS 直接报错
  // ③ 渲染器内部统一查表
  component:
    | 'NInput'
    | 'NInputNumber'
    | 'NSelect'
    | 'NDatePicker'
    | 'NSwitch'
    | 'NTimePicker'
  componentProps?: Record<string, unknown> // 透传给控件（placeholder、options、min/max…）
  // 单条规则和规则数组都允许（手册写的是 FormItemRule[]，但示例里传的是单个对象）
  rules?: FormItemRule | FormItemRule[]
  ifShow?: (model: FormModel) => boolean // 联动显隐谓词
}

export type FormModel = Record<string, unknown>