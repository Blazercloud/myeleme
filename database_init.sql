-- 创建数据库
CREATE DATABASE IF NOT EXISTS eleme_demo CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE eleme_demo;

-- 创建管理员表
CREATE TABLE IF NOT EXISTS admin (
    admin_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'admin',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 插入默认管理员
INSERT INTO admin (username, password, role) VALUES 
('admin', '123456', 'admin') 
ON DUPLICATE KEY UPDATE username=username;

-- 创建商家表
CREATE TABLE IF NOT EXISTS business (
    business_id INT PRIMARY KEY AUTO_INCREMENT,
    business_name VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    business_address VARCHAR(255),
    business_explain TEXT,
    star_price DECIMAL(10,2) DEFAULT 0.00,
    delivery_price DECIMAL(10,2) DEFAULT 0.00,
    status INT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 插入测试商家数据
INSERT INTO business (business_id, business_name, password, business_address, business_explain, star_price, delivery_price, status) VALUES 
(10001, '10001', '123456', '北京市朝阳区', '全球知名快餐连锁品牌', 20.00, 5.00, 1),
(10002, '麦当劳', '123456', '北京市海淀区', '全球知名快餐连锁品牌', 15.00, 4.00, 1),
(10003, '必胜客', '123456', '北京市西城区', '全球知名披萨连锁品牌', 30.00, 6.00, 1)
ON DUPLICATE KEY UPDATE business_name=business_name;

-- 创建菜品表
CREATE TABLE IF NOT EXISTS food (
    food_id INT PRIMARY KEY AUTO_INCREMENT,
    business_id INT NOT NULL,
    food_name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    category VARCHAR(50),
    description TEXT,
    status INT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (business_id) REFERENCES business(business_id) ON DELETE CASCADE
);

-- 插入测试菜品数据
INSERT INTO food (business_id, food_name, price, category, description, status) VALUES 
(10001, '香辣鸡腿堡', 25.00, '主食', '香辣可口的鸡腿堡，配以新鲜蔬菜', 1),
(10001, '薯条', 12.00, '小吃', '金黄酥脆的薯条', 1),
(10001, '可乐', 8.00, '饮料', '冰爽可乐', 1),
(10002, '巨无霸', 28.00, '主食', '经典巨无霸汉堡', 1),
(10002, '麦乐鸡', 15.00, '小吃', '香嫩麦乐鸡块', 1),
(10002, '橙汁', 10.00, '饮料', '新鲜橙汁', 1),
(10003, '超级至尊披萨', 68.00, '主食', '多种食材的超级至尊披萨', 1),
(10003, '鸡翅', 18.00, '小吃', '香烤鸡翅', 1),
(10003, '柠檬茶', 12.00, '饮料', '清爽柠檬茶', 1)
ON DUPLICATE KEY UPDATE food_name=food_name;

-- 创建用户表
CREATE TABLE IF NOT EXISTS user (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
