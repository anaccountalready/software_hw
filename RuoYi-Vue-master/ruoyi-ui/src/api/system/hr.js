import request from '@/utils/request'

// 查询HR信息管理列表
export function listHr(query) {
  return request({
    url: '/system/hr/list',
    method: 'get',
    params: query
  })
}

// 查询HR信息管理详细
export function getHr(hrId) {
  return request({
    url: '/system/hr/' + hrId,
    method: 'get'
  })
}

// 新增HR信息管理
export function addHr(data) {
  return request({
    url: '/system/hr',
    method: 'post',
    data: data
  })
}

// 修改HR信息管理
export function updateHr(data) {
  return request({
    url: '/system/hr',
    method: 'put',
    data: data
  })
}

// 删除HR信息管理
export function delHr(hrId) {
  return request({
    url: '/system/hr/' + hrId,
    method: 'delete'
  })
}
