import request from '@/utils/request'

// 查询打印记录列表
export function listPrintRecord(query) {
  return request({
    url: '/dec/printRecord/list',
    method: 'get',
    params: query
  })
}

// 查询打印记录详细
export function getPrintRecord(id) {
  return request({
    url: '/dec/printRecord/' + id,
    method: 'get'
  })
}

// 新增打印记录
export function addPrintRecord(data) {
  return request({
    url: '/dec/printRecord',
    method: 'post',
    data: data
  })
}

// 修改打印记录
export function updatePrintRecord(data) {
  return request({
    url: '/dec/printRecord',
    method: 'put',
    data: data
  })
}

// 删除打印记录
export function delPrintRecord(id) {
  return request({
    url: '/dec/printRecord/' + id,
    method: 'delete'
  })
}
