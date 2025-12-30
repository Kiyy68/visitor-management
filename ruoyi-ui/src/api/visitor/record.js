import request from '@/utils/request'

// 查询访客进出记录列表
export function listRecord(query) {
  return request({
    url: '/visitor/record/list',
    method: 'get',
    params: query
  })
}

// 查询访客进出记录详细
export function getRecord(recordId) {
  return request({
    url: '/visitor/record/' + recordId,
    method: 'get'
  })
}

// 新增访客进出记录
export function addRecord(data) {
  return request({
    url: '/visitor/record',
    method: 'post',
    data: data
  })
}

// 修改访客进出记录
export function updateRecord(data) {
  return request({
    url: '/visitor/record',
    method: 'put',
    data: data
  })
}

// 删除访客进出记录
export function delRecord(recordId) {
  return request({
    url: '/visitor/record/' + recordId,
    method: 'delete'
  })
}

// 访客签退
export function checkoutVisitRecord(data) {
  return request({
    // 注意：这里的 url 前缀必须和你 Controller 类上的 @RequestMapping 保持一致
    // 如果你的 Controller 上写的是 /system/record，那这里就是 /system/record/checkout
    // 请根据你实际生成的 Controller 确认一下前缀！
    url: '/visitor/record/checkout',
    method: 'put',
    data: data
  })
}

// 获取看板统计数据
export function getDashboardStats() {
  return request({
    url: '/visitor/record/stats',
    method: 'get'
  })
}
