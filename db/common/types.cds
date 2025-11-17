namespace db.common;

type Currency : String enum {
    Bitcoin = 'BTC';
    USD = 'USD';
    BYN = 'BYN';
};

@title: 'Store address'
type Address : String(100);

@assert.format: '^\+[0-9]{7,15}$'
@title        : 'Phone number'
@description  : 'International format, e.g. +375291234567'
type Phone   : String(20);

type Price    : {
    @title       : 'Amount'

    @assert.range: { min: 0 }
    value    : Decimal(15,2) not null;

    @title       : 'Currency'
    currency : Currency not null;
};
