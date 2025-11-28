import request from '@/utils/request'

// 查询开单记录列表
export function listBilladd(query) {
  return request({
    url: '/people/billadd/list',
    method: 'get',
    params: query
  })
}

// 查询开单记录详细
export function getBilladd(id) {
  return request({
    url: '/people/billadd/' + id,
    method: 'get'
  })
}

// 新增开单记录
export function addBilladd(data) {
  return request({
    url: '/people/billadd',
    method: 'post',
    data: data
  })
}

// 修改开单记录
export function updateBilladd(data) {
  return request({
    url: '/people/billadd',
    method: 'put',
    data: data
  })
}

// 删除开单记录
export function delBilladd(id) {
  return request({
    url: '/people/billadd/' + id,
    method: 'delete'
  })
}
