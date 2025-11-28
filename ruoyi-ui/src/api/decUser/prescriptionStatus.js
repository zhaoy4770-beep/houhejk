import request from '@/utils/request'

// 查询处方流程状态列表
export function listPrescriptionStatus(query) {
  return request({
    url: '/dec/prescriptionStatus/list',
    method: 'get',
    params: query
  })
}

// 查询处方流程状态列表
export function listNewPrescriptionStatus(query) {
  return request({
    url: '/dec/prescriptionStatus/listNew',
    method: 'get',
    params: query
  })
}

// 查询处方流程状态详细
export function getPrescriptionStatus(id) {
  return request({
    url: '/dec/prescriptionStatus/' + id,
    method: 'get'
  })
}

// 新增处方流程状态
export function addPrescriptionStatus(data) {
  return request({
    url: '/dec/prescriptionStatus',
    method: 'post',
    data: data
  })
}

// 修改处方流程状态
export function updatePrescriptionStatus(data) {
  return request({
    url: '/dec/prescriptionStatus',
    method: 'put',
    data: data
  })
}

// 删除处方流程状态
export function delPrescriptionStatus(id) {
  return request({
    url: '/dec/prescriptionStatus/' + id,
    method: 'delete'
  })
}

// 查询处方流程状态统计
export function listPrescriptionStatusWorkload(query) {
  return request({
    url: '/dec/prescriptionStatus/workload',
    method: 'get',
    params: query
  })
}


// 查询处方流程状态统计
export function listPrescriptionStatusChildren(query) {
  return request({
    url: '/dec/prescriptionStatus/children',
    method: 'get',
    params: query
  })
}
