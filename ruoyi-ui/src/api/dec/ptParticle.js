import request from '@/utils/request'

// 查询VIEW列表
export function listPtParticle(query) {
  return request({
    url: '/dec/ptParticle/list',
    method: 'get',
    params: query
  })
}

// 查询VIEW详细
export function getPtParticle(PrescriptionId) {
  return request({
    url: '/dec/ptParticle/' + PrescriptionId,
    method: 'get'
  })
}

// 新增VIEW
export function addPtParticle(data) {
  return request({
    url: '/dec/ptParticle',
    method: 'post',
    data: data
  })
}

// 修改VIEW
export function updatePtParticle(data) {
  return request({
    url: '/dec/ptParticle',
    method: 'put',
    data: data
  })
}

// 删除VIEW
export function delPtParticle(PrescriptionId) {
  return request({
    url: '/dec/ptParticle/' + PrescriptionId,
    method: 'delete'
  })
}
