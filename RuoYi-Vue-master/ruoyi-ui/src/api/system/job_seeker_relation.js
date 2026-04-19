import request from '@/utils/request'

// 查询简历投递状态管理列表
export function listJob_seeker_relation(query) {
  return request({
    url: '/system/job_seeker_relation/list',
    method: 'get',
    params: query
  })
}

// 查询简历投递状态管理详细
export function getJob_seeker_relation(relationId) {
  return request({
    url: '/system/job_seeker_relation/' + relationId,
    method: 'get'
  })
}

// 新增简历投递状态管理
export function addJob_seeker_relation(data) {
  return request({
    url: '/system/job_seeker_relation',
    method: 'post',
    data: data
  })
}

// 修改简历投递状态管理
export function updateJob_seeker_relation(data) {
  return request({
    url: '/system/job_seeker_relation',
    method: 'put',
    data: data
  })
}

// 删除简历投递状态管理
export function delJob_seeker_relation(relationId) {
  return request({
    url: '/system/job_seeker_relation/' + relationId,
    method: 'delete'
  })
}
