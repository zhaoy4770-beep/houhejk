import request from '@/utils/request'

// 查询邮政接口返回参数列表
export function listDevResponseData(query) {
  return request({
    url: '/dec/devResponseData/list',
    method: 'get',
    params: query
  })
}

// 查询邮政接口返回参数详细
export function getDevResponseData(id) {
  return request({
    url: '/dec/devResponseData/' + id,
    method: 'get'
  })
}

// 新增邮政接口返回参数
export function addDevResponseData(data) {
  return request({
    url: '/dec/devResponseData',
    method: 'post',
    data: data
  })
}

// 修改邮政接口返回参数
export function updateDevResponseData(data) {
  return request({
    url: '/dec/devResponseData',
    method: 'put',
    data: data
  })
}

// 删除邮政接口返回参数
export function delDevResponseData(id) {
  return request({
    url: '/dec/devResponseData/' + id,
    method: 'delete'
  })
}
