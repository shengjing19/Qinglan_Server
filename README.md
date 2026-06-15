# QingLan Server (轻蓝服务端)

一个基于 Spring Boot 3 的后端 REST API 服务，为"轻蓝云"客户端提供应用分发、文件下载、轮播推广和版本更新检查等功能，同时为管理员提供后台管理接口。

---

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 17 | 运行环境 |
| Spring Boot | 3.5.14 | 核心框架 |
| Maven | - | 项目构建与管理 |
| MyBatis-Plus | 3.5.5 | ORM 框架（Spring Boot 3 专用版） |
| MySQL | 8.x | 关系型数据库 |
| Redis | - | 缓存与 Token 持久化 |
| Sa-Token | 1.37.0 | 轻量级权限认证框架 |
| Hutool | 5.8.25 | 工具库（密码校验、文件摘要等） |
| Lombok | - | 代码简化注解 |
| Jackson | - | JSON 序列化 |

---

## 项目结构

```
src/main/java/com/qinglan/server/
├── QinglanServerApplication.java          # 启动类
├── config/                                # 配置层
│   ├── MybatisPlusConfig.java             # MyBatis-Plus 配置
│   ├── RedisConfig.java                   # Redis 序列化 & 缓存配置
│   ├── StpInterfaceImpl.java              # Sa-Token 权限加载
│   └── WebMvcConfig.java                  # 拦截器、CORS、静态资源
├── common/                                # 公共层
│   ├── exception/GlobalExceptionHandler.java  # 全局异常处理
│   └── result/Result.java                 # 统一响应体
├── mapper/                                # MyBatis-Plus Mapper 层
│   ├── AppMapper.java
│   ├── OtherFileMapper.java
│   ├── PromotionCardMapper.java
│   ├── SysconfigMapper.java
│   └── UserMapper.java
└── modules/                               # 业务模块
    ├── admin/          # 管理后台（Controller + DTO + VO）
    ├── appcenter/      # 应用中心（Controller + Service + Entity + VO）
    ├── auth/           # 认证登录（Controller + Service + Entity + DTO + VO）
    ├── home/           # 首页轮播（Controller + Service + Entity + VO）
    ├── otherfile/      # 其他文件（Controller + Service + Entity + VO）
    └── system/         # 系统配置（Controller + Service + Entity + VO）
```

---

## 快速开始

### 环境要求

- **JDK 17+**
- **MySQL 8.x**（需创建数据库 `qinglan` 及对应数据表）
- **Redis**

### 数据库

在 MySQL 中执行以下建库语句：

```sql
CREATE DATABASE IF NOT EXISTS qinglan DEFAULT CHARACTER SET utf8mb4;
```

根据 `modules/*/model/entity/` 下的实体类创建对应的表：

| 实体类 | 数据库表 | 说明 |
|--------|----------|------|
| `User` | `user` | 管理员用户表 |
| `App` | `app` | 应用信息表 |
| `PromotionCard` | `promotion_cards` | 轮播推广卡片表 |
| `OtherFile` | `other` | 其他文件表 |
| `Sysconfig` | `sysconfig` | 系统配置表 |

### 配置

修改 `src/main/resources/application-dev.yml` 中的数据库和 Redis 连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/qinglan?...
    username: your_username
    password: your_password
  data:
    redis:
      host: 127.0.0.1
      port: 6379
      password: your_redis_password
```

文件上传目录可在 `application.yml` 中配置：

```yaml
qinglan:
  upload-dir: S:/QingLan_Server/uploads/
```

### 构建与运行

```bash
# 构建
mvn clean package -DskipTests

# 运行（开发环境，端口 8080）
java -jar target/QingLan_Server-0.0.1-SNAPSHOT.jar
```

### 环境切换

- **开发环境**: `application.yml` 中 `spring.profiles.active: dev`（默认）
- **生产环境**: 修改为 `prod`，配置 `application-prod.yml`

---

## API 接口

### 统一响应格式

```json
{
  "code": 200,
  "msg": "操作成功",
  "data": {}
}
```

### 公开接口

| 方法 | URL | 说明 |
|------|-----|------|
| `POST` | `/api/v1/auth/login` | 用户登录 |
| `GET` | `/api/v1/system/update-info` | 获取版本更新信息 |
| `GET` | `/api/v1/home/promotions` | 获取轮播推广卡片 |
| `GET` | `/api/v1/apps/list` | 获取应用列表（包含软件支持版本） |
| `GET` | `/api/v1/otherfiles/list?keyword=` | 获取其他文件（支持搜索，包含文件备注） |
| `GET` | `/uploads/**` | 静态文件访问 |

### 管理后台接口（需 admin 角色）

| 方法 | URL | 说明 |
|------|-----|------|
| `GET` | `/api/v1/admin/apps/list` | 获取所有应用 |
| `POST` | `/api/v1/admin/apps/save` | 新增/修改应用（包含软件支持版本） |
| `DELETE` | `/api/v1/admin/apps/delete/{id}` | 删除应用 |
| `GET` | `/api/v1/admin/promotions/list` | 获取所有轮播图 |
| `POST` | `/api/v1/admin/promotions/save` | 新增/修改轮播图 |
| `DELETE` | `/api/v1/admin/promotions/delete/{id}` | 删除轮播图 |
| `GET` | `/api/v1/admin/otherfiles/list` | 获取所有文件 |
| `POST` | `/api/v1/admin/otherfiles/save` | 新增/修改文件（包含文件备注） |
| `DELETE` | `/api/v1/admin/otherfiles/delete/{id}` | 删除文件 |
| `GET` | `/api/v1/admin/system/config` | 获取系统配置 |
| `POST` | `/api/v1/admin/system/update` | 更新系统配置 |
| `POST` | `/api/v1/admin/files/upload` | 文件上传（可通过 keepOriginalName 保留原文件名） |

---

## 安全说明

- **认证方式**: Token 认证，请求头 `Authorization` 传递
- **Token 有效期**: 30 天
- **密码加密**: BCrypt
- **角色校验**: `/api/v1/admin/**` 路径需要 `admin` 角色
- **CORS**: 开发阶段全局放行，生产环境建议限制域名
- **文件上传安全**:
  - 后缀名白名单：`jpg, jpeg, png, gif, zip, rar, 7z, exe, apk`
  - 防止路径穿越攻击
  - UUID 重命名避免文件覆盖

---

## 缓存策略

- 使用 Redis 作为缓存后端（Key: String 序列化，Value: JSON 序列化）
- 默认 TTL：7 天
- 公开接口数据使用 `@Cacheable` 缓存
- 管理后台增删改操作自动清除全部缓存（`@CacheEvict`）

---

## 异常状态码

| HTTP 状态码 | 说明 |
|-------------|------|
| `200` | 操作成功 |
| `404` | 资源不存在 |
| `401` | 未登录或 Token 失效 |
| `403` | 权限不足 |
| `500` | 服务器内部错误 |
