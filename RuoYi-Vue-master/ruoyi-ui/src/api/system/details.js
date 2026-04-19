import request from '@/utils/request'

// 查询文章管理列表
export function listDetails(query) {
  return request({
    url: '/system/details/list',
    method: 'get',
    params: query
  })
}

// 查询文章管理详细
export function getDetails(blogId) {
  return request({
    url: '/system/details/' + blogId,
    method: 'get'
  })
}

// 新增文章管理
export function addDetails(data) {
  return request({
    url: '/system/details',
    method: 'post',
    data: data
  })
}

// 修改文章管理
export function updateDetails(data) {
  return request({
    url: '/system/details',
    method: 'put',
    data: data
  })
}

// 删除文章管理
export function delDetails(blogId) {
  return request({
    url: '/system/details/' + blogId,
    method: 'delete'
  })
}
