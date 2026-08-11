AI Study Assistant 后台系统

项目介绍

AI Study Assistant 是一个基于 Spring Boot 开发的智能学习计划管理后台系统。

系统接入 DeepSeek 大模型能力，根据用户输入的学习目标、学习周期、每日学习时间等信息，自动生成结构化学习计划。

同时结合 Redis 缓存机制降低 AI 接口重复调用，提高系统响应速度，并通过 JWT 实现用户身份认证和资源权限控制。

项目采用 Controller、Service、Repository 分层架构设计，实现用户管理、学习计划管理、学习任务管理、学习记录管理以及 AI 学习计划生成等核心业务功能。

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

AI能力

- DeepSeek API
- Prompt设计
- AI接口封装
- AI返回结果JSON解析
- AI生成结果业务校验

工程能力

- JWT身份认证
- Swagger/OpenAPI接口文档
- 参数校验
- 全局异常处理
- RESTful API设计
- Git版本管理
- Docker
- Docker Compose

---

系统架构

普通业务流程

用户请求

↓

Controller层

↓

Service业务层

↓

Repository层

↓

MySQL数据库

系统主要业务数据存储于 MySQL。

Redis主要用于缓存高频访问数据以及 AI 生成结果。

---

AI学习计划生成流程

用户请求

↓

AiController

↓

AiPlanService

↓

查询Redis缓存

↓

    ┌──────────────┐
    │              │
命中            未命中

    │              │
返回缓存       调用DeepSeek API

                   ↓

            AI结果解析

                   ↓

            AiPlanValidator校验

                   ↓

            Redis缓存保存

                   ↓

                返回用户

---

核心功能

1. 用户认证模块

实现用户注册、登录以及身份认证。

主要功能：

- 用户注册
- 用户登录
- 获取当前用户信息

技术实现：

- BCrypt密码加密
- JWT Token认证
- 登录拦截器
- 用户上下文管理

认证流程：

用户登录

↓

校验账号密码

↓

生成JWT Token

↓

携带Token访问接口

↓

解析用户身份

---

2. 学习计划管理

支持：

- 创建学习计划
- 查询个人学习计划
- 分页查询
- 状态筛选
- 修改学习计划
- 删除学习计划

权限设计：

- 用户只能操作自己的学习计划
- 防止越权访问其他用户数据

---

3. 学习任务管理

支持：

- 创建学习任务
- 根据计划查询任务
- 修改任务状态
- 删除任务
- 分页查询

数据关系：

StudyPlan

    |

    +---- StudyTask

    |

    +---- StudyTask

    |

    +---- StudyTask

---

4. 学习记录管理

用于记录用户实际学习过程。

支持：

- 创建学习记录
- 查询个人学习记录
- 根据学习计划查询记录
- 分页查询

业务关系：

StudyPlan

    |

StudyTask

    |

StudyRecord

---

AI学习计划生成

功能介绍

系统通过 DeepSeek API 根据用户需求自动生成学习计划。

用户输入：

{
"goal": "学习Java后端开发",
"days": 30,
"dailyHours": 3,
"level": "基础阶段",
"requirement": "准备Java后端就业"
}

系统生成：

{
"title": "Java后端30天学习计划",
"description": "系统学习Java后端开发技术",
"tasks": [
{
"title": "学习SpringBoot",
"description": "掌握企业级开发基础"
}
]
}

---

AI处理流程

用户输入

↓

生成Prompt

↓

调用DeepSeek API

↓

解析JSON结果

↓

AiPlanValidator校验

↓

Redis缓存

↓

返回结果

---

Redis缓存设计

由于 AI 接口调用成本较高，系统针对 AI 学习计划生成增加 Redis 缓存。

缓存流程

请求生成学习计划

↓

根据参数生成Key

↓

查询Redis

↓

       ┌──────────┐
       │          │

     命中       未命中

       │          │

返回缓存    调用DeepSeek

                  ↓

             校验结果

                  ↓

             保存Redis

                  ↓

             返回结果

缓存设计

缓存Key：

ai:plan:{MD5参数}

缓存内容：

AI生成学习计划JSON

缓存时间：

30天

采用 Cache Aside Pattern：

1. 查询Redis缓存

2. 缓存存在直接返回

3. 缓存不存在调用AI

4. AI结果校验成功后写入Redis

5. 返回结果

收益：

- 减少重复AI调用
- 降低API成本
- 提升响应速度

---

AI结果校验

由于大模型输出存在一定随机性，系统增加 AI 结果校验层。

AiPlanValidator负责：

- 校验计划是否为空
- 校验标题
- 校验描述
- 校验日期合法性
- 校验任务列表
- 校验任务截止日期范围

避免非法AI数据进入业务系统。

---

数据库设计

sys_user 用户表

字段：

- id
- username
- password
- nickname
- status
- create_time

---

study_plan 学习计划表

字段：

- id
- user_id
- title
- description
- start_date
- end_date
- status

---

study_task 学习任务表

字段：

- id
- plan_id
- user_id
- title
- description
- deadline
- status

---

study_record 学习记录表

字段：

- id
- user_id
- plan_id
- task_id
- title
- content
- duration
- record_date

---

项目启动

本地启动

环境要求：

- JDK 17
- Maven
- MySQL 8+
- Redis

配置：

application-local.yml

包含：

- MySQL连接配置
- Redis配置
- DeepSeek配置

敏感信息：

- API Key
- 数据库密码

不会提交到 Git。

---

Docker启动

环境要求：

- Docker
- Docker Compose

启动：

docker compose up -d

查看：

docker ps

停止：

docker compose down

包含：

- Spring Boot后端容器
- MySQL数据库容器
- Redis缓存容器

---

接口文档

系统集成 Swagger/OpenAPI。

访问：

http://localhost:8080/swagger-ui/index.html

支持：

- JWT认证测试
- 接口调试
- 参数查看

---

项目亮点

1. AI大模型工程化接入

不是简单调用AI接口，而是完成：

- AI Client封装
- Prompt设计
- API调用
- JSON结构化解析
- AI异常处理
- AI结果业务校验

实现AI能力与业务系统结合。

---

2. Redis缓存优化

针对AI接口成本高的问题：

- MD5生成缓存Key
- Redis缓存AI结果
- 设置过期时间
- Cache Aside缓存策略

降低重复调用成本。

---

3. JWT权限控制

实现：

- 用户身份认证
- Token解析
- 登录拦截
- 用户资源权限校验

保证用户只能访问自己的数据。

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

提高代码可维护性。

---

5. Docker容器化部署

支持：

- Spring Boot容器化
- MySQL容器化
- Redis容器化
- Docker Compose统一启动

实现开发环境和运行环境统一。

---

后续优化方向

- 前后端分离开发
- AI流式输出
- 用户学习数据分析
- 推荐算法优化
- 日志监控完善
- 系统性能优化