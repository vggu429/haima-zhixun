// src/composables/useForm.ts
// 第 4 课时 4.4：把「逻辑」从组件里抽出来 —— BasicForm 管渲染，useForm 管状态与流程
import { reactive, ref, toRaw, type ComputedRef } from 'vue'
import type { FormSchema, FormModel } from '@/components/basic-form/types'

/** BasicForm 通过 defineExpose 暴露出来的能力 */
export interface BasicFormExpose {
  validate: () => Promise<unknown>
  restoreValidation: () => void
}

/** schemas 既可以是死数组，也可以是 computed —— 动态 rules 必须用后者 */
type SchemaSource = FormSchema[] | ComputedRef<FormSchema[]>

// 刻意不用泛型 S extends SchemaSource：
// schemas 依赖 model（动态 rules），model 又由 useForm 产出，泛型会让 TS 陷进
// "type of schemas is referenced directly or indirectly in its own initializer" 的死循环
export function useForm(schemas: SchemaSource, defaults: FormModel = {}) {
  // ref 指向 BasicForm 组件实例（它的 validate / restoreValidation）
  const formRef = ref<BasicFormExpose | null>(null)

  // reactive 复制一份 defaults 做 model，defaults 本身保持干净 —— reset 时才有"原始值"可回退
  const model = reactive<FormModel>({ ...defaults })

  function resetFields() {
    // 先清掉现有键，再铺回初始值，保证不残留上一次的脏数据
    for (const key of Object.keys(model)) delete model[key]
    Object.assign(model, defaults)
    formRef.value?.restoreValidation() // 顺手清掉红字
  }

  /**
   * 校验通过后再执行 cb。
   * 返回是否提交：校验失败返回 false（页面可用于埋点/提示）。
   *
   * 关键：Naive 的 validate() 失败是 reject，所以这里必须 try/catch。
   * 手册 2.2 / 4.6 / 4.7 说"失败走 resolve、用 if (errors) return"是错的，
   * 源码 Form.mjs 里失败分支走的是 reject。
   */
  async function handleSubmit(cb?: (m: FormModel) => void | Promise<void>): Promise<boolean> {
    try {
      await formRef.value?.validate()
    } catch {
      return false // 校验失败，红字已由表单自己展示
    }

    // toRaw：业务回调拿到纯对象，别把响应式代理传进请求层
    await cb?.(toRaw(model) as FormModel)
    return true
  }

  return { schemas, formRef, model, resetFields, handleSubmit }
}