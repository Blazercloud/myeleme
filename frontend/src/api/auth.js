import request from './request'

// 管理员登录
export const adminLogin = (data) => {
  return request.post('/admin/login', data)
}

// 商家登录
export const businessLogin = (data) => {
  return request.post('/business/login', data)
}

// 商家注册
export const businessRegister = (data) => {
  return request.post('/business/register', data)
}

// 用户登录
export const userLogin = (data) => {
  return request.post('/user/login', data)
}