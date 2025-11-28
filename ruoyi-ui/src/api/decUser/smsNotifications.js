import request from '@/utils/request'

// 查询短信通知列表
export function listSmsNotifications(query) {
  return request({
    url: '/decUser/smsNotifications/list',
    method: 'get',
    params: query
  })
}

// 查询短信通知详细
export function getSmsNotifications(id) {
  return request({
    url: '/decUser/smsNotifications/' + id,
    method: 'get'
  })
}

// 新增短信通知
export function addSmsNotifications(data) {
  return request({
    url: '/decUser/smsNotifications',
    method: 'post',
    data: data
  })
}

// 修改短信通知
export function updateSmsNotifications(data) {
  return request({
    url: '/decUser/smsNotifications',
    method: 'put',
    data: data
  })
}

// 删除短信通知
export function delSmsNotifications(id) {
  return request({
    url: '/decUser/smsNotifications/' + id,
    method: 'delete'
  })
}
