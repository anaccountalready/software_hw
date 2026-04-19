import request from '@/utils/request'

// 查询更新公司信息管理列表
export function listUpdate_company(query) {
  return request({
    url: '/system/update_company/list',
    method: 'get',
    params: query
  })
}

// 查询更新公司信息管理详细
export function getUpdate_company(updateId) {
  return request({
    url: '/system/update_company/' + updateId,
    method: 'get'
  })
}

// 新增更新公司信息管理
export function addUpdate_company(data) {
  return request({
    url: '/system/update_company',
    method: 'post',
    data: data
  })
}

// 修改更新公司信息管理
export function updateUpdate_company(data) {
  return request({
    url: '/system/update_company',
    method: 'put',
    data: data
  })
}

// 删除更新公司信息管理
export function delUpdate_company(updateId) {
  return request({
    url: '/system/update_company/' + updateId,
    method: 'delete'
  })
}
