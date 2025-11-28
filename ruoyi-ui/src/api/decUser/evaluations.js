import request from '@/utils/request'

// 查询用户评价，包含物流、药房和疗效的评价信息列表
export function listEvaluations(query) {
  return request({
    url: '/decUser/evaluations/list',
    method: 'get',
    params: query
  })
}

// 查询用户评价，包含物流、药房和疗效的评价信息详细
export function getEvaluations(id) {
  return request({
    url: '/decUser/evaluations/' + id,
    method: 'get'
  })
}

// 新增用户评价，包含物流、药房和疗效的评价信息
export function addEvaluations(data) {
  return request({
    url: '/decUser/evaluations',
    method: 'post',
    data: data
  })
}

// 修改用户评价，包含物流、药房和疗效的评价信息
export function updateEvaluations(data) {
  return request({
    url: '/decUser/evaluations',
    method: 'put',
    data: data
  })
}

// 删除用户评价，包含物流、药房和疗效的评价信息
export function delEvaluations(id) {
  return request({
    url: '/decUser/evaluations/' + id,
    method: 'delete'
  })
}
