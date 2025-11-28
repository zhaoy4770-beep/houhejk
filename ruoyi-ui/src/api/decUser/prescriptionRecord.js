import request from '@/utils/request'

// 查询处方记录列表
export function listPrescriptionRecord(query) {
  return request({
    url: '/system/prescriptionRecord/list',
    method: 'get',
    params: query
  })
}

// 查询处方记录详细
export function getPrescriptionRecord(id) {
  return request({
    url: '/system/prescriptionRecord/' + id,
    method: 'get'
  })
}

// 新增处方记录
export function addPrescriptionRecord(data) {
  return request({
    url: '/system/prescriptionRecord',
    method: 'post',
    data: data
  })
}

// 修改处方记录
export function updatePrescriptionRecord(data) {
  return request({
    url: '/system/prescriptionRecord',
    method: 'put',
    data: data
  })
}

// 删除处方记录
export function delPrescriptionRecord(id) {
  return request({
    url: '/system/prescriptionRecord/' + id,
    method: 'delete'
  })
}
