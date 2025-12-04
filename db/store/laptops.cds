namespace db.store;

using {
    managed,
    cuid
} from '@sap/cds/common';
using {
     db.common.Price as Price,
     db.store.StoreLaptops as StoreLaptops
} from '../';

entity Laptops : cuid, managed {
    title       : String(111);
    description : String(111);
    price       : Price;
    rating      : Decimal(2, 1);

    stores : Association to many StoreLaptops on stores.laptop = $self;
}
