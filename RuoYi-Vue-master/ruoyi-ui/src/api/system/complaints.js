import request from '@/utils/request'

// 查询投诉处理列表
export function listComplaints(query) {
  return request({
    url: '/system/complaints/list',
    method: 'get',
    params: query
  })
}

// 查询投诉处理详细
export function getComplaints(complaintsId) {
  return request({
    url: '/system/complaints/' + complaintsId,
    method: 'get'
  })
}

// 新增投诉处理
export function addComplaints(data) {
  return request({
    url: '/system/complaints',
    method: 'post',
    data: data
  })
}

// 修改投诉处理
export function updateComplaints(data) {
  return request({
    url: '/system/complaints',
    method: 'put',
    data: data
  })
}

// 删除投诉处理
export function delComplaints(complaintsId) {
  return request({
    url: '/system/complaints/' + complaintsId,
    method: 'delete'
  })
}
