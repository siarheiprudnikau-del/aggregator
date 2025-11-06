using {db.store} from '../db';

@path : 'stores'
service StoresService {
    entity Stores as projection on store.Stores;
}