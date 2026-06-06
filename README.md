# 酒店预订系统 (Hotel Reservation System)

## 项目简介

酒店预订系统是一个基于 Spring Boot + Thymeleaf + H2 数据库开发的全功能酒店管理平台。系统支持客房管理、预订管理、客户管理、支付处理和评价系统等功能，采用分层架构设计，代码清晰，易于维护和扩展。

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 17 | 编程语言 |
| Spring Boot | 3.2.0 | 后端框架 |
| Spring Security | 6.x | 安全认证 |
| Spring Data JPA | 3.2.0 | 数据持久化 |
| Thymeleaf | 3.x | 模板引擎 |
| Bootstrap | 5.3.2 | 前端UI框架 |
| H2 Database | 2.x | 嵌入式数据库 |
| Maven | 3.9 | 构建工具 |
| Lombok | 1.18.x | 代码简化 |

## 功能模块

### 1. 用户认证
- 用户注册与登录
- 基于角色的权限控制（ADMIN/USER）
- Spring Security 表单认证

### 2. 客房管理
- 客房浏览与筛选（按类型、容量）
- 客房详情查看
- 后台客房 CRUD 管理
- 房态切换（可用/不可用）

### 3. 预订管理
- 在线预订系统
- 预订状态管理（已确认/已取消/已完成）
- 自动计算预订总价
- 预订编号自动生成

### 4. 客户管理
- 客户信息管理
- 注册时自动创建客户档案
- 客户详情查看

### 5. 支付处理
- 多种支付方式（微信支付、支付宝、银行卡、现金）
- 支付记录管理
- 支付编号自动生成

### 6. 评价系统
- 住客评价（1-5星评分）
- 按房间查看评价
- 评价时间记录

### 7. 管理后台
- 数据统计仪表盘
- 快捷管理入口

## 项目结构

```
HotelReservationSystem/
├── Dockerfile
├── repo/
│   ├── pom.xml
│   ├── README.md
│   └── src/
│       └── main/
│           ├── java/com/hotel/
│           │   ├── HotelApplication.java          # 主启动类
│           │   ├── config/
│           │   │   ├── SecurityConfig.java         # 安全配置
│           │   │   └── DataInitializer.java        # 数据初始化
│           │   ├── model/                          # 实体模型层
│           │   │   ├── Room.java
│           │   │   ├── Customer.java
│           │   │   ├── Reservation.java
│           │   │   ├── Payment.java
│           │   │   ├── Review.java
│           │   │   └── User.java
│           │   ├── dto/                            # 数据传输对象
│           │   │   ├── RoomDTO.java
│           │   │   ├── ReservationDTO.java
│           │   │   ├── PaymentDTO.java
│           │   │   ├── ReviewDTO.java
│           │   │   ├── LoginDTO.java
│           │   │   └── RegisterDTO.java
│           │   ├── repository/                     # 数据访问层
│           │   │   ├── RoomRepository.java
│           │   │   ├── CustomerRepository.java
│           │   │   ├── ReservationRepository.java
│           │   │   ├── PaymentRepository.java
│           │   │   ├── ReviewRepository.java
│           │   │   └── UserRepository.java
│           │   ├── service/                        # 业务逻辑层
│           │   │   ├── RoomService.java
│           │   │   ├── CustomerService.java
│           │   │   ├── ReservationService.java
│           │   │   ├── PaymentService.java
│           │   │   ├── ReviewService.java
│           │   │   └── UserService.java
│           │   ├── controller/                     # 控制器层
│           │   │   ├── RoomController.java
│           │   │   ├── CustomerController.java
│           │   │   ├── ReservationController.java
│           │   │   ├── PaymentController.java
│           │   │   ├── ReviewController.java
│           │   │   ├── AuthController.java
│           │   │   └── DashboardController.java
│           │   └── exception/                      # 异常处理
│           │       ├── GlobalExceptionHandler.java
│           │       └── ResourceNotFoundException.java
│           └── resources/
│               ├── application.properties          # 应用配置
│               ├── templates/                      # Thymeleaf 模板
│               │   ├── layout.html                 # 主布局
│               │   ├── index.html                  # 首页
│               │   ├── auth/
│               │   │   ├── login.html
│               │   │   └── register.html
│               │   ├── rooms/
│               │   │   ├── list.html
│               │   │   ├── detail.html
│               │   │   ├── admin-list.html
│               │   │   └── admin-form.html
│               │   ├── reservations/
│               │   │   ├── list.html
│               │   │   ├── create.html
│               │   │   └── detail.html
│               │   ├── customers/
│               │   │   ├── profile.html
│               │   │   ├── list.html
│               │   │   └── detail.html
│               │   ├── payments/
│               │   │   ├── list.html
│               │   │   └── create.html
│               │   ├── reviews/
│               │   │   ├── list.html
│               │   │   ├── create.html
│               │   │   └── room-list.html
│               │   ├── admin/
│               │   │   └── dashboard.html
│               │   └── error/
│               │       ├── 404.html
│               │       └── 500.html
│               └── static/
│                   ├── css/style.css
│                   └── js/main.js
```

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.9+

### 本地运行

```bash
# 进入项目目录
cd HotelReservationSystem/repo

# 编译并运行
mvn clean spring-boot:run

# 或先打包再运行
mvn clean package -DskipTests
java -jar target/hotel-reservation-system-1.0.0.jar
```

### Docker 运行

```bash
# 构建镜像
docker build -t hotel-system -f Dockerfile .

# 运行容器
docker run -p 8080:8080 -p 22:22 hotel-system
```

## 访问地址

| 地址 | 说明 |
|------|------|
| http://localhost:8080 | 系统首页 |
| http://localhost:8080/auth/login | 登录页面 |
| http://localhost:8080/auth/register | 注册页面 |
| http://localhost:8080/rooms | 客房浏览 |
| http://localhost:8080/admin/dashboard | 管理后台 |
| http://localhost:8080/h2-console | H2 数据库控制台 |

## 默认账户

| 角色 | 用户名 | 密码 | 说明 |
|------|--------|------|------|
| 管理员 | admin | admin123 | 拥有系统所有权限 |
| 普通用户 | zhangsan | password123 | 普通用户权限 |
| 普通用户 | lisi | password123 | 普通用户权限 |

## 数据库配置

H2 数据库文件存储在 `./data/hotel` 目录下。

H2 控制台连接信息：
- JDBC URL: `jdbc:h2:file:./data/hotel`
- 用户名: `sa`
- 密码: (空)

## 种子数据

系统启动时会自动初始化以下数据：
- 8 间不同类型的客房（单人间、双人间、套房、豪华套房）
- 3 个用户账户（1 管理员 + 2 普通用户）
- 2 个客户档案

## 项目特点

1. **分层架构**：Controller → Service → Repository → Model，职责清晰
2. **安全认证**：Spring Security 表单登录 + 角色权限控制
3. **数据验证**：DTO 层使用 Jakarta Validation 注解
4. **全局异常处理**：统一的异常捕获和友好提示
5. **响应式界面**：Bootstrap 5 适配手机和桌面端
6. **数据初始化**：CommandLineRunner 自动加载种子数据
7. **嵌入式数据库**：H2 文件存储，无需额外安装数据库

## 开发说明

- 系统使用 Thymeleaf Layout Dialect 实现页面布局复用
- 所有表单提交均使用 POST 方法，遵循 RESTful 风格
- 控制器使用 RedirectAttributes 传递 Flash 消息
- 服务层使用 @Transactional 保证事务一致性