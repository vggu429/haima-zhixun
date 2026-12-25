// src/api/dashboard.ts —— 第 3 章 2.1：看板的三个接口
import service from './request'
import type { ResultPage } from '@/types/api'

export interface StatusStat {
  status: string
  count: number
  // 课后任务 1：昨日同状态数量，用来算环比。
  // 设成可选 —— 后端没给这个字段时卡片显示「较昨日 —」，不会因为缺字段崩掉
  yesterday?: number
}

export interface TrendPoint {
  date: string
  count: number
}

export interface TodoItem {
  id: string
  title: string
  categoryName: string
  submitter: string
  createdAt: string
}

// 返回类型写的都是「拆壳之后」的数据：拦截器已经把 code/message/traceId 剥掉了，
// 页面拿到的直接就是数组 —— 分流、报错、续期都不用这些函数操心
export function getStatusStats() {
  return service.get<never, StatusStat[]>('/api/dashboard/status-stats')
}

export function getTrend(days = 7) {
  return service.get<never, TrendPoint[]>('/api/dashboard/trend', { params: { days } })
}

export function getTodoPage(params: { page: number; size: number; categoryId?: number }) {
  return service.get<never, ResultPage<TodoItem>>('/api/dashboard/todos', { params })
}