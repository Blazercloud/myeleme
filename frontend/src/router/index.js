import { createRouter, createWebHistory } from 'vue-router'

// 路由懒加载
const Home = () => import('../views/Home.vue')
const Login = () => import('../views/login.vue')
const Register = () => import('../views/Register.vue')
const AdminDashboard = () => import('../views/Admin/AdminDashboard.vue')
const MerchantManage = () => import('../views/Admin/MerchantManage.vue')
const MerchantDashboard = () => import('../views/Merchant/MerchantDashboard.vue')
const FoodManage = () => import('../views/Merchant/FoodManage.vue')
const UserHome = () => import('../views/User/Home.vue')

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      redirect: '/login'
    },
    {
      path: '/home',
      name: 'Home',
      component: Home,
      meta: { title: '首页' }
    },
    {
      path: '/login',
      name: 'Login',
      component: Login,
      meta: { title: '登录' }
    },
    {
      path: '/register',
      name: 'Register',
      component: Register,
      meta: { title: '商家注册' }
    },
    {
      path: '/admin',
      name: 'AdminDashboard',
      component: AdminDashboard,
      meta: { title: '管理员工作台', requiresAuth: true, role: 'admin' }
    },
    {
      path: '/admin/merchant',
      name: 'MerchantManage',
      component: MerchantManage,
      meta: { title: '商家管理', requiresAuth: true, role: 'admin' }
    },
    {
      path: '/merchant',
      name: 'MerchantDashboard',
      component: MerchantDashboard,
      meta: { title: '商家工作台', requiresAuth: true, role: 'merchant' }
    },
    {
      path: '/merchant/food',
      name: 'FoodManage',
      component: FoodManage,
      meta: { title: '菜品管理', requiresAuth: true, role: 'merchant' }
    },
    {
      path: '/user',
      name: 'User',
      component: UserHome,
      meta: { title: '用户主页', requiresAuth: true, role: 'user' }
    }
  ]
})

// 路由守卫
router.beforeEach((to, from, next) => {
  // 设置页面标题
  if (to.meta.title) {
    document.title = to.meta.title + ' - 餐饮管理系统'
  }
  
  // 检查是否需要认证
  if (to.meta.requiresAuth) {
    const token = localStorage.getItem('token')
    const userRole = localStorage.getItem('userRole')
    
    if (!token) {
      next('/login')
      return
    }
    
    // 检查角色权限
    if (to.meta.role && userRole !== to.meta.role) {
      next('/login')
      return
    }
  }
  
  next()
})

export default router
