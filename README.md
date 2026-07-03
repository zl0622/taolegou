# 淘乐购 — B2C 电商平台

## 项目简介

完整电商链路项目，覆盖商品浏览 → 购物车 → 下单 → 支付全流程。从 Spring Boot 单体架构起步，后按业务域拆分为微服务，全部容器化部署。

## 技术栈

| 层次 | 技术 |
|---|---|
| 基础框架 | Spring Boot 2.7 + Spring Cloud |
| 服务治理 | Nacos（注册/配置） |
| 网关 | Spring Cloud Gateway |
| 远程调用 | OpenFeign |
| ORM | MyBatis-Plus |
| 缓存 | Redis |
| 认证 | JWT（RSA256 + JKS 密钥库） |
| 数据库 | MySQL 8.0 |
| 部署 | Docker Compose + Nginx |

## 核心功能

- 用户注册/登录
- 商品浏览与分页搜索
- 购物车管理
- 订单创建与管理
- 支付流程
- 地址管理

## 项目亮点

### 微服务拆分策略
- 从 Spring Boot 单体起步快速验证核心链路，后按业务域拆分为 user、item、order 三个微服务
- 强事务表聚合在 order-service 同库，避免引入分布式事务
- 订单创建 P99 < 100ms

### 安全认证
- RSA256 + JKS 密钥库实现 JWT 签发与验证
- Gateway 统一验签，各服务零重复认证代码
- Token 30 分钟自动过期，验签耗时 < 5ms

### 容器化部署
- Dockerfile + docker-compose.yml 一键部署
- MySQL + Redis + Nacos + Gateway + 3 个微服务全部容器化
- Nginx 托管 3 个前端 SPA 静态资源 + 反向代理

### 支付幂等
- 雪花算法 ID + 乐观锁（WHERE status IN(0,1)）
- 1000 TPS 测试场景零重复扣款

## 项目架构

`
├── taolegou-mall\             # 主项目
│   ├── tlg-common\            # 公共组件
│   │   ├── advice\            # 全局异常处理
│   │   ├── config\            # 公共配置
│   │   ├── domain\            # 通用数据模型
│   │   ├── exception\         # 异常定义
│   │   └── utils\             # 工具类
│   └── tlg-service\           # 业务服务
│       ├── controller\        # 接口层
│       ├── service\           # 业务层
│       ├── mapper\            # 数据访问层
│       ├── domain\            # 业务模型
│       ├── interceptor\       # 拦截器
│       └── config\            # 配置类
├── nginx-config\              # Nginx + 前端静态资源
└── mysql\                     # SQL 初始化脚本
`

## 快速启动

### 前置依赖
- JDK 11+
- Docker Desktop（推荐）

### 启动步骤

1. 克隆项目后进入目录
2. 确保 MySQL 和 Redis 已启动
3. 执行 mysql/ 下的初始化脚本建表
4. 启动 Nacos
5. 启动 	lg-service（已整合全部业务模块）
6. 访问网关地址进行测试

### Docker 部署（一键启动）

`ash
cd taolegou-mall
# 打包项目
mvn clean package -DskipTests
# 使用 docker-compose 启动所有服务
# 详细配置见 tlg-service 下的 Dockerfile
`

## 项目状态

该项目为个人学习实践项目，电商核心链路（商品、购物车、订单、支付）已实现并经过功能验证。
