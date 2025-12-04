using {
    db.store,
    db.store.StoreLaptops
} from '../db';

@path : 'stores'
service StoresService {
    entity Stores as projection on store.Stores {
        ID,
        name,
        numberOfLaptops,
        address,
        phone
    };
    entity Laptops as projection on store.Laptops {
        ID,
        title,
        description,
        price,
        rating
    };
    entity StoreLaptops as projection on store.StoreLaptops;

    function getStoresByLaptop(laptop: String) returns many Stores;
}
