import request from '@/utils/request'

// 查询药品信息列表
export function listDrugInfo(query) {
  return request({
    url: '/dec/drugInfo/list',
    method: 'get',
    params: query
  })
}


export function getDrugList(query) {
  return request({
    url: '/dec/drugInfo/getDrugList',
    method: 'get',
    params: query
  })
}
// 查询药品信息详细
export function getDrugInfo(id) {
  return request({
    url: '/dec/drugInfo/' + id,
    method: 'get'
  })
}

// 新增药品信息
export function addDrugInfo(data) {
  return request({
    url: '/dec/drugInfo',
    method: 'post',
    data: data
  })
}

// 修改药品信息
export function updateDrugInfo(data) {
  return request({
    url: '/dec/drugInfo',
    method: 'put',
    data: data
  })
}

// 删除药品信息
export function delDrugInfo(id) {
  return request({
    url: '/dec/drugInfo/' + id,
    method: 'delete'
  })
}
