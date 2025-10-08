# 餐饮管理系统 - 前后端分离项目

这是一个基于Vue3 + ElementPlus + Spring Boot SSM框架的餐饮管理系统。

## 技术栈

### 前端
- Vue 3.5.18 - 响应式框架
- ElementPlus - UI组件库
- Vite - 构建工具
- Pinia - 状态管理
- Vue Router - 路由管理
- Axios - HTTP客户端

### 后端
- Spring Boot 3.4.0 - 应用框架
- Spring MVC - Web框架
- MyBatis - ORM框架
- MySQL 8.0 - 数据库
- Maven - 项目管理工具

## 功能模块

### 管理员功能
- 管理员登录（用户名：admin，密码：123456）
- 商家管理（查看、添加、编辑、删除商家）
- 商家信息审核

### 商家功能
- 商家注册
- 商家登录
- 菜品管理（查看、添加、编辑、删除菜品）
- 商家信息管理

### 用户功能
- 用户注册
- 用户登录
- 浏览商家和菜品

## 快速开始

### 环境要求
- Java 8+
- Node.js 16+
- MySQL 8.0+
- Maven 3.6+

### 数据库配置

1. 创建数据库：
```sql
CREATE DATABASE eleme_demo CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 导入初始化脚本：
```bash
mysql -u root -p eleme_demo < database_init.sql
```

3. 修改数据库配置（如果需要）：
编辑 `src/main/resources/application.properties` 文件，修改数据库连接信息。

### 启动项目

#### 方式一：使用批处理脚本（Windows）

1. 启动后端服务：
```bash
start_backend.bat
```

2. 启动前端服务（新开一个命令行窗口）：
```bash
start_frontend.bat
```

#### 方式二：手动启动

1. 启动后端服务：
```bash
# 在项目根目录
mvn clean spring-boot:run
```

2. 启动前端服务：
```bash
# 在frontend目录
cd frontend
npm install
npm run dev
```

### 访问应用

- 前端地址：http://localhost:5173
- 后端API：http://localhost:8080/api

## 测试账号

### 管理员
- 用户名：admin
- 密码：123456

### 商家
- 商家名称：万家饺子
- 密码：123456

- 商家名称：老北京炸酱面
- 密码：123456

- 商家名称：川味小厨
- 密码：123456

## API接口说明

### 管理员接口
- POST `/api/admin/login` - 管理员登录
- GET `/api/admin/business/list` - 获取商家列表
- POST `/api/admin/business/add` - 添加商家
- PUT `/api/admin/business/update` - 更新商家
- DELETE `/api/admin/business/delete/{id}` - 删除商家

### 商家接口
- POST `/api/business/login` - 商家登录
- POST `/api/business/register` - 商家注册
- GET `/api/business/{businessId}/food/list` - 获取菜品列表
- POST `/api/business/{businessId}/food/add` - 添加菜品
- PUT `/api/business/{businessId}/food/update/{foodId}` - 更新菜品
- DELETE `/api/business/{businessId}/food/delete/{foodId}` - 删除菜品

## 项目结构

```
elemeDemo/
├── frontend/                 # 前端项目
│   ├── src/
│   │   ├── api/             # API接口
│   │   ├── components/      # 组件
│   │   ├── router/          # 路由配置
│   │   ├── store/           # 状态管理
│   │   ├── views/           # 页面
│   │   └── main.js          # 入口文件
│   ├── package.json
│   └── vite.config.js
├── src/main/java/com/takeout/  # 后端代码
│   ├── admin/               # 管理员模块
│   ├── business/            # 商家模块
│   ├── food/                # 菜品模块
│   ├── user/                # 用户模块
│   └── common/              # 公共模块
├── src/main/resources/      # 配置文件
├── pom.xml                  # Maven配置
└── README.md
```

## 开发说明

### 前端开发
- 使用Vue 3 Composition API
- 使用ElementPlus组件库
- 使用Pinia进行状态管理
- 使用Axios进行HTTP请求

### 后端开发
- 使用Spring Boot自动配置
- 使用MyBatis进行数据访问
- 使用RESTful API设计
- 统一的返回结果格式

## 常见问题

1. **跨域问题**：已配置CORS，允许前端访问后端API
2. **数据库连接失败**：检查MySQL服务是否启动，数据库配置是否正确
3. **端口冲突**：后端默认8080端口，前端默认5173端口，如冲突请修改配置

## 许可证

MIT License
# myeleme
