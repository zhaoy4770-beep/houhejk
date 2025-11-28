import request from '@/utils/request'

// 查询处方列列表
export function listPrescription(query) {
  return request({
    url: '/dec/prescription/list',
    method: 'get',
    params: query
  })
}

// 查询处方列详细
export function getPrescription(id) {
  return request({
    url: '/dec/prescription/' + id,
    method: 'get'
  })
}

// 新增处方列
export function addPrescription(data) {
  return request({
    url: '/dec/prescription',
    method: 'post',
    data: data
  })
}

// 修改处方列
export function updatePrescription(data) {
  return request({
    url: '/dec/prescription',
    method: 'put',
    data: data
  })
}

// 删除处方列
export function delPrescription(id) {
  return request({
    url: '/dec/prescription/' + id,
    method: 'delete'
  })
}
