# AI Study Assistant 后台系统


## 项目介绍

AI Study Assistant 是一个基于 Spring Boot 开发的 AI 学习计划管理后台系统。

系统结合 DeepSeek 大模型能力，为用户提供智能学习计划生成服务，并通过 Redis 缓存优化 AI 调用效率，降低重复请求带来的接口耗时和 API 调用成本。

项目采用 Controller、Service、Repository 分层架构设计，实现用户认证、学习计划管理、学习任务管理、学习记录管理以及 AI 学习计划生成等核心功能。


---

## 技术栈


### 后端技术

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL
- Redis
- JWT
- Maven


### AI能力

- DeepSeek API
- AI Prompt设计
- AI结果结构化解析
- AI生成结果校验


### 工程能力

- Swagger/OpenAPI接口文档
- 参数校验
- 全局异常处理
- RESTful API设计
- Git版本管理
- Docker
- Docker Compose


---

# 系统架构


## 普通业务流程

用户请求

|

v

Controller层

|

v

Service业务层

|

+-----------+------------+

|                        |

v                        v

MySQL数据库          Redis缓存

系统主要业务数据存储于 MySQL，通过 Redis 提升缓存访问效率。



## AI学习计划生成流程

用户请求

|

v

AiController

|

v

AiPlanService

|

+----------------+

|

查询Redis缓存

|

+----------------+

      |

+-----+-----+

|           |

命中        未命中

|           |

返回缓存       调用DeepSeek API

|

            v

      AI结果解析

            |

            v

    AiPlanValidator校验

            |

            v

      Redis缓存保存

            |

            v

        返回用户

---

# 核心功能


## 1. 用户认证


实现用户注册、登录以及身份认证功能。


主要设计：

- BCrypt密码加密
- JWT Token认证
- 用户上下文管理
- 登录拦截器


认证流程：

用户登录

|

v

校验账号密码

|

v

生成JWT Token

|

v

携带Token访问业务接口

---

## 2. 学习计划管理


支持：

- 创建学习计划
- 查询个人学习计划
- 分页查询
- 条件筛选
- 修改计划状态
- 删除学习计划


同时增加用户资源权限校验：

- 用户只能操作自己的学习计划
- 防止越权访问


---

## 3. 学习任务管理


支持：

- 创建学习任务
- 查询任务
- 修改任务状态
- 删除任务
- 分页查询


任务与学习计划建立关联：

StudyPlan

|

+---- StudyTask

|

+---- StudyTask

|

+---- StudyTask

---

## 4. 学习记录管理


用于记录用户实际学习过程。


支持：

- 创建学习记录
- 查询个人学习记录
- 根据学习计划查询学习记录
- 分页查询


学习记录与学习计划、学习任务建立业务关联：

StudyPlan

|

StudyRecord

|

StudyTask

---

# AI学习计划生成


系统接入 DeepSeek 大模型，根据用户学习目标自动生成学习计划。


用户输入示例：

```json
{
  "goal": "学习Java后端开发",
  "days": 30,
  "dailyHours": 3,
  "level": "基础阶段"
}

系统调用 DeepSeek 后，对返回结果进行解析和校验。

生成结果示例：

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

AI处理流程：

用户输入

    |

    v

生成Prompt

    |

    v

调用DeepSeek API

    |

    v

解析AI返回结果

    |

    v

AiPlanValidator业务校验

    |

    v

返回结构化数据


---

Redis缓存设计

为了避免重复调用 AI 接口，系统设计 AI 学习计划缓存机制。

缓存流程：

请求生成学习计划

        |

        v

生成缓存Key

        |

        v

查询Redis

        |

 +------+------+

 |             |

命中          未命中

 |             |

返回缓存       调用DeepSeek

               |

               v

          保存Redis

               |

               v

          返回结果

缓存设计：

缓存Key：

ai:plan:{请求参数MD5}

缓存内容：

AI生成学习计划JSON数据

缓存有效期：

30天

缓存策略：

采用 Cache Aside Pattern：

1. 查询Redis缓存


2. 缓存命中直接返回


3. 缓存未命中调用DeepSeek


4. AI结果校验通过后写入Redis


5. 返回结果



收益：

减少重复AI调用

降低API调用成本

提升接口响应速度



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

系统主要包含以下数据表：

sys_user 用户表

主要字段：

id

username

password

nickname

status

create_time



---

study_plan 学习计划表

主要字段：

id

user_id

title

description

start_date

end_date

status



---

study_task 学习任务表

主要字段：

id

plan_id

user_id

title

description

deadline

status



---

study_record 学习记录表

主要字段：

id

user_id

plan_id

task_id

title

content

duration

record_date



---

项目启动

方式一：本地启动

环境要求：

JDK 17

Maven

MySQL 8+

Redis


配置文件：

application-local.yml

包含：

MySQL连接配置

Redis配置

DeepSeek API Key


注意：

敏感配置不会提交到 Git。


---

方式二：Docker启动

环境要求：

Docker

Docker Compose


启动：

docker compose up -d

查看运行状态：

docker ps

停止：

docker compose down

当前 Docker 部署包含：

Spring Boot 后端容器

MySQL数据库容器

Redis缓存容器



---

接口文档

项目集成 Swagger/OpenAPI。

本地环境：

http://localhost:8080/swagger-ui/index.html

生产环境：

部署服务器IP:8080/swagger-ui/index.html


---

项目亮点

1. AI大模型工程化接入

不是简单调用AI接口，而是完成：

Prompt设计

API客户端封装

AI结果解析

AI异常处理

AI结果业务校验


实现 AI 能力与后端业务系统结合。


---

2. Redis缓存优化

针对 AI 调用成本较高的问题，引入 Redis 缓存：

MD5生成缓存Key

缓存AI生成结果

设置缓存过期时间


降低重复请求带来的 API 消耗。


---

3. JWT权限控制

实现：

用户身份认证

Token解析

登录拦截

用户资源归属校验


保证用户只能访问自己的数据。


---

4. 企业级后端代码结构

采用：

Controller

Service

Repository

Entity

DTO

VO

Exception

Config

Utils

实现业务代码分层，提高可维护性。


---

5. Docker容器化部署

项目支持 Docker Compose 部署：

Spring Boot 后端容器

MySQL数据库容器

Redis缓存容器


实现开发环境与运行环境统一。


---

后续优化方向

前后端分离开发

AI流式输出

用户学习数据分析

推荐算法优化

系统监控与日志完善