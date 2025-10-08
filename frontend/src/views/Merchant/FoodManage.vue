<template>
  <div class="merchant-container">
    <el-container>
      <el-header class="merchant-header">
        <div class="header-left">
          <h2>餐饮管理系统 - 商家后台</h2>
          <span v-if="businessInfo.businessName || businessInfo.business_name">欢迎，{{ businessInfo.businessName || businessInfo.business_name }}</span>
        </div>
        <div class="header-right">
          <el-button type="primary" @click="handleLogout" size="small">退出登录</el-button>
        </div>
      </el-header>
      
      <el-container>
        <el-aside width="200px" class="merchant-sidebar">
          <el-menu
            default-active="1"
            class="merchant-menu"
            @select="handleMenuSelect"
          >
            <el-menu-item index="1">
              <el-icon><Food /></el-icon>
              <span>菜品管理</span>
            </el-menu-item>
            <el-menu-item index="2">
              <el-icon><InfoFilled /></el-icon>
              <span>商家信息</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        
        <el-main class="merchant-main">
          <div class="toolbar">
            <el-button type="primary" @click="handleAddFood" icon="Plus">
              添加菜品
            </el-button>
            <el-input
              v-model="searchKeyword"
              placeholder="搜索菜品名称"
              style="width: 200px; margin-left: 10px;"
              clearable
              @clear="handleSearch"
              @keyup.enter="handleSearch"
            >
              <template #append>
                <el-button @click="handleSearch" icon="Search" />
              </template>
            </el-input>
          </div>
          
          <el-table :data="foodList" style="width: 100%" v-loading="loading">
            <el-table-column prop="foodId" label="ID" width="80" />
            <el-table-column prop="foodName" label="菜品名称" />
            <el-table-column prop="price" label="价格" width="100">
              <template #default="scope">
                ￥{{ scope.row.price }}
              </template>
            </el-table-column>
            <el-table-column prop="category" label="分类" width="120" />
            <el-table-column prop="description" label="描述" show-overflow-tooltip />
            <el-table-column prop="status" label="状态" width="100">
              <template #default="scope">
                <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
                  {{ scope.row.status === 1 ? '上架' : '下架' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="200">
              <template #default="scope">
                <el-button size="small" @click="handleEdit(scope.row)">编辑</el-button>
                <el-button size="small" type="danger" @click="handleDelete(scope.row)">
                  删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
          
          <div class="pagination">
            <el-pagination
              v-model:current-page="currentPage"
              v-model:page-size="pageSize"
              :page-sizes="[10, 20, 50, 100]"
              :total="total"
              layout="total, sizes, prev, pager, next, jumper"
              @size-change="handleSizeChange"
              @current-change="handleCurrentChange"
            />
          </div>
        </el-main>
      </el-container>
    </el-container>
    
    <!-- 添加/编辑菜品对话框 -->
    <el-dialog
      :title="dialogTitle"
      v-model="dialogVisible"
      width="500px"
      @close="handleDialogClose"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="菜品名称" prop="foodName">
          <el-input v-model="form.foodName" placeholder="请输入菜品名称" />
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input-number
            v-model="form.price"
            :min="0"
            :precision="2"
            controls-position="right"
          />
        </el-form-item>
        <el-form-item label="分类" prop="category">
          <el-select v-model="form.category" placeholder="请选择分类" style="width: 100%">
            <el-option label="主食" value="主食" />
            <el-option label="小吃" value="小吃" />
            <el-option label="饮料" value="饮料" />
            <el-option label="甜点" value="甜点" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
        <el-form-item label="描述" prop="description">
          <el-input
            v-model="form.description"
            type="textarea"
            :rows="3"
            placeholder="请输入菜品描述"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">上架</el-radio>
            <el-radio :label="0">下架</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="submitting">
          确定
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../../store/auth'
import { getFoodList, addFood, updateFood, deleteFood } from '../../api/food'

const router = useRouter()
const authStore = useAuthStore()

const loading = ref(false)
const foodList = ref([])
const searchKeyword = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const businessInfo = ref({})

const dialogVisible = ref(false)
const dialogTitle = ref('')
const submitting = ref(false)
const formRef = ref()

const form = reactive({
  foodId: null,
  foodName: '',
  price: 0,
  category: '',
  description: '',
  status: 1
})

const rules = {
  foodName: [{ required: true, message: '请输入菜品名称', trigger: 'blur' }],
  price: [{ required: true, message: '请输入价格', trigger: 'blur' }],
  category: [{ required: true, message: '请选择分类', trigger: 'change' }]
}

onMounted(() => {
  businessInfo.value = authStore.userInfo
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
      page: currentPage.value,
      size: pageSize.value,
      keyword: searchKeyword.value
    }
    
    const response = await getFoodList(businessId, params)
    if (response.success) {
      foodList.value = response.data.list
      total.value = response.data.total
    } else {
      ElMessage.error(response.message || '获取菜品列表失败')
    }
  } catch (error) {
    ElMessage.error('获取菜品列表失败：' + error.message)
  } finally {
    loading.value = false
  }
}

const handleAddFood = () => {
  dialogTitle.value = '添加菜品'
  Object.keys(form).forEach(key => {
    if (key === 'foodId') {
      form[key] = null
    } else if (key === 'price') {
      form[key] = 0
    } else if (key === 'status') {
      form[key] = 1
    } else {
      form[key] = ''
    }
  })
  dialogVisible.value = true
}

const handleEdit = (row) => {
  dialogTitle.value = '编辑菜品'
  Object.keys(form).forEach(key => {
    form[key] = row[key]
  })
  dialogVisible.value = true
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除这个菜品吗？', '提示', {
      type: 'warning'
    })
    
    const businessId = businessInfo.value?.businessId || businessInfo.value?.business_id
    if (!businessId) {
      ElMessage.error('商家信息不完整，请重新登录')
      return
    }
    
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

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    submitting.value = true
    
    const businessId = businessInfo.value?.businessId || businessInfo.value?.business_id
    if (!businessId) {
      ElMessage.error('商家信息不完整，请重新登录')
      return
    }
    
    let response
    
    if (form.foodId) {
      response = await updateFood(businessId, form.foodId, form)
    } else {
      response = await addFood(businessId, form)
    }
    
    if (response.success) {
      ElMessage.success(form.foodId ? '编辑成功' : '添加成功')
      dialogVisible.value = false
      loadFoodList()
    } else {
      ElMessage.error(response.message || '操作失败')
    }
  } catch (error) {
    ElMessage.error('操作失败：' + error.message)
  } finally {
    submitting.value = false
  }
}

const handleDialogClose = () => {
  formRef.value?.clearValidate()
}

const handleSearch = () => {
  currentPage.value = 1
  loadFoodList()
}

const handleSizeChange = (size) => {
  pageSize.value = size
  currentPage.value = 1
  loadFoodList()
}

const handleCurrentChange = (page) => {
  currentPage.value = page
  loadFoodList()
}

const handleMenuSelect = (index) => {
  if (index === '2') {
    // 跳转到商家信息页面
    ElMessage.info('商家信息功能开发中')
  }
}

const handleLogout = () => {
  authStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.merchant-container {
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
  font-size: 18px;
}

.header-left span {
  font-size: 14px;
  opacity: 0.9;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 15px;
}

.merchant-sidebar {
  background-color: #304156;
}

.merchant-menu {
  border: none;
  background-color: #304156;
}

.merchant-menu .el-menu-item {
  color: #bfcbd9;
}

.merchant-menu .el-menu-item.is-active {
  background-color: #263445;
  color: #67c23a;
}

.merchant-main {
  padding: 20px;
  background-color: #f0f2f5;
}

.toolbar {
  margin-bottom: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.pagination {
  margin-top: 20px;
  text-align: center;
}
</style>