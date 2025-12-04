package com.store.aggregator.dao;

import com.sap.cds.Result;
import com.sap.cds.ql.Select;
import com.sap.cds.ql.cqn.CqnSelect;
import com.sap.cds.services.persistence.PersistenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static cds.gen.db.store.Store_.STORE_LAPTOPS;

@Component
public class StoreLaptopsDao {

    /** DB service instance. */
    @Autowired
    private PersistenceService persistenceService;

    public Result getStoresLaptops(final String laptopId) {
        CqnSelect select =
                Select.from(STORE_LAPTOPS)
                        .columns(sl -> sl.store_ID())
                        .where(sl -> sl.laptop_ID().eq(laptopId));

        Result result = persistenceService.run(select);
        return result;
    }
}
