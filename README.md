AI Study Assistant 后台系统

项目介绍

AI Study Assistant 是一个基于 Spring Boot 开发的智能学习计划管理后台系统。

系统接入 DeepSeek 大模型，根据用户输入的学习目标、学习周期、每日学习时间、当前学习水平等信息，自动生成结构化学习计划。

同时针对 AI 接口调用成本高、响应时间较长的问题，引入 Redis 对 AI 生成的学习计划进行缓存。相同参数的请求在缓存命中的情况下可以直接返回结果，避免重复调用 DeepSeek API。

系统通过 JWT 实现用户身份认证，并结合用户上下文和资源归属校验实现数据权限控制，保证用户只能操作自己的学习计划、学习任务和学习记录。

项目采用 Controller、Service、Repository 分层架构，并结合 DTO、VO、统一异常处理、参数校验、Swagger/OpenAPI、Docker Compose 等工程化技术，实现用户管理、学习计划管理、学习任务管理、学习记录管理以及 AI 学习计划生成等核心业务功能。

项目已完成 Docker 容器化部署，并部署至阿里云 ECS，可通过公网访问后端接口和 Swagger 接口文档。

---

技术栈

后端技术

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL 8
- Redis
- Maven

AI 能力

- DeepSeek API
- Prompt 设计
- AI Client 封装
- AI 接口调用
- AI 返回结果 JSON 解析
- AI 生成结果业务校验
- AI 异常处理

工程能力

- JWT 身份认证
- BCrypt 密码加密
- Swagger / OpenAPI
- Jakarta Validation 参数校验
- 全局异常处理
- RESTful API
- Git
- Docker
- Docker Compose

---

系统架构

普通业务流程

    用户请求
    ↓
    Controller
    ↓
    Service
    ↓
    Repository
    ↓
    MySQL

项目采用经典的 Controller → Service → Repository 分层架构。

- Controller：负责 HTTP 请求接收和响应
- Service：负责核心业务逻辑
- Repository：负责数据库访问
- Entity：数据库实体
- DTO：接口请求参数
- VO：接口返回数据
- Exception：业务异常及全局异常处理
- Config：系统配置
- Utils：通用工具类

---

AI 学习计划生成流程

    用户请求
    ↓
    AiController
    ↓
    AiPlanService
        ↓
    查询 Redis 缓存
        ↓
    ┌───────────────┐
    │               │
    命中            未命中
    │               │
    ↓               ↓
    返回缓存        DeepSeekClient
    ↓
    DeepSeek API
    ↓
    JSON解析
    ↓
    AiPlanValidator
    ↓
    Redis缓存
    ↓
    返回用户

---

核心功能

1. 用户认证模块

实现用户注册、登录以及当前用户信息查询。

主要功能

- 用户注册
- 用户登录
- 获取当前用户信息

技术实现

- BCrypt 密码加密
- JWT Token 认证
- 登录拦截器
- UserContext 用户上下文
- 用户资源归属校验

认证流程

    用户登录
    ↓
    查询用户
    ↓
    BCrypt 校验密码
    ↓
    校验账号状态
    ↓
    生成 JWT
    ↓
    客户端携带 Token
    ↓
    登录拦截器解析 Token
    ↓
    UserContext 保存当前用户身份
    ↓
    业务层进行权限校验

---

2. 学习计划管理

支持：

- 创建学习计划
- 查询个人学习计划
- 分页查询
- 状态筛选
- 修改学习计划
- 删除学习计划

权限设计

所有学习计划操作均基于当前登录用户进行权限校验。

用户只能操作属于自己的学习计划，防止通过修改 ID 等方式越权访问其他用户的数据。

---

3. 学习任务管理

支持：

- 创建学习任务
- 根据学习计划查询任务
- 修改任务状态
- 删除任务
- 分页查询
- 根据任务状态筛选

数据关系

    User
    │
    └── StudyPlan
    │
    ├── StudyTask
    ├── StudyTask
    └── StudyTask

"StudyTask" 通过 "plan_id" 与学习计划建立业务关联，同时保存 "user_id" 用于权限校验。

---

4. 学习记录管理

用于记录用户实际学习过程。

支持：

- 创建学习记录
- 查询个人学习记录
- 根据学习计划查询学习记录
- 分页查询

数据关系

    User
    │
    ├── StudyPlan
    │      │
    │      ├── StudyTask
    │      │
    │      └── StudyRecord
    │
    └── StudyRecord

学习记录包含 "plan_id"，并可以通过可选的 "task_id" 关联具体学习任务。

因此：

- 学习记录可以属于某个学习计划
- 学习记录可以进一步关联某个具体学习任务
- "task_id" 可以为空

---

AI 学习计划生成

功能介绍

系统通过 DeepSeek API，根据用户输入的学习需求自动生成结构化学习计划。

用户输入
    
    {
    "goal": "学习Java后端开发",
    "days": 30,
    "dailyHours": 3,
    "level": "基础阶段",
    "requirement": "准备Java后端就业"
    }

系统生成

    {
    "title": "Java后端30天学习计划",
    "description": "系统学习Java后端开发技术",
    "tasks": [
    {
    "title": "学习SpringBoot",
    "description": "掌握SpringBoot企业级开发基础"
    }
    ]
    }

实际 AI 返回结果还包含学习计划的起止日期以及任务截止日期。

---

AI 处理流程

    用户输入
    ↓
    生成 Prompt
    ↓
    计算缓存 Key
    ↓
    查询 Redis
    ↓
    缓存命中 ─────────→ 直接返回
    ↓
    缓存未命中
    ↓
    调用 DeepSeek API
    ↓
    解析 AI JSON
    ↓
    AiPlanValidator
    ↓
    业务数据校验
    ↓
    Redis 保存
    ↓
    返回结果

---

Redis 缓存设计

由于 DeepSeek API 调用存在成本和网络延迟，系统针对 AI 学习计划生成结果增加 Redis 缓存。

缓存 Key

ai:plan:{MD5参数}

其中参数由 AI 学习计划生成请求中的关键字段计算得到 MD5。

缓存内容

AI 生成的结构化学习计划 JSON。

缓存时间

30天

Cache Aside Pattern

系统采用 Cache Aside 缓存策略：

1. 根据请求参数计算缓存 Key
2. 查询 Redis
3. 缓存存在时直接返回
4. 缓存不存在时调用 DeepSeek API
5. 对 AI 返回结果进行解析和业务校验
6. 校验成功后写入 Redis
7. 返回结果

实际测试

ECS 部署环境中已经实际验证 Redis 缓存流程：

    第一次请求
    ↓
    Redis 缓存未命中
    ↓
    调用 DeepSeek
    ↓
    AI 调用成功
    ↓
    保存 Redis
    ↓
    返回结果

    第二次相同参数请求
    ↓
    Redis 缓存命中
    ↓
    直接返回缓存结果

第二次请求命中 Redis 后，不再产生新的 DeepSeek API 调用。

---

AI 结果校验

由于大模型输出具有一定随机性，不能直接将 AI 返回结果作为业务数据使用。

因此系统增加 "AiPlanValidator" 对 AI 返回结果进行业务校验。

主要校验：

- 计划是否为空
- 标题是否合法
- 描述是否合法
- 开始日期是否合法
- 结束日期是否合法
- 学习周期是否合法
- 任务列表是否合法
- 任务截止日期是否处于计划时间范围内

只有通过校验的 AI 结果才会进入 Redis 缓存并返回给用户。

---

数据库设计

sys_user 用户表

主要字段：

- id
- username
- password
- nickname
- status
- create_time

---

study_plan 学习计划表

主要字段：

- id
- user_id
- title
- description
- start_date
- end_date
- status

---

study_task 学习任务表

主要字段：

- id
- plan_id
- user_id
- title
- description
- deadline
- status

---

study_record 学习记录表

主要字段：

- id
- user_id
- plan_id
- task_id
- title
- content
- duration
- record_date

其中 "task_id" 为可选字段，用于记录该学习行为是否对应某个具体学习任务。

---

项目启动

本地启动

环境要求

- JDK 17
- Maven
- MySQL 8+
- Redis

配置文件

本地开发使用：

application-local.yml

主要配置：

- MySQL 连接
- Redis 连接
- JWT Secret
- DeepSeek API Key

敏感信息通过环境变量或本地配置提供。

".env"、"application-local.yml" 等敏感配置不会提交到 Git 仓库。

---

Docker 启动

环境要求

- Docker
- Docker Compose
- JDK 17
- Maven

项目 Dockerfile 使用已经构建好的 Spring Boot JAR：

COPY target/ai-study-assistant.jar app.jar

因此首次构建 Docker 镜像前需要先执行：

mvn clean package -DskipTests

然后构建并启动：

docker compose build backend
docker compose up -d

查看容器：

docker compose ps

停止：

docker compose down

项目包含：

- Spring Boot 后端容器
- MySQL 8 容器
- Redis 容器

---

Docker Compose 服务
    
    ┌─────────────────────────────┐
    │        Spring Boot          │
    │        ai-backend           │
    │          :8080              │
    └──────────────┬──────────────┘
    │
           ┌───────┴────────┐
           ↓                ↓
    ┌──────────────┐  ┌──────────────┐
    │    MySQL     │  │    Redis     │
    │   ai-mysql   │  │   ai-redis   │
    │    :3306     │  │    :6379     │
    └──────────────┘  └──────────────┘

生产环境通过 Docker Compose 的环境变量提供：

- "MYSQL_PASSWORD"
- "JWT_SECRET"
- "DEEPSEEK_API_KEY"

敏感配置存放于 ".env"，并通过 ".gitignore" 排除。

---

ECS 部署

项目已完成 Docker Compose 容器化部署，并运行于阿里云 ECS。

服务器上的主要服务：

ai-backend
ai-mysql
ai-redis

后端通过：

8080

端口对外提供 HTTP 服务。

部署后可以通过 ECS 公网 IP 访问接口。

---

接口文档

项目集成 Swagger / OpenAPI。

本地环境

    http://localhost:8080/swagger-ui/index.html

ECS 环境

    http://服务器公网IP:8080/swagger-ui/index.html

Swagger 支持：

- 查看接口
- 查看请求参数
- JWT 认证
- 在线接口调试
- 查看响应结构

项目已在 ECS 部署环境中通过 Swagger 实际验证用户登录、当前用户信息、AI 对话、学习计划等核心接口。

---

项目亮点

1. AI 大模型工程化接入

项目并非简单调用 AI API，而是完成完整的 AI 业务链路：

- DeepSeek Client 封装
- Prompt 设计
- AI API 调用
- JSON 结构化解析
- AI 结果业务校验
- AI 异常处理
- AI 结果 Redis 缓存

实现 AI 能力与传统业务系统的结合。

---

2. Redis 缓存优化

针对 AI API 调用成本较高的问题，设计 AI 学习计划缓存：

- MD5 生成缓存 Key
- Redis 保存 AI 生成结果
- 设置 30 天过期时间
- Cache Aside 缓存策略
- 缓存命中直接返回
- 缓存未命中才调用 DeepSeek

实际测试验证了：

«首次请求调用 DeepSeek 并写入 Redis，后续相同参数请求直接命中缓存，不再产生新的 AI API 调用。»

---

3. JWT 身份认证与权限控制

实现：

- 用户登录
- JWT Token 生成
- Token 解析
- 登录拦截
- UserContext 用户上下文
- 资源归属校验

业务层通过当前用户 ID 对学习计划、学习任务、学习记录进行权限校验，避免越权访问。

---

4. 企业级项目结构

项目采用：

Controller
Service
Repository
Entity
DTO
VO
Exception
Config
Utils

通过分层架构实现业务逻辑与数据访问解耦，提高代码可维护性。

---

5. AI 数据可靠性控制

针对大模型输出存在随机性的问题，引入 "AiPlanValidator" 对 AI 返回结果进行业务校验。

通过：

    AI生成
    ↓
    JSON解析
    ↓
    业务校验
    ↓
    Redis缓存
    ↓
    返回用户

避免未经校验的 AI 数据直接进入系统。

---

6. Docker 容器化部署

使用 Docker Compose 统一管理：

- Spring Boot
- MySQL
- Redis

实现后端应用、数据库和缓存服务的一体化部署，并完成阿里云 ECS 实际部署验证。

---
后续优化方向

当前版本已经完成核心业务和生产环境部署，后续可以进一步扩展：

- AI 流式输出
- 用户学习数据统计与可视化
- 学习效果分析
- 推荐算法
- 日志与监控完善
- 高并发场景下的缓存和数据库优化
- 前后端分离开发

---