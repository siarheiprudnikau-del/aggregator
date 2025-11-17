namespace db.store;

using {
    managed,
    cuid
} from '@sap/cds/common';
using {db.common.Price as Price} from '../';

entity Laptops : cuid, managed {
    title       : String(111);
    description : String(111);
    price       : Price;
    rating      : Decimal(2, 1);
}
