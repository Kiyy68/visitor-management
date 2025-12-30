import request from '@/utils/request'

// 查询访客管理列表
export function listVisitor(query) {
  return request({
    url: '/visitor/visitor/list',
    method: 'get',
    params: query
  })
}

// 查询访客管理详细
export function getVisitor(visitorId) {
  return request({
    url: '/visitor/visitor/' + visitorId,
    method: 'get'
  })
}

// 新增访客管理
export function addVisitor(data) {
  return request({
    url: '/visitor/visitor',
    method: 'post',
    data: data
  })
}

// 根据手机号查询访客
export function getVisitorByPhone(phone) {
  return request({
    url: '/visitor/visitor/phone/' + phone,
    method: 'get'
  })
}

// 修改访客管理
export function updateVisitor(data) {
  return request({
    url: '/visitor/visitor',
    method: 'put',
    data: data
  })
}

// 删除访客管理
export function delVisitor(visitorId) {
  return request({
    url: '/visitor/visitor/' + visitorId,
    method: 'delete'
  })
}



