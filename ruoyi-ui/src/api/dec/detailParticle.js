import request from '@/utils/request'

// 查询颗粒药材列表
export function listDetailParticle(query) {
  return request({
    url: '/dec/detailParticle/list',
    method: 'get',
    params: query
  })
}

// 查询颗粒药材详细
export function getDetailParticle(PrescriptionId) {
  return request({
    url: '/dec/detailParticle/' + PrescriptionId,
    method: 'get'
  })
}

// 新增颗粒药材
export function addDetailParticle(data) {
  return request({
    url: '/dec/detailParticle',
    method: 'post',
    data: data
  })
}

// 修改颗粒药材
export function updateDetailParticle(data) {
  return request({
    url: '/dec/detailParticle',
    method: 'put',
    data: data
  })
}

// 删除颗粒药材
export function delDetailParticle(PrescriptionId) {
  return request({
    url: '/dec/detailParticle/' + PrescriptionId,
    method: 'delete'
  })
}
