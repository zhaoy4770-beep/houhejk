import request from '@/utils/request'

// 查询费用字典列表
export function listCostDict(query) {
  return request({
    url: '/dec/costDict/list',
    method: 'get',
    params: query
  })
}

// 查询费用字典详细
export function getCostDict(id) {
  return request({
    url: '/dec/costDict/' + id,
    method: 'get'
  })
}

// 新增费用字典
export function addCostDict(data) {
  return request({
    url: '/dec/costDict',
    method: 'post',
    data: data
  })
}

// 修改费用字典
export function updateCostDict(data) {
  return request({
    url: '/dec/costDict',
    method: 'put',
    data: data
  })
}

// 删除费用字典
export function delCostDict(id) {
  return request({
    url: '/dec/costDict/' + id,
    method: 'delete'
  })
}
