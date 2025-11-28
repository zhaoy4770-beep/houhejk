import request from '@/utils/request'

// 查询入库信息列表
export function listInWarehouse(query) {
  return request({
    url: '/dec/inWarehouse/list',
    method: 'get',
    params: query
  })
}

// 查询入库信息详细
export function getInWarehouse(id) {
  return request({
    url: '/dec/inWarehouse/' + id,
    method: 'get'
  })
}

// 新增入库信息
export function addInWarehouse(data) {
  return request({
    url: '/dec/inWarehouse',
    method: 'post',
    data: data
  })
}
// 新增二级药房入库信息
export function addPharmacyInWarehouse(data,type) {
  return request({
    url: '/dec/inWarehouse/pharmacy?inType='+type,
    method: 'post',
    data: data
  })
}

// 修改(审核)二级药房入库
export function updateInWarehouseStatus(data) {
  return request({
    url: '/dec/inWarehouse/updatePharmacy',
    method: 'put',
    data: data
  })
}

// 修改入库信息
export function updateInWarehouse(data) {
  return request({
    url: '/dec/inWarehouse',
    method: 'put',
    data: data
  })
}

// 删除入库信息
export function delInWarehouse(id) {
  return request({
    url: '/dec/inWarehouse/' + id,
    method: 'delete'
  })
}

// 修改入库信息
export function updateInWarehouseStatusBatch(data) {
  return request({
    url: '/dec/inWarehouse/updatePharmacyList',
    method: 'put',
    data: data
  })
}