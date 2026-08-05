# 星链导购助手（StarCart Assistant）

一个基于 Spring Boot、Spring AI 思路构建的对话式电商助手示例。项目名称和教程中的名称不同，代码保留了教程中的核心架构思想，并逐节实现了可运行的本地版本。

## 项目定位

星链导购助手将自然语言购物咨询与商品知识检索、购物车、订单和售后流程连接起来：

- 用对话理解商品需求，并返回结构化推荐商品；
- 用 RAG / pgvector 承载商品与政策知识；
- 用 Function Calling 风格工具处理购物车、订单、支付、收货、评价和售后；
- 用本地 MCP 路由统一连接商品中心和订单中心；
- 用多轮会话、工作流状态和语义路由控制复杂业务流程。

## 技术栈

- Java 17、Spring Boot 3.4、Maven
- Spring Web、Thymeleaf、Validation
- Spring AI VectorStore、PostgreSQL + pgvector
- Redis（推荐缓存）、MongoDB（可选历史存储）
- OpenFeign、Spring AI `@Tool`、本地 MCP 抽象
- RAG、Token 分片、Top-K 检索、Graph 风格工作流、Embedding 语义路由

## 当前功能

1. 项目骨架与 Thymeleaf 页面：推荐、对话、购物车、订单、收藏、支付。
2. 商品分页同步到向量库，稳定文档 ID 保证重复同步幂等。
3. 每日精选与猜你喜欢：Redis 优先、默认配置兜底、定时刷新开关。
4. 对话返回 `answer + products`，前端直接渲染商品卡片。
5. 购物车添加、修改、删除、清空、查询，并使用确定性意图路由保护写操作。
6. 订单确认、提交、列表、详情、取消、模拟支付、确认收货、评价。
7. 仅退款 / 退货退款申请及售后状态查询。
8. 本地 MCP：`product-center`、`order-center` 服务注册与统一调用。
9. 独立 Prompt / RAG 服务、Agent 集中编排、多会话历史。
10. RAG 文档分片、Top-K 检索、工作流状态路由和轻量语义意图路由。

## 本地运行

### 必备环境

- JDK 17
- Maven 3.8+
- PostgreSQL 14+（使用 pgvector 时需要 `vector` 扩展）

Redis、MongoDB、DashScope 和商城中心服务均为可选增强；未连接时，项目中的推荐、历史和订单示例会使用本地降级实现。

### 启动 PostgreSQL + pgvector

```bash
docker run -d --name starcart-postgres -p 5432:5432 \
  -e POSTGRES_PASSWORD=123456 \
  -e POSTGRES_DB=sra_vector_store ankane/pgvector
```

如使用本机 PostgreSQL，请先创建数据库并执行：

```sql
CREATE EXTENSION IF NOT EXISTS vector;
```

### 可选依赖

```bash
docker run -d --name starcart-redis -p 6379:6379 redis:7
docker run -d --name starcart-mongo -p 27017:27017 mongo:6
```

### 配置与启动

推荐先关闭未部署的 Nacos：

```powershell
$env:JAVA_HOME = 'D:\JDK17\install'
$env:SRA_INGESTION_ENABLED = 'false'
$env:SRA_RECOMMENDATION_REFRESH_ENABLED = 'false'
& 'D:\maven\package\apache-maven-3.9.11-bin\apache-maven-3.9.11\bin\mvn.cmd' spring-boot:run `
  "-Dspring-boot.run.jvmArguments=-Dspring.cloud.nacos.config.enabled=false -Dspring.cloud.nacos.discovery.enabled=false"
```

如需启用真实 Embedding / 对话模型，配置：

```powershell
$env:DASHSCOPE_API_KEY = 'your-api-key'
$env:SRA_INGESTION_ENABLED = 'true'
```

主要配置位于 [application.yml](src/main/resources/application.yml)。

## 页面与 API

- 首页：`http://localhost:8028/`
- AI 对话：`http://localhost:8028/chat`
- 购物车：`http://localhost:8028/cart`
- 订单：`http://localhost:8028/orders`
- 推荐 API：`POST /api/assistant/recommendations`
- 对话 API：`POST /api/assistant/chat`
- MCP 调用：由 `LocalMcpClient` 按服务名和工具名路由

## 架构概要

```text
用户消息
   ↓
语义路由 / 规则强覆盖
   ├─ CHAT：Prompt + Memory
   ├─ RECOMMENDATION：RAG Top-K → 商品卡片
   ├─ TOOL：购物车 / 订单 / 支付 / 售后工具
   └─ WORKFLOW：工作流状态节点逐步推进
             ↓
       本地工具或 MCP 服务
             ↓
       结构化结果 + 可读回复
```

涉及真实交易的操作应在生产环境增加用户身份、权限校验、幂等键、审计日志和二次确认。本仓库中的订单、支付及售后实现主要用于教程演示和本地联调。

## 验证

```bash
mvn test
```

当前测试覆盖文档分片、RAG/Prompt 基础行为、购物车、订单、会话、MCP、工作流和语义路由。

## 教程对应关系

`html/` 目录保存了原始教程。系统架构、本地运行和 Agent 简历类文章已作为设计与运行参考；第 02–18 节的代码实现均按章节完成，并分别提交到 Git。

