import request from '@/utils/request'

// 查询系统访问记录列表
export function listMylogin(query) {
  return request({
    url: '/system/mylogin/list',
    method: 'get',
    params: query
  })
}

// 查询系统访问记录详细
export function getMylogin(infoId) {
  return request({
    url: '/system/mylogin/' + infoId,
    method: 'get'
  })
}

// 新增系统访问记录
export function addMylogin(data) {
  return request({
    url: '/system/mylogin',
    method: 'post',
    data: data
  })
}

// 修改系统访问记录
export function updateMylogin(data) {
  return request({
    url: '/system/mylogin',
    method: 'put',
    data: data
  })
}

// 删除系统访问记录
export function delMylogin(infoId) {
  return request({
    url: '/system/mylogin/' + infoId,
    method: 'delete'
  })
}
