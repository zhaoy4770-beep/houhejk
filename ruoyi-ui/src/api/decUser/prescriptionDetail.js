import request from '@/utils/request'

// 查询处方详情列表
export function listPrescriptionDetail(query) {
  return request({
    url: '/dec/prescriptionDetail/list',
    method: 'get',
    params: query
  })
}

// 查询处方详情列表
export function listNewPrescriptionDetail(query) {
  return request({
    url: '/dec/prescriptionDetail/listNew',
    method: 'get',
    params: query
  })
}

// 查询处方详情详细
export function getPrescriptionDetail(id) {
  return request({
    url: '/dec/prescriptionDetail/' + id,
    method: 'get'
  })
}

// 查询处方详情详细
export function getPrescriptionDrug(query) {
  return request({
    url: '/dec/prescriptionDrug/list',
    method: 'get',
    params: query
  })
}

// 查询处方详情详细
export function kflistNewPrescriptionDrug(query) {
  return request({
    url: '/dec/prescriptionDrug/kflistNew',
    method: 'get',
    params: query
  })
}

// 查询处方详情详细
export function getlistNewPrescriptionDrug(query) {
  return request({
    url: '/dec/prescriptionDrug/listNew',
    method: 'get',
    params: query
  })
}

// 新增处方详情
export function addPrescriptionDetail(data) {
  return request({
    url: '/dec/prescriptionDetail',
    method: 'post',
    data: data
  })
}

// 修改处方详情
export function updatePrescriptionDetail(data) {
  return request({
    url: '/dec/prescriptionDetail',
    method: 'put',
    data: data
  })
}

// 处方配药
export function updateDispensStatus(data) {
  return request({
    url: '/dec/prescriptionDetail/dispens',
    method: 'post',
    data: data
  })
}

// 处方核对
export function updateCheckStatus(data) {
  return request({
    url: '/dec/prescriptionDetail/check',
    method: 'post',
    data: data
  })
}
// 处方泡药
export function updateSoakStatus(data) {
  return request({
    url: '/dec/prescriptionDetail/soak',
    method: 'post',
    data: data
  })
}

// 处方煎煮
export function updateDecoctStatus(data) {
  return request({
    url: '/dec/prescriptionDetail/decoct',
    method: 'post',
    data: data
  })
}
// 处方确认
export function updateConfirmationStatus(data) {
  return request({
    url: '/dec/prescriptionDetail/confirmation',
    method: 'post',
    data: data
  })
}
// 批量确认   
export function updateConfirmationStatusList(data) {
  return request({
    url: '/dec/prescriptionDetail/confirmationList',
    method: 'post',
    data: data
  })
}

// 删除处方详情
export function delPrescriptionDetail(id) {
  return request({
    url: '/dec/prescriptionDetail/' + id,
    method: 'delete'
  })
}

// 查询物流信息
export function listLuyouCX(query) {
  return request({
    url: '/dec/decmallorder/luyouCX',
    method: 'get',
    params: query
  })
}

// 查询近七日常用药品
export function listCommonlyMedicinal(query) {
  return request({
    url: '/dec/prescriptionDrug/commonlyMedicinal',
    method: 'get',
    params: query
  })
}

// 药房作废
export function drugRepercussion(data) {
  return request({
    url: '/dec/prescriptionDetail/drugRepercussion',
    method: 'post',
    data: data
  })
}

// 查询大屏数据
export function largeScreen() {
  return request({
    url: '/dec/prescriptionDrug/largeScreen',
    method: 'get'
  })
}


// 财务对账详情查询
export function financialReconciliation(query) {
  return request({
    url: '/dec/prescriptionDetail/financialReconciliation',
    method: 'get',
    params: query
  })
}