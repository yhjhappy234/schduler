# Cloud Scheduler Module

## Why

构建一个企业级云计算调度器模块，支持 VM 和容器 Pod 两级调度，实现高吞吐量（每秒数千次）、低延迟（P99 < 50ms）的工作负载调度能力，优化资源装箱率和成本效益。

当前云计算平台缺乏统一的工作负载调度抽象，VM 和容器调度割裂，资源利用率低，成本难以优化。

## What Changes

### 新增能力

- **两级调度架构**: 全局调度器负责 Region/Zone 选择，本地调度器负责节点选择和资源分配
- **统一工作负载抽象**: VM 和 Pod 使用相同的资源描述模型，通过统一的调度流水线处理
- **Most Requested 打分策略**: 优先选择已分配较多的节点，提高装箱率，优化成本
- **动态权重配置**: 支持通过 API 动态调整打分权重，适应不同业务场景
- **Zone 容量压力分级**: READY/PRESSURE/CRITICAL/DRAINING 四级状态，分级处理请求
- **Kafka 流式聚合**: 实时聚合 Zone 容量信息，延迟 < 150ms
- **分片调度**: 按 Zone 分片，单线程处理保证顺序，支持水平扩展
- **超卖机制**: 允许一定程度超卖，配合异步回收机制
- **Agent 推送**: 节点状态主动推送 + 心跳超时检测
- **故障恢复**: MySQL 重放未完成绑定，快速恢复调度状态

### 技术变更

- 新增 `scheduler-platform` Maven 多模块项目
- 新增 Kafka Topics: node-status, binding-events, zone-capacity, workload-scheduling
- 新增 MySQL 表: nodes, bindings, zone_capacity, workloads, scoring_weights, scale_policies
- 集成 Kafka Streams 实现 Zone 容量聚合
- 使用 JDK 21 虚拟线程处理高并发调度

## Capabilities

### New Capabilities

- `workload-management`: 工作负载的创建、查询、状态管理，支持 VM 和 Pod 统一抽象
- `node-management`: 节点注册、状态管理、心跳监控、资源追踪
- `zone-management`: Zone 容量聚合、压力状态管理、扩缩容策略配置
- `scheduling-core`: 两级调度流水线、过滤-打分-绑定、Most Requested 打分策略
- `scheduling-weight-config`: 动态打分权重配置，支持不同工作负载类型
- `zone-pressure-handling`: Zone 压力分级机制，请求优先级过滤，自动扩容触发
- `binding-lifecycle`: 绑定创建、确认、释放、超时恢复
- `agent-communication`: Agent 状态推送、心跳检测、节点故障处理
- `capacity-aggregation`: Kafka Streams 实时聚合 Zone 容量
- `auto-scaling`: Zone 自动扩缩容，压力检测，扩容策略执行

### Modified Capabilities

- 无（新模块，无现有规格修改）

## Impact

### 代码结构

```
scheduler-platform/
├── scheduler-common/           # 公共工具
├── scheduler-common-db/        # JPA 基础设施
├── workload-api/               # 工作负载接口
├── workload-service/           # 工作负载实现
├── node-api/                   # 节点管理接口
├── node-service/               # 节点管理实现
├── zone-api/                   # Zone 管理接口
├── zone-service/               # Zone 管理实现
├── scheduling-api/             # 调度核心接口
├── scheduling-service/         # 调度核心实现
├── gateway-api/                # API Gateway 接口
├── gateway-service/            # API Gateway 实现
├── aggregator-service/         # Kafka Streams 聚合器
├── agent-api/                  # Agent 通信接口
├── agent-service/              # Agent 通信实现
├── scaler-api/                 # 自动扩缩容接口
├── scaler-service/             # 自动扩缩容实现
├── admin-api/                  # 管理 API 接口
├── admin-service/              # 管理 API 实现
└── scheduler-app/              # 聚合启动器
```

### API 端点

- `POST /api/v1/workloads` - 创建工作负载
- `GET /api/v1/workloads/{id}` - 查询工作负载
- `POST /api/v1/scheduling/schedule` - 调度工作负载
- `GET /api/v1/scheduling/status/{workloadId}` - 查询调度状态
- `POST /api/v1/scheduling/bindings/{id}/confirm` - 确认绑定
- `POST /api/v1/scheduling/bindings/{id}/release` - 释放绑定
- `GET /api/v1/admin/scoring-weights` - 查询打分权重
- `POST /api/v1/admin/scoring-weights` - 创建打分权重配置
- `PUT /api/v1/admin/scoring-weights/{id}` - 更新打分权重
- `GET /api/v1/zones` - 查询 Zone 列表及状态
- `POST /api/v1/zones/{id}/drain` - 触发 Zone 排水

### 外部依赖

- MySQL 8.0+ (持久化存储)
- Kafka 3.x (消息队列、流处理)
- JDK 21 (虚拟线程)
- Spring Boot 3.4.x
- Spring Data JPA + Hibernate 6.x
- Spring Kafka + Kafka Streams

### 性能指标

- 调度延迟: P99 < 50ms
- Zone 容量更新延迟: P99 < 150ms
- 调度吞吐量: > 3000 次/秒
- 测试覆盖率: ≥ 90% (行 + 分支)