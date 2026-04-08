package com.yhj.scheduler.agent.impl.repository;

import com.yhj.scheduler.agent.impl.entity.AgentHeartbeatEntity;
import com.yhj.scheduler.common.db.repository.BaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Agent Heartbeat Repository
 */
public interface AgentHeartbeatRepository extends BaseRepository<AgentHeartbeatEntity, String> {

    /**
     * Find heartbeat by node ID
     */
    Optional<AgentHeartbeatEntity> findByNodeId(String nodeId);

    /**
     * Find all heartbeats by zone ID
     */
    List<AgentHeartbeatEntity> findByZoneId(String zoneId);

    /**
     * Find heartbeats by heartbeat time range
     */
    List<AgentHeartbeatEntity> findByHeartbeatTimeBetween(LocalDateTime start, LocalDateTime end);

    /**
     * Find latest heartbeat by node ID
     */
    @Query("SELECT h FROM AgentHeartbeatEntity h WHERE h.nodeId = :nodeId " +
           "ORDER BY h.heartbeatTime DESC LIMIT 1")
    Optional<AgentHeartbeatEntity> findLatestByNodeId(@Param("nodeId") String nodeId);

    /**
     * Find latest heartbeats by zone ID
     */
    @Query("SELECT h FROM AgentHeartbeatEntity h WHERE h.zoneId = :zoneId " +
           "ORDER BY h.heartbeatTime DESC")
    List<AgentHeartbeatEntity> findLatestByZoneId(@Param("zoneId") String zoneId);

    /**
     * Find stale heartbeats (no heartbeat since given time)
     */
    @Query("SELECT h FROM AgentHeartbeatEntity h WHERE h.heartbeatTime < :threshold")
    List<AgentHeartbeatEntity> findStaleHeartbeats(@Param("threshold") LocalDateTime threshold);

    /**
     * Delete heartbeats older than given time
     */
    @Query("DELETE FROM AgentHeartbeatEntity h WHERE h.heartbeatTime < :threshold")
    void deleteOldHeartbeats(@Param("threshold") LocalDateTime threshold);
}