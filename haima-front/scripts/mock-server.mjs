/**
 * 本地 Mock 服务（顶替 Apifox 高级 Mock）
 *
 * 为什么有这个文件：课程 3.1 要求在 apifox.com 注册并建 Mock 项目。
 * 这个脚本在本地复现同样的行为，不用注册、不用联网也能跑通第 3、4 课时。
 * 想换成真 Apifox 时，只改 .env.development 里的 VITE_API_BASE_URL 即可。
 *
 * 启动：pnpm mock      （端口 5174）
 */
import { createServer } from 'node:http'

const PORT = 5174

// 假数据：和手册 3.1 里贴的 JSON 一致
const PROJECTS = [
  { id: 1, name: '智慧实训平台（资源建设板块）', hours: 96 },
  { id: 2, name: 'Web 前端工程化实战', hours: 64 },
]

// 业务码 → { message, traceId }，模拟 Apifox 里的 6 个「期望」
const BIZ_CODES = {
  SUCCESS: { message: '操作成功', traceId: 'mock-trace-001' },
  TOKEN_EXPIRED: { message: '登录已过期', traceId: 'mock-trace-401' },
  REFRESH_TOKEN_ERROR: { message: '登录已失效，请重新登录', traceId: 'mock-trace-402' },
  LOGIN_OTHER_PLACES: { message: '账号已在其他设备登录', traceId: 'mock-trace-403' },
  NO_PERMISSION: { message: '无权限访问该资源', traceId: 'mock-trace-405' },
  PARAM_ERROR: { message: '参数校验失败', traceId: 'mock-trace-400' },
}

function send(res, status, body) {
  const text = JSON.stringify(body)
  res.writeHead(status, {
    'Content-Type': 'application/json; charset=utf-8',
    'Access-Control-Allow-Origin': '*',
    'Access-Control-Allow-Headers': '*',
    'Access-Control-Allow-Methods': 'GET,POST,OPTIONS',
    'Content-Length': Buffer.byteLength(text),
  })
  res.end(text)
}

const server = createServer((req, res) => {
  const url = new URL(req.url, `http://localhost:${PORT}`)
  const path = url.pathname

  // CORS 预检：带了 Authorization / X-Tenant-Id 这类自定义头，浏览器会先发 OPTIONS
  if (req.method === 'OPTIONS') {
    res.writeHead(204, {
      'Access-Control-Allow-Origin': '*',
      'Access-Control-Allow-Headers': '*',
      'Access-Control-Allow-Methods': 'GET,POST,OPTIONS',
      'Access-Control-Max-Age': '600',
    })
    return res.end()
  }

  const mockCode = url.searchParams.get('mockCode') ?? 'SUCCESS'
  const meta = BIZ_CODES[mockCode]

  console.log(`${req.method} ${url.pathname}${url.search}   → mockCode=${mockCode}`)

  // 1. 分页查询项目
  if (path === '/project/page') {
    // 未知的 mockCode 一律当参数错误，避免前端以为「成功」
    if (!meta) {
      return send(res, 200, {
        code: 'PARAM_ERROR',
        message: `未知的 mockCode：${mockCode}`,
        data: null,
        traceId: 'mock-trace-999',
      })
    }

    // 非 SUCCESS 一律 data 为 null，HTTP 仍是 200 —— 这就是「HTTP 200 也代表业务失败」
    if (mockCode !== 'SUCCESS') {
      return send(res, 200, { code: mockCode, message: meta.message, data: null, traceId: meta.traceId })
    }

    return send(res, 200, {
      code: 'SUCCESS',
      message: meta.message,
      data: { records: PROJECTS, total: PROJECTS.length },
      traceId: meta.traceId,
    })
  }

  // 2. 刷新 token（第 4 课时用）
  if (path === '/auth/refresh') {
    return send(res, 200, {
      code: 'SUCCESS',
      message: '刷新成功',
      data: { token: 'new-token-' + Date.now() },
      traceId: 'mock-trace-refresh',
    })
  }

  send(res, 404, { code: 'PARAM_ERROR', message: '接口不存在：' + path, data: null, traceId: 'mock-trace-404' })
})

server.listen(PORT, () => {
  console.log(`Mock 服务已启动：http://localhost:${PORT}`)
  console.log(`  分页接口：http://localhost:${PORT}/project/page`)
  console.log(`  切换业务码：http://localhost:${PORT}/project/page?mockCode=TOKEN_EXPIRED`)
})