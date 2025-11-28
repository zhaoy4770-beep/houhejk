import request from '@/utils/request'

// 查询设备动态采集列表
export function listDeviceDynamicData(query) {
  return request({
    url: '/dec/deviceDynamicData/list',
    method: 'get',
    params: query
  })
}

// 查询设备动态采集详细
export function getDeviceDynamicData(id) {
  return request({
    url: '/dec/deviceDynamicData/' + id,
    method: 'get'
  })
}

// 新增设备动态采集
export function addDeviceDynamicData(data) {
  return request({
    url: '/dec/deviceDynamicData',
    method: 'post',
    data: data
  })
}

// 修改设备动态采集
export function updateDeviceDynamicData(data) {
  return request({
    url: '/dec/deviceDynamicData',
    method: 'put',
    data: data
  })
}

// 删除设备动态采集
export function delDeviceDynamicData(id) {
  return request({
    url: '/dec/deviceDynamicData/' + id,
    method: 'delete'
  })
}
