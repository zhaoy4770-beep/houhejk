import request from '@/utils/request'

// 查询处方出库管理列表
export function listPrescriptionOutbound(query) {
  return request({
    url: '/dec/prescriptionOutbound/list',
    method: 'get',
    params: query
  })
}

// 查询处方出库管理详细
export function getPrescriptionOutbound(id) {
  return request({
    url: '/dec/prescriptionOutbound/' + id,
    method: 'get'
  })
}

// 新增处方出库管理
export function addPrescriptionOutbound(data) {
  return request({
    url: '/dec/prescriptionOutbound',
    method: 'post',
    data: data
  })
}

// 修改处方出库管理
export function updatePrescriptionOutbound(data) {
  return request({
    url: '/dec/prescriptionOutbound',
    method: 'put',
    data: data
  })
}

// 删除处方出库管理
export function delPrescriptionOutbound(id) {
  return request({
    url: '/dec/prescriptionOutbound/' + id,
    method: 'delete'
  })
}
