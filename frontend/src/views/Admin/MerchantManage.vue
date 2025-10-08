<template>
  <div class="admin-container">
    <el-container>
      <el-header class="admin-header">
        <div class="header-left">
          <h2>餐饮管理系统 - 管理员后台</h2>
        </div>
        <div class="header-right">
          <span>欢迎，管理员</span>
          <el-button type="primary" @click="handleLogout" size="small">退出登录</el-button>
        </div>
      </el-header>
      
      <el-container>
        <el-aside width="200px" class="admin-sidebar">
          <el-menu
            default-active="1"
            class="admin-menu"
            @select="handleMenuSelect"
          >
            <el-menu-item index="1">
              <el-icon><Shop /></el-icon>
              <span>商家管理</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        
        <el-main class="admin-main">
          <div class="toolbar">
            <el-button type="primary" @click="handleAddBusiness" icon="Plus">
              添加商家
            </el-button>
            <el-input
              v-model="searchKeyword"
              placeholder="搜索商家名称"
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
          
          <el-table :data="businessList" style="width: 100%" v-loading="loading">
            <el-table-column prop="businessId" label="ID" width="80" />
            <el-table-column prop="businessName" label="商家名称" />
            <el-table-column prop="businessAddress" label="商家地址" />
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
    
    <!-- 添加/编辑商家对话框 -->
    <el-dialog
      :title="dialogTitle"
      v-model="dialogVisible"
      width="500px"
      @close="handleDialogClose"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="商家名称" prop="businessName">
          <el-input v-model="form.businessName" placeholder="请输入商家名称" />
        </el-form-item>
        <el-form-item label="商家地址" prop="businessAddress">
          <el-input v-model="form.businessAddress" placeholder="请输入商家地址" />
        </el-form-item>
        <el-form-item label="商家介绍" prop="businessExplain">
          <el-input
            v-model="form.businessExplain"
            type="textarea"
            :rows="3"
            placeholder="请输入商家介绍"
          />
        </el-form-item>
        <el-form-item label="起送价" prop="starPrice">
          <el-input-number
            v-model="form.starPrice"
            :min="0"
            :precision="2"
            controls-position="right"
          />
        </el-form-item>
        <el-form-item label="配送费" prop="deliveryPrice">
          <el-input-number
            v-model="form.deliveryPrice"
            :min="0"
            :precision="2"
            controls-position="right"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">正常</el-radio>
            <el-radio :label="0">停用</el-radio>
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
import { getBusinessList, addBusiness, updateBusiness, deleteBusiness } from '../../api/business'

const router = useRouter()
const authStore = useAuthStore()

const loading = ref(false)
const businessList = ref([])
const searchKeyword = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const dialogVisible = ref(false)
const dialogTitle = ref('')
const submitting = ref(false)
const formRef = ref()

const form = reactive({
  businessId: null,
  businessName: '',
  businessAddress: '',
  businessExplain: '',
  starPrice: 0,
  deliveryPrice: 0,
  status: 1
})

const rules = {
  businessName: [{ required: true, message: '请输入商家名称', trigger: 'blur' }],
  businessAddress: [{ required: true, message: '请输入商家地址', trigger: 'blur' }]
}

onMounted(() => {
  loadBusinessList()
})

const loadBusinessList = async () => {
  try {
    loading.value = true
    const params = {
      page: currentPage.value,
      size: pageSize.value,
      keyword: searchKeyword.value
    }
    
    const response = await getBusinessList(params)
    if (response.success) {
      businessList.value = response.data.list
      total.value = response.data.total
    }
  } catch (error) {
    ElMessage.error('获取商家列表失败')
  } finally {
    loading.value = false
  }
}

const handleAddBusiness = () => {
  dialogTitle.value = '添加商家'
  Object.keys(form).forEach(key => {
    if (key === 'businessId') {
      form[key] = null
    } else if (key === 'starPrice' || key === 'deliveryPrice') {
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
  dialogTitle.value = '编辑商家'
  Object.keys(form).forEach(key => {
    form[key] = row[key]
  })
  dialogVisible.value = true
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除这个商家吗？', '提示', {
      type: 'warning'
    })
    
    const response = await deleteBusiness(row.businessId)
    if (response.success) {
      ElMessage.success('删除成功')
      loadBusinessList()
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
    
    let response
    if (form.businessId) {
      response = await updateBusiness(form)
    } else {
      response = await addBusiness(form)
    }
    
    if (response.success) {
      ElMessage.success(form.businessId ? '编辑成功' : '添加成功')
      dialogVisible.value = false
      loadBusinessList()
    } else {
      ElMessage.error(response.message || '操作失败')
    }
  } catch (error) {
    ElMessage.error('操作失败')
  } finally {
    submitting.value = false
  }
}

const handleDialogClose = () => {
  formRef.value?.clearValidate()
}

const handleSearch = () => {
  currentPage.value = 1
  loadBusinessList()
}

const handleSizeChange = (size) => {
  pageSize.value = size
  currentPage.value = 1
  loadBusinessList()
}

const handleCurrentChange = (page) => {
  currentPage.value = page
  loadBusinessList()
}

const handleMenuSelect = (index) => {
  // 可以添加其他菜单项的处理
}

const handleLogout = () => {
  authStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.admin-container {
  height: 100vh;
}

.admin-header {
  background-color: #409eff;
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

.header-right {
  display: flex;
  align-items: center;
  gap: 15px;
}

.admin-sidebar {
  background-color: #304156;
}

.admin-menu {
  border: none;
  background-color: #304156;
}

.admin-menu .el-menu-item {
  color: #bfcbd9;
}

.admin-menu .el-menu-item.is-active {
  background-color: #263445;
  color: #409eff;
}

.admin-main {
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