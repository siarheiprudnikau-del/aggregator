package com.store.aggregator.dao;

import com.sap.cds.Result;
import com.sap.cds.ql.Select;
import com.sap.cds.ql.cqn.CqnSelect;
import com.sap.cds.services.persistence.PersistenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

import static cds.gen.db.store.Store_.STORES;

@Component
public class StoresDao {

    /** DB service instance. */
    @Autowired
    private PersistenceService persistenceService;

    public Result getStoresByIds(final List<String> storeIds) {
        CqnSelect select = Select.from(STORES)
                .where(s -> s.ID().in(storeIds));

        Result result = persistenceService.run(select);
        return result;
    }
}
