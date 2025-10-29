# vCard 简历管理系统

基于 Spring Boot + Vue.js 的个人简历管理系统，支持多用户、多简历管理。

## 技术栈

### 后端
- **Spring Boot 3.2.0** - 后端框架
- **MySQL 8.0** - 主数据库
- **Redis** - 缓存数据库
- **Spring Security** - 安全框架
- **JWT** - 身份认证
- **Spring Data JPA** - 数据持久化

### 前端
- **Vue 3** - 前端框架
- **Element Plus** - UI组件库
- **Vue Router** - 路由管理
- **Pinia** - 状态管理
- **Axios** - HTTP客户端
- **Vite** - 构建工具

## 功能特性

- ✅ 用户注册/登录
- ✅ JWT身份认证
- ✅ 多简历管理
- ✅ 自定义简历内容模块
- ✅ 唯一URL访问
- ✅ Redis缓存优化
- ✅ 响应式设计

## 项目结构

```
vcard-personal-portfolio/
├── src/main/java/com/vcard/          # Java后端代码
│   ├── entity/                       # 实体类
│   ├── repository/                   # 数据访问层
│   ├── service/                      # 业务逻辑层
│   ├── controller/                   # 控制器层
│   ├── security/                     # 安全配置
│   └── dto/                          # 数据传输对象
├── frontend/                         # Vue前端项目
│   ├── src/
│   │   ├── views/                    # 页面组件
│   │   ├── stores/                   # 状态管理
│   │   ├── services/                 # API服务
│   │   └── router/                   # 路由配置
│   ├── package.json
│   └── vite.config.js
├── pom.xml                          # Maven配置
└── README.md
```

## 快速开始

### 环境要求

- Java 17+
- MySQL 8.0+
- Redis 6.0+
- Node.js 16+
- Maven 3.6+

### 数据库配置

1. 创建MySQL数据库：
```sql
CREATE DATABASE resume_management CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 修改配置文件 `src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/resume_management
    username: your_username
    password: your_password
  redis:
    host: localhost
    port: 6379
```

### 后端启动

```bash
# 编译项目
mvn clean compile

# 运行应用
mvn spring-boot:run
```

后端服务将在 http://localhost:8080 启动

### 前端启动

```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端服务将在 http://localhost:3000 启动

## API接口

### 认证接口
- `POST /api/auth/register` - 用户注册
- `POST /api/auth/login` - 用户登录

### 简历接口
- `GET /api/resume/my` - 获取用户简历列表
- `POST /api/resume/create` - 创建简历
- `PUT /api/resume/{id}` - 更新简历
- `DELETE /api/resume/{id}` - 删除简历
- `GET /api/resume/public/{uniqueUrl}` - 公开访问简历

## 部署说明

### 生产环境配置

1. 修改 `application.yml` 中的数据库连接信息
2. 配置Redis连接信息
3. 设置JWT密钥
4. 配置CORS允许的域名

### 前端构建

```bash
cd frontend
npm run build
```

构建产物位于 `frontend/dist` 目录

## 开发说明

### 数据库设计

#### users表
- id (主键)
- username (用户名)
- email (邮箱)
- password (密码)
- created_at (创建时间)
- updated_at (更新时间)

#### resumes表
- id (主键)
- user_id (用户ID)
- title (简历标题)
- unique_url (唯一访问URL)
- 各模块内容和显示状态
- created_at (创建时间)
- updated_at (更新时间)

### 缓存策略

- 用户简历列表：Redis缓存
- 单个简历信息：Redis缓存
- 认证信息：JWT Token

## 许可证

MIT License