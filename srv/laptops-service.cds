using {db.store} from '../db';

@path : 'laptops'
service LaptopsService {
    entity Laptops as projection on store.Laptops {
            ID,
            title,
            description,
            price,
            rating
    };
}
