import csv
import uuid
import random
import os


def read_ids(csv_path):
    """Read only ID column from a CSV file."""
    ids = []
    with open(csv_path, mode='r', encoding='utf-8') as file:
        reader = csv.DictReader(file, delimiter=';')
        for row in reader:
            ids.append(row['ID'])
    return ids


def generate_store_laptops(stores_csv, laptops_csv, output_csv,
                           min_links=1, max_links=5):

    # Read Stores and Laptops IDs
    store_ids = read_ids(stores_csv)
    laptop_ids = read_ids(laptops_csv)

    rows = []

    print(f"Found {len(store_ids)} stores, {len(laptop_ids)} laptops")
    print("Generating relations...")

    for store_id in store_ids:
        num_links = random.randint(min_links, max_links)

        selected_laptops = random.sample(
            laptop_ids,
            min(num_links, len(laptop_ids))
        )

        for laptop_id in selected_laptops:
            rows.append([
                str(uuid.uuid4()),
                store_id,     # store_ID
                laptop_id     # laptop_ID
            ])

    # Ensure directory exists
    os.makedirs(os.path.dirname(output_csv), exist_ok=True)

    # Write new CSV (overwrite completely)
    with open(output_csv, 'w', encoding='utf-8', newline='') as file:
        writer = csv.writer(file, delimiter=';')
        writer.writerow(["ID", "store_ID", "laptop_ID"])
        writer.writerows(rows)

    print(f"✔ Generated {len(rows)} relations → {output_csv}")


# Execute generator
generate_store_laptops(
    stores_csv="db/data/db.store-Stores.csv",
    laptops_csv="db/data/db.store-Laptops.csv",
    output_csv="db/data/db.store-StoreLaptops.csv"
)
