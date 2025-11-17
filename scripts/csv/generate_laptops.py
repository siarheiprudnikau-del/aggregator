import generators

items_spec = {
    'ID': generators.UUID(),
    'title': generators.Title(100),
    'description': generators.Description(3, 100),
    'price_value': generators.Decimal(10, 10),
    'price_currency': generators.CurrencyCode(),
    'rating': generators.Decimal(10, 10)
}
print(generators.generate_csv(items_spec))
