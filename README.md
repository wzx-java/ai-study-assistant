# AI Study Assistant 后台系统

## 项目介绍

AI Study Assistant 是一个基于 Spring Boot 开发的智能学习助手后台系统。

系统结合 DeepSeek 大模型能力，为用户提供 AI 学习计划生成服务，并通过 Redis 缓存优化 AI 调用效率，降低重复请求带来的接口耗时和 API 成本。

项目采用典型后端分层架构设计，实现用户管理、学习计划管理、学习任务管理、AI 智能生成等核心功能。

---

## 技术栈

### 后端技术

- Java 17
- Spring Boot 4
- Spring MVC
- Spring Data JPA
- MySQL
- Redis
- JWT
- Hibernate
- Maven


### AI能力

- DeepSeek API
- AI Prompt设计
- AI结果结构化解析
- AI生成结果业务校验


### 工程能力

- Swagger/OpenAPI接口文档
- 参数校验
- 全局异常处理
- RESTful API设计
- Git版本管理


---

## 系统架构

用户请求
|
v
Controller层
|
v
Service业务层
|
+----------+----------+
|                     |
v                     v
MySQL数据库          Redis缓存
|
v

用户/计划/任务数据

AI学习计划生成流程：

用户请求 | v AiController | v AiPlanService | +---- 查询Redis缓存 | | 命中 | +---- 返回缓存数据 | | | 未命中 v DeepSeek API | v AI结果解析 | v AiPlanValidator数据校验 | v Redis缓存保存 | v 返回用户

---

## 核心功能

### 1. 用户认证

实现用户注册、登录功能。

主要设计：

- BCrypt密码加密
- JWT Token认证
- 用户上下文管理
- 登录拦截器


流程：

用户登录 | v 校验账号密码 | v 生成JWT Token | v 后续请求携带Token访问接口

---

### 2. 学习计划管理

支持：

- 创建学习计划
- 查询个人计划
- 分页查询
- 条件筛选
- 修改计划状态
- 删除计划


同时增加用户资源权限校验：

- 用户只能操作自己的学习计划
- 防止越权访问


---

### 3. 学习任务管理

支持：

- 创建任务
- 查询任务
- 修改任务状态
- 删除任务
- 分页查询


任务与学习计划关联：

StudyPlan

+---- StudyTask
+---- StudyTask
+---- StudyTask

---

## AI学习计划生成

系统接入 DeepSeek 大模型，实现根据用户输入自动生成学习计划。


用户输入：

```json
{
  "goal":"学习Java后端开发",
  "days":30,
  "dailyHours":3,
  "level":"基础阶段"
}

系统生成：

{
  "title":"Java后端30天学习计划",
  "description":"系统学习Java后端开发技术",
  "tasks":[
    {
      "title":"学习SpringBoot",
      "description":"掌握企业级开发基础"
    }
  ]
}


---

Redis缓存设计

为了避免重复调用 AI 接口，系统设计 AI 计划缓存机制。

缓存流程：

请求生成学习计划

        |
        v

生成缓存Key

        |
        v

查询Redis

        |
   +----+----+
   |         |
 命中       未命中

   |          |
返回缓存      调用DeepSeek

              |
              v

          保存Redis

              |
              v

          返回结果

缓存Key设计：

ai:plan:{请求参数MD5}

缓存有效期：

30天

收益：

减少重复AI调用

降低API成本

提升响应速度



---

AI结果校验

由于大模型输出存在一定不确定性，系统增加 AI 数据校验层。

AiPlanValidator负责校验：

计划标题

计划描述

日期合法性

任务列表

任务标题


避免非法数据进入业务系统。


---

数据库设计

主要数据表：

用户表

User

字段：

id

username

password

nickname

status


学习计划表

StudyPlan

字段：

id

userId

title

description

startDate

endDate

status


学习任务表

StudyTask

字段：

id

planId

userId

title

description

deadline

status



---

项目启动

环境要求

JDK 17

MySQL 8+

Redis


配置文件

开发环境配置：

application-local.yml

包含：

MySQL连接配置

Redis配置

DeepSeek API Key


注意：

敏感配置不会提交到Git。


---

接口文档

项目启动后访问：

http://localhost:8080/swagger-ui/index.html


---

项目亮点

1. AI大模型工程化接入

不是简单调用接口，而是完成：

Prompt设计

API封装

JSON结构化解析

AI异常处理

AI结果校验


2. Redis缓存优化

通过缓存减少重复AI请求，提高系统性能。

3. JWT权限控制

实现用户身份认证以及资源归属校验。

4. 企业级代码结构

采用：

Controller

Service

Repository

Entity

DTO

VO

Exception

Config

分层设计。


---

后续优化方向

前后端分离开发

Docker部署

AI流式输出

用户学习数据分析

推荐算法优化