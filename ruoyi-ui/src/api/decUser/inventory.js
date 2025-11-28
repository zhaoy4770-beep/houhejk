import request from '@/utils/request'

// 查询库存信息列表
export function listInventory(query) {
  return request({
    url: '/dec/inventory/list',
    method: 'get',
    params: query
  })
}

// 查询库存信息详细
export function getInventory(id) {
  return request({
    url: '/dec/inventory/' + id,
    method: 'get'
  })
}

// 新增库存信息
export function addInventory(data) {
  return request({
    url: '/dec/inventory',
    method: 'post',
    data: data
  })
}

// 修改库存信息
export function updateInventory(data) {
  return request({
    url: '/dec/inventory',
    method: 'put',
    data: data
  })
}

// 删除库存信息
export function delInventory(id) {
  return request({
    url: '/dec/inventory/' + id,
    method: 'delete'
  })
}


// 库存盘点
export function getinventoryCount(query) {
  return request({
    url: '/dec/inventory/inventoryCount',
    method: 'get',
    params: query
  })
}

// 医院库存
export function hospitalInventory(query) {
  return request({
    url: '/dec/inventory/hospitalInventory',
    method: 'get',
    params: query
  })
}