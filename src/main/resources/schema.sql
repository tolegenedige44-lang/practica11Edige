CREATE TABLE IF NOT EXISTS accounts (
                                        id BIGINT PRIMARY KEY,
                                        balance_grams BIGINT NOT NULL
);

INSERT INTO accounts (id, balance_grams)
SELECT 1, 10000
    WHERE NOT EXISTS (SELECT 1 FROM accounts WHERE id = 1);

INSERT INTO accounts (id, balance_grams)
SELECT 2, 5000
    WHERE NOT EXISTS (SELECT 1 FROM accounts WHERE id = 2);