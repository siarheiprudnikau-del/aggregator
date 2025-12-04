package com.store.aggregator.handlers;

import cds.gen.storesservice.GetStoresByLaptopContext;
import cds.gen.storesservice.Stores;
import cds.gen.storesservice.Stores_;
import cds.gen.storesservice.StoresService_;
import cds.gen.db.store.StoreLaptops;
import com.sap.cds.Result;
import com.sap.cds.services.EventContext;
import com.sap.cds.services.cds.CqnService;
import com.sap.cds.services.handler.annotations.After;
import com.sap.cds.services.handler.annotations.On;
import com.sap.cds.services.handler.annotations.ServiceName;
import com.store.aggregator.dao.StoreLaptopsDao;
import com.store.aggregator.dao.StoresDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * A custom handler for the store service.
 */
@Component
@ServiceName(StoresService_.CDS_NAME)
public class StoreServiceHandler extends AggregatorEventHandler<Stores> {

    @Autowired
    private StoreLaptopsDao storeLaptopsDao;

    @Autowired
    private StoresDao storesDao;

    @Override
    @After(event = {
            CqnService.EVENT_READ,
            CqnService.EVENT_CREATE,
            CqnService.EVENT_UPDATE,
            CqnService.EVENT_DELETE
    },
            entity = {Stores_.CDS_NAME}
    )
    public void afterAny(EventContext context, List<Stores> stores) {
        if (stores == null || stores.size() == 0) {
            this.getLogger().info(context);
        } else {
            this.getLogger().info(context, stores);
        }
    }

    @On(event = GetStoresByLaptopContext.CDS_NAME)
    public void onGetStoresByLaptop(final GetStoresByLaptopContext context) {
        String laptopId = context.getLaptop();
        Result storeLaptopsResult = storeLaptopsDao.getStoresLaptops(laptopId);
        List<String> storeIds = storeLaptopsResult.streamOf(StoreLaptops.class)
                .map(sl -> sl.getStoreId())
                .toList();

        Result storeResult = storesDao.getStoresByIds(storeIds);
        context.setResult(storeResult.listOf(Stores.class));
    }
}
