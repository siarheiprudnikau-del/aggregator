namespace db.store;

using {
    cuid,
    managed
} from '@sap/cds/common';
using {
    db.common.Phone   as Phone,
    db.common.Address as Address
} from '../common/types';
using {db.store.Laptops as Laptops} from './laptops';

entity Stores : cuid, managed {
    name            : String not null;
    numberOfLaptops : Integer;
    address         : Address not null;
    phone           : Phone not null;

    laptops: Association to many StoreLaptops on laptops.store = $self;
}

entity StoreLaptops : cuid, managed {
    store  : Association to Stores not null;
    laptop : Association to Laptops not null;
}

