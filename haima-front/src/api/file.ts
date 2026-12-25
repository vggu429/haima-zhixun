/**
 * 项目资料文件上传接口
 * 后端控制器：/api/file/upload（联调环境本地落盘，接入 OSS 后地址口径不变）
 */
import service from './request'

/** 上传返回的资料元信息，与后端 ProjectFileDTO 对齐 */
export interface UploadResult {
  id?: string
  fileName: string
  fileDescription?: string
  fileUrl: string
  fileSize?: number
  fileType?: string
  fileExtension?: string
  sortOrder?: number
}

/**
 * 上传单个文件
 * @param file 本地文件
 * @param fileType 资料类型：IMAGE / VIDEO / FILE（不传由后端按后缀推断）
 */
export function uploadFile(file: File, fileType?: string) {
  const form = new FormData()
  form.append('file', file)
  if (fileType) form.append('fileType', fileType)
  return service.post<never, UploadResult>('/api/file/upload', form, {
    headers: { 'Content-Type': 'multipart/form-data' },
  })
}
