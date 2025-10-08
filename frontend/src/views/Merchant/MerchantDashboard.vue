<template>
  <div class="merchant-dashboard">
    <el-container>
      <!-- 头部 -->
      <el-header class="merchant-header">
        <div class="header-left">
          <h2>商家工作台 {{ businessInfo.businessName || businessInfo.business_name }}</h2>
        </div>
        <div class="header-right">
          <span>欢迎, {{ businessInfo.contactPerson || '张老板' }}</span>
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
      <el-main class="merchant-main">
        <!-- 统计卡片 -->
        <el-row :gutter="20" class="stats-cards">
          <el-col :span="6">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-icon total-food">
                  <el-icon><Food /></el-icon>
                </div>
                <div class="stat-info">
                  <div class="stat-number">{{ stats.totalFood }}</div>
                  <div class="stat-label">总菜品数</div>
                </div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-icon on-sale-food">
                  <el-icon><Check /></el-icon>
                </div>
                <div class="stat-info">
                  <div class="stat-number">{{ stats.onSaleFood }}</div>
                  <div class="stat-label">在售菜品</div>
                </div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-icon avg-price">
                  <el-icon><Money /></el-icon>
                </div>
                <div class="stat-info">
                  <div class="stat-number">¥{{ stats.avgPrice }}</div>
                  <div class="stat-label">平均价格</div>
                </div>
              </div>
            </el-card>
          </el-col>
          <el-col :span="6">
            <el-card class="stat-card">
              <div class="stat-content">
                <div class="stat-icon max-price">
                  <el-icon><TrendCharts /></el-icon>
                </div>
                <div class="stat-info">
                  <div class="stat-number">¥{{ stats.maxPrice }}</div>
                  <div class="stat-label">最高价格</div>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>
        
        <!-- 菜品管理区域 -->
        <div class="food-management">
          <div class="section-header">
            <h3>菜品管理</h3>
            <div class="header-actions">
              <el-input
                v-model="searchKeyword"
                placeholder="搜索菜品名称"
                style="width: 200px; margin-right: 10px;"
                clearable
                @clear="handleSearch"
                @keyup.enter="handleSearch"
              >
                <template #prefix>
                  <el-icon><Search /></el-icon>
                </template>
              </el-input>
              <el-button type="primary" @click="handleAddFood">
                <el-icon><Plus /></el-icon>
                添加菜品
              </el-button>
              <el-button @click="handleRefresh">
                <el-icon><Refresh /></el-icon>
                刷新
              </el-button>
            </div>
          </div>
          
          <!-- 菜品列表 -->
          <el-table :data="foodList" style="width: 100%" v-loading="loading">
            <el-table-column prop="foodId" label="菜品ID" width="100" />
            <el-table-column prop="foodName" label="菜品名称" width="150" />
            <el-table-column prop="description" label="菜品介绍" show-overflow-tooltip />
            <el-table-column prop="price" label="价格" width="100">
              <template #default="scope">
                ¥{{ scope.row.price }}
              </template>
            </el-table-column>
            <el-table-column prop="image" label="菜品图片" width="120">
              <template #default="scope">
                <span v-if="scope.row.image && scope.row.image !== 'FAILED'">
                  <el-image 
                    :src="scope.row.image" 
                    style="width: 50px; height: 50px;"
                    fit="cover"
                  />
                </span>
                <span v-else class="image-failed">FAILED</span>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="150">
              <template #default="scope">
                <el-button size="small" @click="handleEditFood(scope.row)">
                  <el-icon><Edit /></el-icon>
                  编辑
                </el-button>
                <el-button size="small" type="danger" @click="handleDeleteFood(scope.row)">
                  <el-icon><Delete /></el-icon>
                  删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-main>
    </el-container>
    
    <!-- 添加菜品对话框 -->
    <el-dialog
      title="添加菜品"
      v-model="addDialogVisible"
      width="600px"
      @close="handleAddDialogClose"
    >
      <el-form :model="addForm" :rules="addRules" ref="addFormRef" label-width="100px">
        <el-form-item label="菜品名称" prop="foodName">
          <el-input v-model="addForm.foodName" placeholder="请输入菜品名称" />
        </el-form-item>
        <el-form-item label="菜品介绍" prop="description">
          <el-input
            v-model="addForm.description"
            type="textarea"
            :rows="3"
            placeholder="请输入菜品介绍"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="菜品价格" prop="price">
          <el-input-number
            v-model="addForm.price"
            :min="0.01"
            :precision="2"
            controls-position="right"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="菜品图片" prop="image">
          <el-input 
            v-model="addForm.image" 
            placeholder="请输入图片URL (可选)"
          />
          <div class="form-tip">
            提示: 可以输入网络图片地址, 或留空使用默认图片
          </div>
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="addDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSaveAdd" :loading="saving">
          添加
        </el-button>
      </template>
    </el-dialog>
    
    <!-- 编辑菜品对话框 -->
    <el-dialog
      title="编辑菜品"
      v-model="editDialogVisible"
      width="600px"
      @close="handleEditDialogClose"
    >
      <el-form :model="editForm" :rules="editRules" ref="editFormRef" label-width="100px">
        <el-form-item label="菜品名称" prop="foodName">
          <el-input v-model="editForm.foodName" placeholder="请输入菜品名称" />
        </el-form-item>
        <el-form-item label="菜品介绍" prop="description">
          <el-input
            v-model="editForm.description"
            type="textarea"
            :rows="3"
            placeholder="请输入菜品介绍"
            maxlength="200"
            show-word-limit
          />
        </el-form-item>
        <el-form-item label="菜品价格" prop="price">
          <el-input-number
            v-model="editForm.price"
            :min="0.01"
            :precision="2"
            controls-position="right"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="菜品图片" prop="image">
          <el-input 
            v-model="editForm.image" 
            placeholder="请输入图片URL (可选)"
          />
          <div class="form-tip">
            提示: 可以输入网络图片地址, 或留空使用默认图片
          </div>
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
import { ref, reactive, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useAuthStore } from '../../store/auth'
import { getFoodList, addFood, updateFood, deleteFood } from '../../api/food'

const router = useRouter()
const authStore = useAuthStore()

const loading = ref(false)
const saving = ref(false)
const searchKeyword = ref('')
const foodList = ref([])
const addDialogVisible = ref(false)
const editDialogVisible = ref(false)
const addFormRef = ref()
const editFormRef = ref()

const businessInfo = computed(() => authStore.userInfo)

const stats = reactive({
  totalFood: 2,
  onSaleFood: 2,
  avgPrice: '30.00',
  maxPrice: '32.00'
})

const addForm = reactive({
  foodName: '',
  description: '',
  price: 0.01,
  image: ''
})

const editForm = reactive({
  foodId: null,
  foodName: '',
  description: '',
  price: 0.01,
  image: ''
})

const addRules = {
  foodName: [{ required: true, message: '请输入菜品名称', trigger: 'blur' }],
  description: [{ required: true, message: '请输入菜品介绍', trigger: 'blur' }],
  price: [{ required: true, message: '请输入菜品价格', trigger: 'blur' }]
}

const editRules = {
  foodName: [{ required: true, message: '请输入菜品名称', trigger: 'blur' }],
  description: [{ required: true, message: '请输入菜品介绍', trigger: 'blur' }],
  price: [{ required: true, message: '请输入菜品价格', trigger: 'blur' }]
}

onMounted(() => {
  loadFoodList()
})

const loadFoodList = async () => {
  try {
    loading.value = true
    const businessId = businessInfo.value?.businessId || businessInfo.value?.business_id
    if (!businessId) {
      ElMessage.error('商家信息不完整，请重新登录')
      return
    }
    
    const params = {
      page: 1,
      size: 100,
      keyword: searchKeyword.value
    }
    
    const response = await getFoodList(businessId, params)
    if (response.success) {
      foodList.value = response.data.list.map(item => ({
        ...item,
        image: item.image || 'FAILED'
      }))
      
      // 更新统计信息
      updateStats()
    } else {
      ElMessage.error(response.message || '获取菜品列表失败')
    }
  } catch (error) {
    ElMessage.error('获取菜品列表失败：' + error.message)
  } finally {
    loading.value = false
  }
}

const updateStats = () => {
  const foods = foodList.value
  stats.totalFood = foods.length
  stats.onSaleFood = foods.filter(f => f.status === 1).length
  
  if (foods.length > 0) {
    const prices = foods.map(f => parseFloat(f.price))
    const total = prices.reduce((sum, price) => sum + price, 0)
    stats.avgPrice = (total / prices.length).toFixed(2)
    stats.maxPrice = Math.max(...prices).toFixed(2)
  } else {
    stats.avgPrice = '0.00'
    stats.maxPrice = '0.00'
  }
}

const handleSearch = () => {
  loadFoodList()
}

const handleRefresh = () => {
  loadFoodList()
}

const handleAddFood = () => {
  Object.keys(addForm).forEach(key => {
    if (key === 'price') {
      addForm[key] = 0.01
    } else {
      addForm[key] = ''
    }
  })
  addDialogVisible.value = true
}

const handleEditFood = (row) => {
  Object.keys(editForm).forEach(key => {
    editForm[key] = row[key] || ''
  })
  editDialogVisible.value = true
}

const handleDeleteFood = async (row) => {
  try {
    await ElMessageBox.confirm(`确定要删除菜品「${row.foodName}」吗?此操作不可恢复。`, '确认删除', {
      type: 'warning'
    })
    
    const businessId = businessInfo.value?.businessId || businessInfo.value?.business_id
    const response = await deleteFood(businessId, row.foodId)
    if (response.success) {
      ElMessage.success('删除成功')
      loadFoodList()
    } else {
      ElMessage.error(response.message || '删除失败')
    }
  } catch (error) {
    // 用户取消删除
  }
}

const handleSaveAdd = async () => {
  try {
    await addFormRef.value.validate()
    saving.value = true
    
    const businessId = businessInfo.value?.businessId || businessInfo.value?.business_id
    const response = await addFood(businessId, addForm)
    if (response.success) {
      ElMessage.success('添加成功')
      addDialogVisible.value = false
      loadFoodList()
    } else {
      ElMessage.error(response.message || '添加失败')
    }
  } catch (error) {
    ElMessage.error('添加失败')
  } finally {
    saving.value = false
  }
}

const handleSaveEdit = async () => {
  try {
    await editFormRef.value.validate()
    saving.value = true
    
    const businessId = businessInfo.value?.businessId || businessInfo.value?.business_id
    const response = await updateFood(businessId, editForm.foodId, editForm)
    if (response.success) {
      ElMessage.success('保存成功')
      editDialogVisible.value = false
      loadFoodList()
    } else {
      ElMessage.error(response.message || '保存失败')
    }
  } catch (error) {
    ElMessage.error('保存失败')
  } finally {
    saving.value = false
  }
}

const handleAddDialogClose = () => {
  addFormRef.value?.clearValidate()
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
.merchant-dashboard {
  height: 100vh;
}

.merchant-header {
  background-color: #67c23a;
  color: white;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}

.header-left h2 {
  margin: 0;
  color: white;
  font-size: 20px;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 10px;
  color: white;
}

.merchant-main {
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

.stat-icon.total-food {
  background-color: #3498db;
}

.stat-icon.on-sale-food {
  background-color: #27ae60;
}

.stat-icon.avg-price {
  background-color: #9b59b6;
}

.stat-icon.max-price {
  background-color: #e74c3c;
}

.stat-info {
  flex: 1;
}

.stat-number {
  font-size: 24px;
  font-weight: bold;
  color: #2c3e50;
  line-height: 1;
}

.stat-label {
  font-size: 14px;
  color: #7f8c8d;
  margin-top: 5px;
}

.food-management {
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

.image-failed {
  color: #f56c6c;
  font-size: 12px;
}

.form-tip {
  font-size: 12px;
  color: #999;
  margin-top: 5px;
}
</style>
