package com.yhj.scheduler.config;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;
import org.springframework.transaction.support.TransactionSynchronizationManager;

/**
 * Routing datasource that determines which datasource to use
 * based on the current transaction state.
 *
 * Uses write datasource for write operations (non-read-only transactions).
 * Uses read datasource for read operations (read-only transactions).
 */
public class ReplicationRoutingDataSource extends AbstractRoutingDataSource {

    public static final String WRITE = "write";
    public static final String READ = "read";

    @Override
    protected Object determineCurrentLookupKey() {
        // Check if current transaction is read-only
        if (TransactionSynchronizationManager.isCurrentTransactionReadOnly()) {
            return READ;
        }
        return WRITE;
    }
}