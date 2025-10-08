<template>
  <div class="register-container">
    <div class="register-form">
      <div class="register-header">
        <h2>商家注册</h2>
        <p>加入我们的餐饮管理平台</p>
      </div>
      
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="商家名称" prop="businessName">
          <el-input 
            v-model="form.businessName" 
            placeholder="请输入商家名称"
            prefix-icon="Shop"
            size="large"
          />
        </el-form-item>
        <el-form-item label="联系人" prop="contactPerson">
          <el-input 
            v-model="form.contactPerson" 
            placeholder="请输入联系人姓名"
            prefix-icon="User"
            size="large"
          />
        </el-form-item>
        <el-form-item label="联系电话" prop="contactPhone">
          <el-input 
            v-model="form.contactPhone" 
            placeholder="请输入联系电话"
            prefix-icon="Phone"
            size="large"
          />
        </el-form-item>
        <el-form-item label="商家地址" prop="businessAddress">
          <el-input 
            v-model="form.businessAddress" 
            placeholder="请输入详细地址"
            prefix-icon="Location"
            size="large"
          />
        </el-form-item>
        <el-form-item label="商家简介" prop="businessExplain">
          <el-input
            v-model="form.businessExplain"
            type="textarea"
            :rows="3"
            placeholder="请简单介绍您的商家特色(选填)"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="登录密码" prop="password">
          <el-input 
            v-model="form.password" 
            type="password"
            placeholder="请设置登录密码"
            prefix-icon="Lock"
            size="large"
            show-password
          />
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input 
            v-model="form.confirmPassword" 
            type="password"
            placeholder="请再次输入密码"
            prefix-icon="Lock"
            size="large"
            show-password
          />
        </el-form-item>
        <el-form-item label="起送价" prop="starPrice">
          <el-input-number
            v-model="form.starPrice"
            :min="0"
            :precision="2"
            controls-position="right"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="起送价格" prop="starPrice">
          <el-input 
            v-model="form.starPrice" 
            placeholder="请输入起送价格"
            size="large"
          />
        </el-form-item>
        <el-form-item label="配送费" prop="deliveryPrice">
          <el-input 
            v-model="form.deliveryPrice" 
            placeholder="请输入配送费"
            size="large"
          />
        </el-form-item>
        <el-form-item>
          <el-checkbox v-model="form.agreeTerms">
            我已阅读并同意
            <el-link type="primary" href="#" @click.prevent>《服务协议》</el-link>
            和
            <el-link type="primary" href="#" @click.prevent>《隐私政策》</el-link>
          </el-checkbox>
        </el-form-item>
        <el-form-item>
          <el-button 
            type="primary" 
            size="large" 
            style="width: 100%"
            @click="handleRegister"
            :loading="loading"
          >
            立即注册
          </el-button>
        </el-form-item>
        <div class="login-link">
          <span>已有账号？</span>
          <el-link type="primary" @click="$router.push('/login')">立即登录</el-link>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { businessRegister } from '../api/auth'

const router = useRouter()

const loading = ref(false)
const formRef = ref()

const form = reactive({
  businessName: '',
  contactPerson: '',
  contactPhone: '',
  businessAddress: '',
  businessExplain: '',
  password: '',
  confirmPassword: '',
  starPrice: '',
  deliveryPrice: '',
  agreeTerms: false
})

const validatePassword = (rule, value, callback) => {
  if (value === '') {
    callback(new Error('请再次输入密码'))
  } else if (value !== form.password) {
    callback(new Error('两次输入密码不一致'))
  } else {
    callback()
  }
}

const rules = {
  businessName: [
    { required: true, message: '请输入商家名称', trigger: 'blur' },
    { min: 2, max: 50, message: '商家名称长度在 2 到 50 个字符', trigger: 'blur' }
  ],
  contactPerson: [
    { required: true, message: '请输入联系人姓名', trigger: 'blur' }
  ],
  contactPhone: [
    { required: true, message: '请输入联系电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码', trigger: 'blur' }
  ],
  businessAddress: [
    { required: true, message: '请输入商家地址', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在 6 到 20 个字符', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    { validator: validatePassword, trigger: 'blur' }
  ],
  starPrice: [
    { required: true, message: '请输入起送价格', trigger: 'blur' }
  ],
  deliveryPrice: [
    { required: true, message: '请输入配送费', trigger: 'blur' }
  ]
}

const handleRegister = async () => {
  try {
    await formRef.value.validate()
    
    if (!form.agreeTerms) {
      ElMessage.error('请先同意服务协议和隐私政策')
      return
    }
    
    loading.value = true
    
    const registerData = {
      businessName: form.businessName,
      contactPerson: form.contactPerson,
      contactPhone: form.contactPhone,
      businessAddress: form.businessAddress,
      businessExplain: form.businessExplain,
      password: form.password,
      starPrice: parseFloat(form.starPrice),
      deliveryPrice: parseFloat(form.deliveryPrice)
    }
    
    const response = await businessRegister(registerData)
    
    if (response.success) {
      ElMessage.success('注册成功，请登录')
      router.push('/login')
    } else {
      ElMessage.error(response.message || '注册失败')
    }
  } catch (error) {
    ElMessage.error('注册失败：' + error.message)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.register-container {
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
}

.register-form {
  background: white;
  padding: 40px;
  border-radius: 10px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
  width: 500px;
  max-width: 90vw;
}

.register-header {
  text-align: center;
  margin-bottom: 30px;
}

.register-header h2 {
  color: #333;
  margin-bottom: 10px;
}

.register-header p {
  color: #666;
  font-size: 14px;
}

.login-link {
  text-align: center;
  margin-top: 20px;
  font-size: 14px;
  color: #666;
}

.login-link .el-link {
  margin-left: 5px;
}
</style>