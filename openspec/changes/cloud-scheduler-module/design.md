# Cloud Scheduler Module - Technical Design

## Context

### 背景

本项目是一个企业级云计算调度器模块，遵循 `/home/admin/workspace/ai-spec.md` 技术规范，使用 Java 21 + Spring Boot 3.4.x 技术栈构建。

### 约束

- **包命名**: `com.yhj.scheduler`
- **JDK**: 21 (LTS) + 虚拟线程
- **Spring Boot**: 3.4.x
- **Maven**: 3.9.x 多模块结构
- **ORM**: Spring Data JPA + Hibernate 6.x (禁止 MyBatis)
- **数据库**: MySQL 8.0+ + Flyway 版本管理
- **消息队列**: Kafka 3.x + Kafka Streams
- **测试覆盖率**: 90% (行 + 分支)
- **API 规范**: `/api/v1/` 前缀 + `ApiResponse` 统一响应

### 架构原则

- **模块独立**: *-api / *-service 分离，接口优先
- **两级调度**: Global (Zone 选择) + Local (节点选择)
- **无状态服务**: 调度器实例无状态，状态全在 MySQL + Kafka
- **最终一致**: 允许短暂不一致，追求高吞吐

## Goals / Non-Goals

**Goals:**

1. 实现两级调度架构，支持 VM 和 Pod 统一抽象
2. 达成 P99 < 50ms 调度延迟，> 3000 TPS 吞吐量
3. 实现装箱优先的打分策略，优化资源利用率
4. 支持动态权重配置，适应不同业务场景
5. 实现 Zone 容量压力分级和自动扩缩容
6. 实现基于 Kafka Streams 的实时容量聚合
7. 支持超卖机制和异步资源回收
8. 实现完整的故障恢复机制

**Non-Goals:**

1. 不支持跨云/多云调度（仅单云内部调度）
2. 不实现工作负载实际启动/停止（由底层 OpenStack/K8s 负责）
3. 不实现资源计费和账单功能
4. 不实现用户权限管理（假设已有认证层）
5. 不实现 GPU 细粒度调度（仅计数分配）

## Decisions

### D1: 两级调度架构

**决策**: 采用两级调度，Global 负责 Zone 选择，Local 负责节点选择

**理由**:
- 降低单点复杂度，每级职责单一
- Zone 级可聚合容量视图，减少跨 Zone 信息同步
- 支持按 Zone 分片，天然隔离，减少锁竞争

**备选方案**:
- 单体调度器: 简单但成为瓶颈，难以扩展
- 三级调度 (Region/Zone/Node): 过度设计，增加延迟

```
┌─────────────────────────────────────────────────────────────────┐
│                         API Gateway                             │
│                    Zone Selection (Stage 1)                     │
│                 输入: Zone Capacity View (Kafka)                │
│                 输出: Selected Zone → Kafka Partition           │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                     Scheduler Shard                             │
│                  Node Selection (Stage 2)                       │
│              输入: Node Cache (内存) + Workload Request         │
│              输出: Binding → MySQL (async)                      │
└─────────────────────────────────────────────────────────────────┘
```

### D2: 分片调度策略

**决策**: 按 Zone 分片，每个 Shard 单线程处理

**理由**:
- 天然隔离，跨 Zone 调度不竞争
- 单线程保证分片内顺序，简化并发控制
- 可水平扩展 Shard 数量应对 Zone 数增长

**备选方案**:
- 按 NodeGroup 分片: 更细粒度但管理复杂
- 随机分片: 无法利用 Zone 本地性

```
Shard 1 (Zone-A) → Kafka Partition 0 → 单线程 Executor
Shard 2 (Zone-B) → Kafka Partition 1 → 单线程 Executor
Shard N (Zone-N) → Kafka Partition N-1 → 单线程 Executor
```

### D3: 状态存储策略

**决策**: 内存缓存 + MySQL 异步持久化

**理由**:
- 调度读内存 < 1ms，满足 P99 < 50ms 延迟
- MySQL 作为持久化 Truth，支持故障恢复
- 异步写入减少数据库压力

**备选方案**:
- 全部走 MySQL: 吞吐量受限，乐观锁冲突率高
- 全部走 Redis: 成本高，持久化复杂

```
┌───────────────┐     ┌───────────────┐     ┌───────────────┐
│   Schedule    │────▶│  Node Cache   │────▶│    MySQL      │
│   Request     │     │   (内存)       │     │  (异步持久化)  │
│               │     │   < 1ms       │     │  100-500ms    │
└───────────────┘     └───────────────┘     └───────────────┘
```

### D4: Zone 容量聚合

**决策**: 使用 Kafka Streams 实时聚合

**理由**:
- 实时性好，延迟 < 150ms (vs MySQL 定期同步 ~5s)
- 事件驱动，自动处理增量更新
- 状态持久化到 Kafka，支持故障恢复

**备选方案**:
- MySQL 定期聚合: 延迟高 (5s+)，实时性差
- Redis + 发布订阅: 架构复杂，额外依赖

```
node-status topic ─┐
                   ├──▶ Kafka Streams Aggregator ──▶ zone-capacity topic
binding-events topic┘                                         │
                                                              ▼
                                                     API Gateway Consumer
```

### D5: 打分策略

**决策**: Most Requested (装箱优先)

**理由**:
- 优先选择已分配较多的节点，提高装箱率
- 成本优化：满载节点优先，空节点可用于大容器
- 符合云厂商资源利用最大化目标

**备选方案**:
- Least Requested: K8s 默认，分散部署，可用性高但碎片多
- Balanced: 中庸，无明确优化目标

```
Score(node) = w1 * cpuUtilization + w2 * memUtilization + w3 * costWeight
            = 0.3 * (allocated_cpu / capacity_cpu)
            + 0.3 * (allocated_mem / capacity_mem)
            + 0.2 * (-cost_per_cpu / max_cost)
```

### D6: 权重配置

**决策**: MySQL 存储 + 内存缓存 + 定期刷新

**理由**:
- 持久化保证配置不丢失
- 内存缓存保证读取性能
- 定期刷新 (10s) 保证最终一致

**备选方案**:
- 配置文件: 需重启，不灵活
- 分布式配置中心: 架构复杂，过度设计

```
Admin API ──▶ MySQL (scoring_weights 表) ──┐
                                            │ 定期刷新 (10s)
                                            ▼
                                    Scheduler (内存缓存)
```

### D7: 超卖机制

**决策**: 允许一定程度超卖 + 异步回收

**理由**:
- 工作负载通常不会同时满载，提高资源利用率
- 异步监控实际使用，超阈值时触发迁移/驱逐
- 提升整体装箱率和成本效益

**风险控制**:
```
可超卖额度 = 总容量 × 超卖系数 (默认 20%)
超卖检测: 每 5-10s 检查实际使用率
阈值触发: 使用率 > 90% 时启动迁移
```

### D8: 故障恢复

**决策**: MySQL 重放未完成绑定 + Reconciler 校准

**理由**:
- MySQL 是 Truth，所有绑定状态持久化
- 重放窗口限制 (5分钟) 保证恢复速度
- Reconciler 定期校准内存与 MySQL 一致性

**恢复流程**:
```
1. 从 MySQL 加载节点基础信息
2. 查询最近 5 分钟的 PENDING/CONFIRMED 绑定
3. 重放绑定，恢复内存 allocated 状态
4. 继续 Kafka 消费，处理积压请求
```

### D9: Agent 通信

**决策**: Kafka 推送 + 心跳超时检测

**理由**:
- 解耦 Agent 和 Scheduler，支持多实例
- Kafka 提供消息持久化和重放
- 心跳机制检测 Agent 故障

**超时策略**:
```
心跳间隔: 30s
超时阈值: 90s (3个周期)
故障处理: 标记节点 UNREACHABLE，触发绑定迁移
```

### D10: 并发模型

**决策**: JDK 21 虚拟线程

**理由**:
- 轻量级线程，支持大量并发任务
- 简化异步代码，避免回调地狱
- 与现有 Spring 生态无缝集成

**使用场景**:
```java
// 调度请求处理
ExecutorService virtualThreadExecutor = Executors.newVirtualThreadPerTaskExecutor();
Future<SchedulingResult> future = virtualThreadExecutor.submit(() -> doSchedule(request));
return future.get(50, TimeUnit.MILLISECONDS);
```

## Risks / Trade-offs

### R1: Kafka 集群故障

**风险**: Kafka 不可用导致调度停止

**缓解**:
- Kafka 集群化部署，至少 3 节点
- 调度器本地缓存节点状态，短时间可降级运行
- 提供 MySQL 直接查询的降级路径

### R2: 内存状态漂移

**风险**: 内存与 MySQL 状态不一致

**缓解**:
- Reconciler 每 5 分钟校准
- 所有绑定操作写入 MySQL
- 启动时从 MySQL 完整加载

### R3: 热点 Zone

**风险**: 某些 Zone 过载，其他 Zone 空闲

**缓解**:
- Most Requested 打分会分散到低利用率 Zone
- Zone 压力分级限制低优先级请求
- 自动扩容增加热点 Zone 容量

### R4: 超卖过度

**风险**: 超卖导致节点资源耗尽

**缓解**:
- 设置超卖额度上限 (20%)
- 监控实际使用率
- 优先驱逐 preemptible 工作负载

### R5: 调度延迟抖动

**风险**: P99 延迟超过 50ms 目标

**缓解**:
- 单线程处理保证可预测性
- JVM GC 优化 (ZGC)
- 监控 P99 并告警

### R6: Zone 容量聚合延迟

**风险**: Zone 容量视图不实时，错误路由

**缓解**:
- Kafka Streams 保证低延迟 (< 150ms)
- API Gateway 本地缓存 + 快速失败
- 调度失败时重新路由

## Migration Plan

### Phase 1: 基础设施 (Week 1)

1. 创建 Maven 多模块项目结构
2. 实现 scheduler-common 和 scheduler-common-db
3. 配置 MySQL 数据源和 Flyway 迁移脚本
4. 配置 Kafka Topics

### Phase 2: 核心模型 (Week 2)

1. 实现 workload-api 和 workload-service
2. 实现 node-api 和 node-service
3. 实现 zone-api 和 zone-service
4. 创建 Flyway 迁移脚本 (nodes, bindings, zone_capacity 等表)

### Phase 3: 调度核心 (Week 3-4)

1. 实现 scheduling-api 接口定义
2. 实现 NodeCache 和 ZoneBasedSchedulerShard
3. 实现 Most Requested 打分策略
4. 实现 SchedulingPipeline (Filter → Score → Bind)
5. 实现 AsyncPersister 异步持久化

### Phase 4: 容量聚合 (Week 5)

1. 实现 aggregator-service (Kafka Streams)
2. 实现 gateway-service Zone Capacity View
3. 实现 ZoneSelector Zone 选择逻辑

### Phase 5: 高级特性 (Week 6)

1. 实现 admin-service 权重配置 API
2. 实现 scaler-service 自动扩缩容
3. 实现 agent-service 心跳监控
4. 实现 recovery-service 故障恢复

### Phase 6: 测试与文档 (Week 7)

1. 单元测试 (目标 90% 覆盖率)
2. 集成测试
3. E2E 测试 (Python + pytest)
4. 架构文档和 API 文档

### Rollback Strategy

- 每个模块独立部署，可单独回滚
- 数据库迁移使用 Flyway version，支持回滚
- Kafka Topics 保留历史数据，支持重新消费

## Open Questions

1. **GPU 调度粒度**: 当前仅支持 GPU 计数分配，是否需要支持 GPU 型号/显存粒度调度？
   - 建议: V1 不支持，后续根据需求扩展

2. **跨 Region 调度**: 是否需要在 Global Scheduler 层增加 Region 选择？
   - 建议: V1 仅支持单 Region，后续扩展

3. **工作负载亲和性复杂度**: 是否需要支持跨节点亲和性 (如 PodAntiAffinity)?
   - 建议: V1 支持节点级亲和性，跨节点亲和性后续扩展

4. **资源预留**: 是否需要支持资源预留 (Reserved Capacity)?
   - 建议: V1 通过 oversellBudget 机制间接支持

5. **监控告警集成**: 是否需要集成 Prometheus/Grafana?
   - 建议: V1 提供 /actuator/prometheus 端点，由外部系统集成