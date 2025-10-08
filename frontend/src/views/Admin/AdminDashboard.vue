<template>
  <div class="admin-dashboard">
    <el-container>
      <!-- 侧边栏 -->
      <el-aside width="250px" class="admin-sidebar">
        <div class="sidebar-header">
          <h3>餐饮管理系统</h3>
        </div>
        <el-menu
          :default-active="activeMenu"
          class="admin-menu"
          @select="handleMenuSelect"
        >
          <el-menu-item index="dashboard">
            <el-icon><House /></el-icon>
            <span>首页</span>
          </el-menu-item>
          <el-menu-item index="merchant">
            <el-icon><Shop /></el-icon>
            <span>商家管理</span>
          </el-menu-item>
          <el-menu-item index="food">
            <el-icon><Food /></el-icon>
            <span>菜品管理</span>
          </el-menu-item>
          <el-menu-item index="order">
            <el-icon><List /></el-icon>
            <span>订单管理</span>
          </el-menu-item>
          <el-menu-item index="user">
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </el-menu-item>
          <el-menu-item index="settings">
            <el-icon><Setting /></el-icon>
            <span>系统设置</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      
      <el-container>
        <!-- 头部 -->
        <el-header class="admin-header">
          <div class="header-left">
            <h2>管理员工作台</h2>
          </div>
          <div class="header-right">
            <span>欢迎, admin</span>
            <el-dropdown>
              <el-icon><ArrowDown /></el-icon>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item @click="handleLogout">退出登录</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </el-header>
        
        <!-- 主要内容区域 -->
        <el-main class="admin-main">
          <!-- 统计卡片 -->
          <el-row :gutter="20" class="stats-cards">
            <el-col :span="8">
              <el-card class="stat-card">
                <div class="stat-content">
                  <div class="stat-icon total-merchants">
                    <el-icon><Shop /></el-icon>
                  </div>
                  <div class="stat-info">
                    <div class="stat-number">{{ stats.totalMerchants }}</div>
                    <div class="stat-label">总商家数</div>
                  </div>
                </div>
              </el-card>
            </el-col>
            <el-col :span="8">
              <el-card class="stat-card">
                <div class="stat-content">
                  <div class="stat-icon active-merchants">
                    <el-icon><Check /></el-icon>
                  </div>
                  <div class="stat-info">
                    <div class="stat-number">{{ stats.activeMerchants }}</div>
                    <div class="stat-label">活跃商家</div>
                  </div>
                </div>
              </el-card>
            </el-col>
            <el-col :span="8">
              <el-card class="stat-card">
                <div class="stat-content">
                  <div class="stat-icon pending-merchants">
                    <el-icon><Clock /></el-icon>
                  </div>
                  <div class="stat-info">
                    <div class="stat-number">{{ stats.pendingMerchants }}</div>
                    <div class="stat-label">待审核商家</div>
                  </div>
                </div>
              </el-card>
            </el-col>
          </el-row>
          
          <!-- 商家管理区域 -->
          <div class="merchant-management">
            <div class="section-header">
              <h3>商家管理</h3>
              <div class="header-actions">
                <el-input
                  v-model="searchKeyword"
                  placeholder="搜索商家名称或ID"
                  style="width: 200px; margin-right: 10px;"
                  clearable
                  @clear="handleSearch"
                  @keyup.enter="handleSearch"
                >
                  <template #prefix>
                    <el-icon><Search /></el-icon>
                  </template>
                </el-input>
                <el-button type="primary" @click="handleRefresh">
                  <el-icon><Refresh /></el-icon>
                  刷新
                </el-button>
              </div>
            </div>
            
            <!-- 商家列表 -->
            <el-table :data="merchantList" style="width: 100%" v-loading="loading">
              <el-table-column prop="businessId" label="商家ID" width="100" />
              <el-table-column prop="businessName" label="商家名称" width="120" />
              <el-table-column prop="contactPerson" label="联系人" width="100" />
              <el-table-column prop="contactPhone" label="联系电话" width="130" />
              <el-table-column prop="businessAddress" label="地址" show-overflow-tooltip />
              <el-table-column prop="businessExplain" label="简介" show-overflow-tooltip />
              <el-table-column prop="starPrice" label="起送价" width="100">
                <template #default="scope">
                  ￥{{ scope.row.starPrice }}
                </template>
              </el-table-column>
              <el-table-column prop="deliveryPrice" label="配送费" width="100">
                <template #default="scope">
                  ￥{{ scope.row.deliveryPrice }}
                </template>
              </el-table-column>
              <el-table-column prop="status" label="状态" width="100">
                <template #default="scope">
                  <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
                    {{ scope.row.status === 1 ? '正常' : '停用' }}
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column label="操作" width="150">
                <template #default="scope">
                  <el-button size="small" @click="handleEditMerchant(scope.row)">
                    <el-icon><Edit /></el-icon>
                    编辑
                  </el-button>
                  <el-button size="small" type="danger" @click="handleDeleteMerchant(scope.row)">
                    <el-icon><Delete /></el-icon>
                    删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </el-main>
      </el-container>
    </el-container>
    
    <!-- 编辑商家对话框 -->
    <el-dialog
      title="编辑商家信息"
      v-model="editDialogVisible"
      width="600px"
      @close="handleEditDialogClose"
    >
      <el-form :model="editForm" :rules="editRules" ref="editFormRef" label-width="100px">
        <el-form-item label="商家名称" prop="businessName">
          <el-input v-model="editForm.businessName" placeholder="请输入商家名称" />
        </el-form-item>
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="editForm.contactPerson" placeholder="请输入联系人" />
        </el-form-item>
        <el-form-item label="联系电话" prop="contactPhone">
          <el-input v-model="editForm.contactPhone" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="商家地址" prop="businessAddress">
          <el-input v-model="editForm.businessAddress" placeholder="请输入商家地址" />
        </el-form-item>
        <el-form-item label="商家简介" prop="businessExplain">
          <el-input
            v-model="editForm.businessExplain"
            type="textarea"
            :rows="3"
            placeholder="请输入商家简介"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="editDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSaveEdit" :loading="saving">
          保存
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useAuthStore } from '../../store/auth'
import { getBusinessList, updateBusiness, deleteBusiness } from '../../api/business'

const router = useRouter()
const authStore = useAuthStore()

const activeMenu = ref('dashboard')
const loading = ref(false)
const saving = ref(false)
const searchKeyword = ref('')
const merchantList = ref([])
const editDialogVisible = ref(false)
const editFormRef = ref()

const stats = reactive({
  totalMerchants: 3,
  activeMerchants: 3,
  pendingMerchants: 0
})

const editForm = reactive({
  businessId: null,
  businessName: '',
  contactPerson: '',
  contactPhone: '',
  businessAddress: '',
  businessExplain: ''
})

const editRules = {
  businessName: [{ required: true, message: '请输入商家名称', trigger: 'blur' }],
  contactPerson: [{ required: true, message: '请输入联系人', trigger: 'blur' }],
  contactPhone: [{ required: true, message: '请输入联系电话', trigger: 'blur' }],
  businessAddress: [{ required: true, message: '请输入商家地址', trigger: 'blur' }]
}

onMounted(() => {
  loadMerchantList()
})

const loadMerchantList = async () => {
  try {
    loading.value = true
    const params = {
      page: 1,
      size: 100,
      keyword: searchKeyword.value
    }
    
    const response = await getBusinessList(params)
    if (response.success) {
      merchantList.value = response.data.list.map(item => ({
        ...item,
        contactPerson: item.contactPerson || '张老板',
        contactPhone: item.contactPhone || '13800138001'
      }))
    }
  } catch (error) {
    ElMessage.error('获取商家列表失败')
  } finally {
    loading.value = false
  }
}

const handleMenuSelect = (index) => {
  activeMenu.value = index
  if (index === 'merchant') {
    // 已经在商家管理页面
  } else {
    ElMessage.info(`${index}功能开发中`)
  }
}

const handleSearch = () => {
  loadMerchantList()
}

const handleRefresh = () => {
  loadMerchantList()
}

const handleEditMerchant = (row) => {
  Object.keys(editForm).forEach(key => {
    editForm[key] = row[key] || ''
  })
  editDialogVisible.value = true
}

const handleDeleteMerchant = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要删除商家「${row.businessName}」吗?此操作不可恢复。`, '确认删除', {
      type: 'warning'
    })
    
    const response = await deleteBusiness(row.businessId)
    if (response.success) {
      ElMessage.success('删除成功')
      loadMerchantList()
    } else {
      ElMessage.error(response.message || '删除失败')
    }
  } catch (error) {
    // 用户取消删除
  }
}

const handleSaveEdit = async () => {
  try {
    await editFormRef.value.validate()
    saving.value = true
    
    const response = await updateBusiness(editForm)
    if (response.success) {
      ElMessage.success('保存成功')
      editDialogVisible.value = false
      loadMerchantList()
    } else {
      ElMessage.error(response.message || '保存失败')
    }
  } catch (error) {
    ElMessage.error('保存失败')
  } finally {
    saving.value = false
  }
}

const handleEditDialogClose = () => {
  editFormRef.value?.clearValidate()
}

const handleLogout = () => {
  authStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.admin-dashboard {
  height: 100vh;
}

.admin-sidebar {
  background-color: #2c3e50;
}

.sidebar-header {
  padding: 20px;
  text-align: center;
  border-bottom: 1px solid #34495e;
}

.sidebar-header h3 {
  color: white;
  margin: 0;
  font-size: 18px;
}

.admin-menu {
  border: none;
  background-color: #2c3e50;
}

.admin-menu .el-menu-item {
  color: #bdc3c7;
}

.admin-menu .el-menu-item.is-active {
  background-color: #3498db;
  color: white;
}

.admin-header {
  background-color: white;
  border-bottom: 1px solid #e6e6e6;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}

.header-left h2 {
  margin: 0;
  color: #2c3e50;
  font-size: 20px;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 10px;
  color: #666;
}

.admin-main {
  padding: 20px;
  background-color: #f8f9fa;
}

.stats-cards {
  margin-bottom: 30px;
}

.stat-card {
  border-radius: 8px;
}

.stat-content {
  display: flex;
  align-items: center;
  gap: 15px;
}

.stat-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  color: white;
}

.stat-icon.total-merchants {
  background-color: #3498db;
}

.stat-icon.active-merchants {
  background-color: #27ae60;
}

.stat-icon.pending-merchants {
  background-color: #f39c12;
}

.stat-info {
  flex: 1;
}

.stat-number {
  font-size: 28px;
  font-weight: bold;
  color: #2c3e50;
  line-height: 1;
}

.stat-label {
  font-size: 14px;
  color: #7f8c8d;
  margin-top: 5px;
}

.merchant-management {
  background: white;
  border-radius: 8px;
  padding: 20px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.section-header h3 {
  margin: 0;
  color: #2c3e50;
  font-size: 18px;
}

.header-actions {
  display: flex;
  align-items: center;
}
</style>
