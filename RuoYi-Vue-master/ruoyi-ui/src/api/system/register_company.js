import request from '@/utils/request'

// 查询注册公司信息管理列表
export function listRegister_company(query) {
  return request({
    url: '/system/register_company/list',
    method: 'get',
    params: query
  })
}

// 查询注册公司信息管理详细
export function getRegister_company(registerCompanyId) {
  return request({
    url: '/system/register_company/' + registerCompanyId,
    method: 'get'
  })
}

// 新增注册公司信息管理
export function addRegister_company(data) {
  return request({
    url: '/system/register_company',
    method: 'post',
    data: data
  })
}

// 修改注册公司信息管理
export function updateRegister_company(data) {
  return request({
    url: '/system/register_company',
    method: 'put',
    data: data
  })
}

// 删除注册公司信息管理
export function delRegister_company(registerCompanyId) {
  return request({
    url: '/system/register_company/' + registerCompanyId,
    method: 'delete'
  })
}
