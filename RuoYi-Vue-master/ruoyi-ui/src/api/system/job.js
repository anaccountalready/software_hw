import request from '@/utils/request'

// 查询职位信息管理列表
export function listJob(query) {
  return request({
    url: '/system/job/list',
    method: 'get',
    params: query
  })
}

// 查询职位信息管理详细
export function getJob(jobId) {
  return request({
    url: '/system/job/' + jobId,
    method: 'get'
  })
}

// 新增职位信息管理
export function addJob(data) {
  return request({
    url: '/system/job',
    method: 'post',
    data: data
  })
}

// 修改职位信息管理
export function updateJob(data) {
  return request({
    url: '/system/job',
    method: 'put',
    data: data
  })
}

// 删除职位信息管理
export function delJob(jobId) {
  return request({
    url: '/system/job/' + jobId,
    method: 'delete'
  })
}
