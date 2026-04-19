import request from '@/utils/request'

// 查询求职者信息管理列表
export function listSeeker(query) {
  return request({
    url: '/system/seeker/list',
    method: 'get',
    params: query
  })
}

// 查询求职者信息管理详细
export function getSeeker(seekerId) {
  return request({
    url: '/system/seeker/' + seekerId,
    method: 'get'
  })
}

// 新增求职者信息管理
export function addSeeker(data) {
  return request({
    url: '/system/seeker',
    method: 'post',
    data: data
  })
}

// 修改求职者信息管理
export function updateSeeker(data) {
  return request({
    url: '/system/seeker',
    method: 'put',
    data: data
  })
}

// 删除求职者信息管理
export function delSeeker(seekerId) {
  return request({
    url: '/system/seeker/' + seekerId,
    method: 'delete'
  })
}
