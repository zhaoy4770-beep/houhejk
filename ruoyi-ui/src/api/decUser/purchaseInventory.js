import request from '@/utils/request'

// 查询集采库存列表
export function listPurchaseInventory(query) {
  return request({
    url: '/decUser/purchaseInventory/list',
    method: 'get',
    params: query
  })
}

// 查询集采库存详细
export function getPurchaseInventory(id) {
  return request({
    url: '/decUser/purchaseInventory/' + id,
    method: 'get'
  })
}

// 新增集采库存
export function addPurchaseInventory(data) {
  return request({
    url: '/decUser/purchaseInventory',
    method: 'post',
    data: data
  })
}

// 修改集采库存
export function updatePurchaseInventory(data) {
  return request({
    url: '/decUser/purchaseInventory',
    method: 'put',
    data: data
  })
}

// 删除集采库存
export function delPurchaseInventory(id) {
  return request({
    url: '/decUser/purchaseInventory/' + id,
    method: 'delete'
  })
}

// 查询集采库消耗列表
export function getPurchaseConsume(query) {
  return request({
    url: '/decUser/purchaseInventory/purchaseConsume',
    method: 'get',
    params: query
  })
}

