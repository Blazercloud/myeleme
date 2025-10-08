<template>
  <div class="home-container">
    <el-container>
      <el-header>
        <h1>餐饮管理系统 - 前后端分离项目</h1>
        <p>基于Vue3 + ElementPlus + Spring Boot SSM框架</p>
      </el-header>
      
      <el-main>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-card>
              <template #header>
                <div class="card-header">
                  <span>后端服务状态</span>
                </div>
              </template>
              <div class="status-info">
                <p><el-tag type="success">运行中</el-tag> Spring Boot服务</p>
                <p>端口：8080</p>
                <p>状态：正常</p>
              </div>
            </el-card>
          </el-col>
          
          <el-col :span="12">
            <el-card>
              <template #header>
                <div class="card-header">
                  <span>前端服务状态</span>
                </div>
              </template>
              <div class="status-info">
                <p><el-tag type="success">运行中</el-tag> Vue3 + ElementPlus</p>
                <p>端口：5173</p>
                <p>状态：正常</p>
              </div>
            </el-card>
          </el-col>
        </el-row>
        
        <el-divider></el-divider>
        
        <el-row>
          <el-col :span="24">
            <el-card>
              <template #header>
                <div class="card-header">
                  <span>功能测试</span>
                </div>
              </template>
              <div class="test-section">
                <el-button type="primary" @click="testAdminLogin">测试管理员登录</el-button>
                <el-button @click="testBusinessRegister">测试商家注册</el-button>
                <el-button @click="testFoodList">测试菜品列表</el-button>
              </div>
              
              <div v-if="testResult" class="result-section">
                <h4>测试结果：</h4>
                <pre>{{ testResult }}</pre>
              </div>
            </el-card>
          </el-col>
        </el-row>
        
        <el-divider></el-divider>
        
        <el-row>
          <el-col :span="24">
            <el-card>
              <template #header>
                <div class="card-header">
                  <span>项目架构说明</span>
                </div>
              </template>
              <div class="architecture-info">
                <h4>前端技术栈：</h4>
                <ul>
                  <li>Vue 3.5.18 - 响应式框架</li>
                  <li>ElementPlus - UI组件库</li>
                  <li>Vite - 构建工具</li>
                  <li>Pinia - 状态管理</li>
                  <li>Vue Router - 路由管理</li>
                </ul>
                
                <h4>后端技术栈：</h4>
                <ul>
                  <li>Spring Boot 3.4.0 - 应用框架</li>
                  <li>Spring MVC - Web框架</li>
                  <li>MyBatis - ORM框架</li>
                  <li>MySQL 8.0 - 数据库</li>
                  <li>Tomcat - Web服务器</li>
                </ul>
                
                <h4>核心功能模块：</h4>
                <ul>
                  <li>管理员管理 - 登录、商家管理</li>
                  <li>商家管理 - 注册、登录、菜品管理</li>
                  <li>菜品管理 - 增删改查</li>
                  <li>用户管理 - 用户信息管理</li>
                </ul>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { adminLogin, businessRegister } from '../api/auth'
import request from '../api/request'

const testResult = ref('')

const testAdminLogin = async () => {
  try {
    const response = await adminLogin({
      username: 'admin',
      password: '123456'
    })
    
    testResult.value = JSON.stringify(response, null, 2)
    ElMessage.success('管理员登录测试成功')
  } catch (error) {
    testResult.value = `错误：${error.message}`
    ElMessage.error('管理员登录测试失败')
  }
}

const testBusinessRegister = async () => {
  try {
    const response = await businessRegister({
      businessName: '测试商家',
      password: '123456',
      businessAddress: '测试地址',
      businessExplain: '这是一个测试商家',
      starPrice: 20,
      deliveryPrice: 5
    })
    
    testResult.value = JSON.stringify(response, null, 2)
    ElMessage.success('商家注册测试成功')
  } catch (error) {
    testResult.value = `错误：${error.message}`
    ElMessage.error('商家注册测试失败')
  }
}

const testFoodList = async () => {
  try {
    // 先测试商家登录，获取token
    const loginResponse = await request.post('/business/login', {
      businessName: '万家饺子',
      password: '123456'
    })
    
    if (loginResponse.success) {
      // 使用获取到的token测试菜品列表
      const foodResponse = await request.get('/business/10001/food/list', {
        params: { page: 1, size: 10 }
      })
      
      testResult.value = JSON.stringify(foodResponse, null, 2)
      ElMessage.success('菜品列表测试成功')
    } else {
      testResult.value = `商家登录失败: ${loginResponse.message}`
      ElMessage.error('菜品列表测试失败')
    }
  } catch (error) {
    testResult.value = `错误：${error.message}`
    ElMessage.error('菜品列表测试失败')
  }
}
</script>

<style scoped>
.home-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.status-info p {
  margin: 8px 0;
}

.test-section {
  margin-bottom: 20px;
}

.result-section {
  margin-top: 20px;
  padding: 15px;
  background-color: #f5f5f5;
  border-radius: 4px;
}

.result-section pre {
  margin: 0;
  white-space: pre-wrap;
  word-wrap: break-word;
}

.architecture-info h4 {
  margin-top: 15px;
  margin-bottom: 10px;
}

.architecture-info ul {
  margin-left: 20px;
}

.architecture-info li {
  margin: 5px 0;
}
</style>