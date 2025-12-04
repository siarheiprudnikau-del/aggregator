package com.store.aggregator.handlers;

import com.sap.cds.services.EventContext;
import com.sap.cds.services.handler.EventHandler;
import com.store.aggregator.logger.EntityLogger;

import java.util.List;

public abstract class AggregatorEventHandler<MainEntity> implements EventHandler {
    /**
     * Logger for main application entity.
     */
    private EntityLogger<MainEntity> logger = new EntityLogger<>();

    /**
     * Getter for logger.
     * @return Logger
     */
    public EntityLogger<MainEntity> getLogger() {
        return logger;
    }

    /**
     * Setter for logger.
     * @param logger Logger
     */
    public void setLogger(final EntityLogger<MainEntity> logger) {
        this.logger = logger;
    }

    /**
     * READ, CREATE, UPDATE, DELETE events handler.
     * @param context  the context
     * @param entity  List of items
     */
    public abstract void afterAny(
            EventContext context,
            List<MainEntity> entity
    );
}
