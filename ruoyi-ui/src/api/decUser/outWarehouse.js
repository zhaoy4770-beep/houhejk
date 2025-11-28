import request from '@/utils/request'

// 查询出库信息列表
export function listOutWarehouse(query) {
  return request({
    url: '/dec/outWarehouse/list',
    method: 'get',
    params: query
  })
}

// 查询出库信息详细
export function getOutWarehouse(id) {
  return request({
    url: '/dec/outWarehouse/' + id,
    method: 'get'
  })
}

// 新增出库信息
export function addOutWarehouse(data) {
  return request({
    url: '/dec/outWarehouse',
    method: 'post',
    data: data
  })
}

// 修改出库信息
export function updateOutWarehouse(data) {
  return request({
    url: '/dec/outWarehouse',
    method: 'put',
    data: data
  })
}

// 删除出库信息
export function delOutWarehouse(id) {
  return request({
    url: '/dec/outWarehouse/' + id,
    method: 'delete'
  })
}
