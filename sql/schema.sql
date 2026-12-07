-- =============================================================
-- Manpro — database setup (MySQL)
-- Creates the three tables that match our model classes:
--   Customer -> customers
--   Vehicle -> vehicles
--   RepairOrder -> repair_orders
-- Then adds a few sample customers.
--
-- Run it in MySQL Workbench while connected to the schema your
-- instructor gave you. You can run it again any time: it deletes
-- the old tables first and starts clean.
-- =============================================================


-- Start clean. Drop the tables in the opposite order we create them:
-- repair_orders points to vehicles, and vehicles points to customers,
-- so the "child" tables have to go first.
DROP TABLE IF EXISTS repair_orders;
DROP TABLE IF EXISTS vehicles;
DROP TABLE IF EXISTS customers;


-- -------------------------------------------------------------
-- customers: one row per person who brings a car to the shop.
-- -------------------------------------------------------------
CREATE TABLE customers (
    id    INT AUTO_INCREMENT PRIMARY KEY,   -- the database numbers each row for us
    name  VARCHAR(100) NOT NULL,
    phone VARCHAR(20)  NOT NULL             -- text, not a number: phones have dashes
);


-- -------------------------------------------------------------
-- vehicles: one row per car. Each car belongs to ONE customer.
-- -------------------------------------------------------------
CREATE TABLE vehicles (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    customer_id   INT         NOT NULL,     -- the id of the customer who owns this car
    make          VARCHAR(50) NOT NULL,
    model         VARCHAR(50) NOT NULL,
    license_plate VARCHAR(20) NOT NULL UNIQUE,  -- two cars can't have the same plate
    FOREIGN KEY (customer_id) REFERENCES customers(id)
);


-- -------------------------------------------------------------
-- repair_orders: one row per visit to the shop.
-- Like our RepairOrder class, it links to a customer AND a vehicle.
-- -------------------------------------------------------------
CREATE TABLE repair_orders (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT          NOT NULL,
    vehicle_id  INT          NOT NULL,
    status      VARCHAR(20)  NOT NULL,      -- "Open", "In Progress", "Done"
    priority    VARCHAR(10)  NOT NULL,
    summary     VARCHAR(255) NOT NULL,      -- what needs doing
    -- Same rule as RepairOrder.setPriority(): only these three words.
    CHECK (priority IN ('LOW', 'MEDIUM', 'HIGH')),
    FOREIGN KEY (customer_id) REFERENCES customers(id),
    FOREIGN KEY (vehicle_id)  REFERENCES vehicles(id)
);


-- -------------------------------------------------------------
-- Sample data: a few customers to test with.
-- We don't give an id: AUTO_INCREMENT fills it in (1, 2, 3).
-- -------------------------------------------------------------
INSERT INTO customers (name, phone) VALUES ('Maria Lopez', '555-1234');
INSERT INTO customers (name, phone) VALUES ('Oscar Ramirez', '555-5678');
INSERT INTO customers (name, phone) VALUES ('Ana Torres', '555-9012');


-- Check that the rows are there.
SELECT * FROM customers;
