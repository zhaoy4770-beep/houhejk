import request from '@/utils/request'

// 查询集采更新记录列表
export function listPurchaseInventoryRecord(query) {
  return request({
    url: '/dec/purchaseInventoryRecord/list',
    method: 'get',
    params: query
  })
}

// 查询集采更新记录详细
export function getPurchaseInventoryRecord(id) {
  return request({
    url: '/dec/purchaseInventoryRecord/' + id,
    method: 'get'
  })
}

// 新增集采更新记录
export function addPurchaseInventoryRecord(data) {
  return request({
    url: '/dec/purchaseInventoryRecord',
    method: 'post',
    data: data
  })
}

// 修改集采更新记录
export function updatePurchaseInventoryRecord(data) {
  return request({
    url: '/dec/purchaseInventoryRecord',
    method: 'put',
    data: data
  })
}

// 删除集采更新记录
export function delPurchaseInventoryRecord(id) {
  return request({
    url: '/dec/purchaseInventoryRecord/' + id,
    method: 'delete'
  })
}
