<template>
  <div class="login-container">
    <div class="login-form">
      <div class="login-header">
        <h2>餐饮管理系统</h2>
        <p>欢迎登录</p>
      </div>
      
      <!-- 用户类型选择 -->
      <div class="user-type-selector">
        <div 
          class="user-type-btn" 
          :class="{ active: activeTab === 'admin' }"
          @click="activeTab = 'admin'"
        >
          <el-icon><User /></el-icon>
          <span>管理员</span>
        </div>
        <div 
          class="user-type-btn" 
          :class="{ active: activeTab === 'merchant' }"
          @click="activeTab = 'merchant'"
        >
          <el-icon><Shop /></el-icon>
          <span>商家</span>
        </div>
      </div>
      
      <!-- 管理员登录表单 -->
      <div v-if="activeTab === 'admin'" class="login-form-content">
        <el-form :model="adminForm" :rules="adminRules" ref="adminFormRef">
          <el-form-item prop="username">
            <el-input 
              v-model="adminForm.username" 
              placeholder="请输入管理员用户名"
              prefix-icon="User"
              size="large"
            />
          </el-form-item>
          <el-form-item prop="password">
            <el-input 
              v-model="adminForm.password" 
              type="password"
              placeholder="请输入密码"
              prefix-icon="Lock"
              size="large"
              show-password
            />
          </el-form-item>
          <el-form-item>
            <el-button 
              type="primary" 
              size="large" 
              style="width: 100%"
              @click="handleAdminLogin"
              :loading="loading"
            >
              登录
            </el-button>
          </el-form-item>
        </el-form>
      </div>
      
      <!-- 商家登录表单 -->
      <div v-if="activeTab === 'merchant'" class="login-form-content">
        <el-form :model="merchantForm" :rules="merchantRules" ref="merchantFormRef">
          <el-form-item prop="businessName">
            <el-input 
              v-model="merchantForm.businessName" 
              placeholder="请输入商家名称"
              prefix-icon="User"
              size="large"
            />
          </el-form-item>
          <el-form-item prop="password">
            <el-input 
              v-model="merchantForm.password" 
              type="password"
              placeholder="请输入密码"
              prefix-icon="Lock"
              size="large"
              show-password
            />
          </el-form-item>
          <el-form-item>
            <el-button 
              type="primary" 
              size="large" 
              style="width: 100%"
              @click="handleMerchantLogin"
              :loading="loading"
            >
              登录
            </el-button>
          </el-form-item>
          <div class="register-link">
            <span>还没有账号？</span>
            <el-link type="primary" @click="$router.push('/register')">商家注册</el-link>
          </div>
        </el-form>
      </div>
      
      <!-- 演示账号 -->
      <div class="demo-accounts">
        <div class="demo-title">演示账号:</div>
        <div class="demo-item">
          <span class="demo-label">管理员:</span>
          <span class="demo-account">admin / 123456</span>
        </div>
        <div class="demo-item">
          <span class="demo-label">商家:</span>
          <span class="demo-account">肯德基 / 123456</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useAuthStore } from '../store/auth'
import { adminLogin, businessLogin } from '../api/auth'

const router = useRouter()
const authStore = useAuthStore()

const activeTab = ref('admin')
const loading = ref(false)

const adminFormRef = ref()
const merchantFormRef = ref()

const adminForm = reactive({
  username: '',
  password: ''
})

const merchantForm = reactive({
  businessName: '',
  password: ''
})

const adminRules = {
  username: [{ required: true, message: '请输入管理员账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const merchantRules = {
  businessName: [{ required: true, message: '请输入商家名称', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const handleAdminLogin = async () => {
  try {
    await adminFormRef.value.validate()
    loading.value = true
    
    const response = await adminLogin(adminForm)
    
    if (response.success) {
      authStore.setToken(response.data.token)
      authStore.setUserRole('admin')
      authStore.setUserInfo(response.data.adminInfo)
      
      ElMessage.success('登录成功')
      router.push('/admin')
    } else {
      ElMessage.error(response.message || '登录失败')
    }
  } catch (error) {
    ElMessage.error('登录失败：' + error.message)
  } finally {
    loading.value = false
  }
}

const handleMerchantLogin = async () => {
  try {
    await merchantFormRef.value.validate()
    loading.value = true
    
    // 使用商家名称进行登录
    const loginData = {
      businessName: merchantForm.businessName,
      password: merchantForm.password
    }
    
    const response = await businessLogin(loginData)
    
    if (response.success) {
      authStore.setToken(response.data.token)
      authStore.setUserRole('merchant')
      authStore.setUserInfo(response.data.businessInfo)
      
      ElMessage.success('登录成功')
      router.push('/merchant')
    } else {
      ElMessage.error(response.message || '登录失败')
    }
  } catch (error) {
    ElMessage.error('登录失败：' + error.message)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  background: linear-gradient(135deg, #e3f2fd 0%, #ffffff 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.login-form {
  background: white;
  padding: 40px;
  border-radius: 12px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
  width: 450px;
  max-width: 90vw;
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
}

.login-header h2 {
  color: #333;
  margin-bottom: 8px;
  font-size: 24px;
  font-weight: 600;
}

.login-header p {
  color: #666;
  font-size: 16px;
  margin: 0;
}

.user-type-selector {
  display: flex;
  margin-bottom: 30px;
  background: #f5f5f5;
  border-radius: 8px;
  padding: 4px;
}

.user-type-btn {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 12px;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.3s ease;
  font-size: 14px;
  color: #666;
  gap: 6px;
}

.user-type-btn.active {
  background: white;
  color: #409eff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.user-type-btn:hover {
  color: #409eff;
}

.login-form-content {
  margin-bottom: 20px;
}

.register-link {
  text-align: center;
  margin-top: 20px;
  font-size: 14px;
  color: #666;
}

.register-link .el-link {
  margin-left: 5px;
}

.demo-accounts {
  background: #f8f9fa;
  border-radius: 8px;
  padding: 16px;
  margin-top: 20px;
  border: 1px solid #e9ecef;
}

.demo-title {
  font-size: 14px;
  color: #666;
  margin-bottom: 8px;
  font-weight: 500;
}

.demo-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
  font-size: 13px;
}

.demo-label {
  color: #666;
}

.demo-account {
  color: #333;
  font-weight: 500;
}

.demo-item:last-child {
  margin-bottom: 0;
}
</style>