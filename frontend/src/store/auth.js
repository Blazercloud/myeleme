import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useAuthStore = defineStore('auth', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userRole = ref(localStorage.getItem('userRole') || '')
  const userInfo = ref(JSON.parse(localStorage.getItem('userInfo') || '{}'))

  const setToken = (newToken) => {
    token.value = newToken
    localStorage.setItem('token', newToken)
  }

  const setUserRole = (role) => {
    userRole.value = role
    localStorage.setItem('userRole', role)
  }

  const setUserInfo = (info) => {
    userInfo.value = info
    localStorage.setItem('userInfo', JSON.stringify(info))
  }

  const logout = () => {
    token.value = ''
    userRole.value = ''
    userInfo.value = {}
    localStorage.removeItem('token')
    localStorage.removeItem('userRole')
    localStorage.removeItem('userInfo')
  }

  const isAuthenticated = () => {
    return !!token.value
  }

  const hasRole = (role) => {
    return userRole.value === role
  }

  return {
    token,
    userRole,
    userInfo,
    setToken,
    setUserRole,
    setUserInfo,
    logout,
    isAuthenticated,
    hasRole
  }
})