import request from './request'

// 获取菜品列表
export const getFoodList = (businessId, params) => {
  return request.get(`/business/${businessId}/food/list`, { params })
}

// 添加菜品
export const addFood = (businessId, data) => {
  return request.post(`/business/${businessId}/food/add`, data)
}

// 编辑菜品
export const updateFood = (businessId, foodId, data) => {
  return request.put(`/business/${businessId}/food/update/${foodId}`, data)
}

// 删除菜品
export const deleteFood = (businessId, foodId) => {
  return request.delete(`/business/${businessId}/food/delete/${foodId}`)
}

// 获取菜品详情
export const getFoodDetail = (businessId, foodId) => {
  return request.get(`/business/${businessId}/food/detail/${foodId}`)
}