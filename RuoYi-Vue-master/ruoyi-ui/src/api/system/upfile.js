import request from '@/utils/request'

// 查询用户上传文件管理列表
export function listUpfile(query) {
  return request({
    url: '/system/upfile/list',
    method: 'get',
    params: query
  })
}

// 查询用户上传文件管理详细
export function getUpfile(fileId) {
  return request({
    url: '/system/upfile/' + fileId,
    method: 'get'
  })
}

// 新增用户上传文件管理
export function addUpfile(data) {
  return request({
    url: '/system/upfile',
    method: 'post',
    data: data
  })
}

// 修改用户上传文件管理
export function updateUpfile(data) {
  return request({
    url: '/system/upfile',
    method: 'put',
    data: data
  })
}

// 删除用户上传文件管理
export function delUpfile(fileId) {
  return request({
    url: '/system/upfile/' + fileId,
    method: 'delete'
  })
}
