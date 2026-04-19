import request from '@/utils/request'

// 查询求职者pdf简历信息管理列表
export function listSeeker_pdf(query) {
  return request({
    url: '/system/seeker_pdf/list',
    method: 'get',
    params: query
  })
}

// 查询求职者pdf简历信息管理详细
export function getSeeker_pdf(seekerId) {
  return request({
    url: '/system/seeker_pdf/' + seekerId,
    method: 'get'
  })
}

// 新增求职者pdf简历信息管理
export function addSeeker_pdf(data) {
  return request({
    url: '/system/seeker_pdf',
    method: 'post',
    data: data
  })
}

// 修改求职者pdf简历信息管理
export function updateSeeker_pdf(data) {
  return request({
    url: '/system/seeker_pdf',
    method: 'put',
    data: data
  })
}

// 删除求职者pdf简历信息管理
export function delSeeker_pdf(seekerId) {
  return request({
    url: '/system/seeker_pdf/' + seekerId,
    method: 'delete'
  })
}
