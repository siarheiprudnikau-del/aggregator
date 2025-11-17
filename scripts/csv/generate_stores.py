import generators

spec = {
    'ID': generators.UUID(),
    'name': generators.StoreName(100),
    'numberOfLaptops': generators.IntegerGenerator(0, 1000),
    'address': generators.Description(3, 100),
    'phone': generators.Description(3, 100),
}
print(generators.generate_csv(spec))
