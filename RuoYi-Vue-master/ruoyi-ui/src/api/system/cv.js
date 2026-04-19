import request from '@/utils/request'

// 查询存放职位投递简历信息管理列表
export function listCv(query) {
  return request({
    url: '/system/cv/list',
    method: 'get',
    params: query
  })
}

// 查询存放职位投递简历信息管理详细
export function getCv(jobId) {
  return request({
    url: '/system/cv/' + jobId,
    method: 'get'
  })
}

// 新增存放职位投递简历信息管理
export function addCv(data) {
  return request({
    url: '/system/cv',
    method: 'post',
    data: data
  })
}

// 修改存放职位投递简历信息管理
export function updateCv(data) {
  return request({
    url: '/system/cv',
    method: 'put',
    data: data
  })
}

// 删除存放职位投递简历信息管理
export function delCv(jobId) {
  return request({
    url: '/system/cv/' + jobId,
    method: 'delete'
  })
}
