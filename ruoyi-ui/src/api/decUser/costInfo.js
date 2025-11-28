import request from '@/utils/request'

// 查询费用明细列表
export function listCostInfo(query) {
  return request({
    url: '/dec/costInfo/list',
    method: 'get',
    params: query
  })
}

// 查询费用明细详细
export function getCostInfo(id) {
  return request({
    url: '/dec/costInfo/' + id,
    method: 'get'
  })
}

// 新增费用明细
export function addCostInfo(data) {
  return request({
    url: '/dec/costInfo',
    method: 'post',
    data: data
  })
}

// 修改费用明细
export function updateCostInfo(data) {
  return request({
    url: '/dec/costInfo',
    method: 'put',
    data: data
  })
}

// 删除费用明细
export function delCostInfo(id) {
  return request({
    url: '/dec/costInfo/' + id,
    method: 'delete'
  })
}
