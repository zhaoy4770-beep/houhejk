import request from '@/utils/request'

// 查询用户收货地址列表
export function listUserReceiveAddress(query) {
  return request({
    url: '/decUser/userReceiveAddress/list',
    method: 'get',
    params: query
  })
}

// 查询用户收货地址详细
export function getUserReceiveAddress(id) {
  return request({
    url: '/decUser/userReceiveAddress/' + id,
    method: 'get'
  })
}

// 新增用户收货地址
export function addUserReceiveAddress(data) {
  return request({
    url: '/decUser/userReceiveAddress',
    method: 'post',
    data: data
  })
}

// 修改用户收货地址
export function updateUserReceiveAddress(data) {
  return request({
    url: '/decUser/userReceiveAddress',
    method: 'put',
    data: data
  })
}

// 删除用户收货地址
export function delUserReceiveAddress(id) {
  return request({
    url: '/decUser/userReceiveAddress/' + id,
    method: 'delete'
  })
}

// 修改用户收货地址
export function updateUserReceiveAddressList(data,deliveryMethod,shipper) {
  return request({
    url: '/decUser/userReceiveAddress/list?deliveryMethod='+deliveryMethod+'&shipper='+shipper,
    method: 'put',
    data: data
  })
}