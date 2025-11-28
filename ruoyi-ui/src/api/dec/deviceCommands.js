import request from '@/utils/request'

// 查询设备指令列表
export function listDeviceCommands(query) {
  return request({
    url: '/dec/deviceCommands/list',
    method: 'get',
    params: query
  })
}

// 查询空闲煎药机设备列表
export function freeDeviceList(query) {
  return request({
    url: '/dec/deviceCommands/freeDeviceList',
    method: 'post',
    data: query
  })
}

// 查询设备指令详细
export function getDeviceCommands(id) {
  return request({
    url: '/dec/deviceCommands/' + id,
    method: 'get'
  })
}

// 新增设备指令
export function addDeviceCommands(data) {
  return request({
    url: '/dec/deviceCommands',
    method: 'post',
    data: data
  })
}

// 修改设备指令
export function updateDeviceCommands(data) {
  return request({
    url: '/dec/deviceCommands',
    method: 'put',
    data: data
  })
}

// 删除设备指令
export function delDeviceCommands(id) {
  return request({
    url: '/dec/deviceCommands/' + id,
    method: 'delete'
  })
}
