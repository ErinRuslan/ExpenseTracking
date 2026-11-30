USE TESTDB;

INSERT INTO Customer (Name)
VALUES
    ('Erin'),
    ('Soraya'),
    ('Ruslan');

INSERT INTO Currency (Code, Description)
VALUES
    ('MYR', 'Malaysian Ringgit'),
    ('GBP', 'British Pound');

INSERT INTO Expense (CustomerID, Description)
VALUES
    (1, 'Grocery'),
    (1, 'Lunch'),
    (1, 'Dinner'),
    (1, 'Grab Ride'),
    (1, 'Coffee'),
    (1, 'Movie'),
    (1, 'Internet Bill'),
    (1, 'Electricity Bill'),
    (1, 'Mobile Plan'),
    (1, 'Parking'),
    (1, 'Breakfast'),
    (1, 'Gym Membership'),
    (1, 'Car Wash'),
    (1, 'Book Purchase'),
    (1, 'Bubble Tea'),
    (2, 'Grocery'),
    (2, 'Lunch'),
    (2, 'Dinner'),
    (2, 'Petrol'),
    (2, 'Coffee'),
    (2, 'Internet Bill'),
    (2, 'Electricity Bill'),
    (2, 'Mobile Plan'),
    (2, 'Breakfast'),
    (2, 'Gym Membership'),
    (2, 'Car Wash'),
    (2, 'Book Purchase'),
    (3, 'Water Bill'),
    (3, 'Book');

INSERT INTO ExpenseAmount (ExpenseID, Amount, CurrencyID, ExchangeRate)
VALUES
    (1, 120.50, 1, 1.0),
    (2, 18.90, 1, 1.0),
    (3, 32.40, 1, 1.0),
    (4, 24.50, 1, 1.0),
    (5, 15.00, 1, 1.0),
    (6, 40.00, 1, 1.0),
    (7, 99.90, 1, 1.0),
    (8, 130.25, 1, 1.0),
    (9, 59.00, 1, 1.0),
    (10, 6.00, 1, 1.0),
    (11, 12.50, 1, 1.0),
    (12, 150.00, 1, 1.0),
    (13, 35.00, 1, 1.0),
    (14, 80.00, 1, 1.0),
    (15, 8.90, 2, 6.1),
    (16, 95.20, 1, 1.0),
    (17, 16.80, 1, 1.0),
    (18, 27.50, 1, 1.0),
    (19, 85.00, 1, 1.0),
    (20, 12.50, 1, 1.0),
    (21, 89.90, 1, 1.0),
    (22, 125.60, 1, 1.0),
    (23, 68.00, 1, 1.0),
    (24, 11.50, 1, 1.0),
    (25, 140.00, 1, 1.0),
    (26, 2.00, 2, 6.1),
    (27, 59.90, 1, 1.0),
    (28, 45.00, 1, 1.0),
    (29, 25.00, 1, 1.0);