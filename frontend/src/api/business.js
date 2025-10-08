import request from './request'

// 获取商家列表
export const getBusinessList = (params) => {
  return request.get('/admin/business/list', { params })
}

// 添加商家
export const addBusiness = (data) => {
  return request.post('/admin/business/add', data)
}

// 编辑商家
export const updateBusiness = (data) => {
  return request.put('/admin/business/update', data)
}

// 删除商家
export const deleteBusiness = (businessId) => {
  return request.delete(`/admin/business/delete/${businessId}`)
}

// 获取商家详情
export const getBusinessDetail = (businessId) => {
  return request.get(`/business/detail/${businessId}`)
}