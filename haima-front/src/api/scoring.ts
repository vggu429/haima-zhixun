/**
 * 评分指标阶段模板接口
 * 后端控制器：/api/scoring/phaseTemplates（配置表无数据时后端返回内置兜底三段式）
 */
import service from './request'

/** 阶段下任务模板 */
export interface TaskTemplate {
  name: string
  taskType?: string
  role?: string
  skillPoints?: string
  taskDescription?: string
}

/** 阶段模板：阶段 + 其下任务 */
export interface PhaseTemplate {
  name: string
  studyHours?: number
  phaseDescription?: string
  task?: TaskTemplate
}

/** 按项目类型获取默认阶段模板（PERSONAL 个人 / TEAM 团队） */
export function getPhaseTemplates(practiceMode: string) {
  return service.get<never, PhaseTemplate[]>('/api/scoring/phaseTemplates', {
    params: { practiceMode },
  })
}
