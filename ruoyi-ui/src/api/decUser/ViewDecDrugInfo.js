import request from '@/utils/request'

// 查询药材视图列表
export function listViewDecDrugInfo(query) {
  return request({
    url: '/decUser/ViewDecDrugInfo/list',
    method: 'get',
    params: query
  })
}

// 查询药材视图详细
export function getViewDecDrugInfo(id) {
  return request({
    url: '/decUser/ViewDecDrugInfo/' + id,
    method: 'get'
  })
}

// 新增药材视图
export function addViewDecDrugInfo(data) {
  return request({
    url: '/decUser/ViewDecDrugInfo',
    method: 'post',
    data: data
  })
}

// 修改药材视图
export function updateViewDecDrugInfo(data) {
  return request({
    url: '/decUser/ViewDecDrugInfo',
    method: 'put',
    data: data
  })
}

// 删除药材视图
export function delViewDecDrugInfo(id) {
  return request({
    url: '/decUser/ViewDecDrugInfo/' + id,
    method: 'delete'
  })
}
