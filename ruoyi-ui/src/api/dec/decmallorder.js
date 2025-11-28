import request from '@/utils/request'

// 查询配送订单列表
export function listDecmallorder(query) {
  return request({
    url: '/dec/decmallorder/list',
    method: 'get',
    params: query
  })
}

// 查询配送订单详细
export function getDecmallorder(id) {
  return request({
    url: '/dec/decmallorder/' + id,
    method: 'get'
  })
}

// 新增配送订单
export function addDecmallorder(data) {
  return request({
    url: '/dec/decmallorder',
    method: 'post',
    data: data
  })
}

// 修改配送订单
export function updateDecmallorder(data) {
  return request({
    url: '/dec/decmallorder',
    method: 'put',
    data: data
  })
}

// 删除配送订单
export function delDecmallorder(id) {
  return request({
    url: '/dec/decmallorder/' + id,
    method: 'delete'
  })
}
