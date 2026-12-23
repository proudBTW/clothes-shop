CREATE TABLE IF NOT EXISTS clothes (
    id      SERIAL PRIMARY KEY,
    type    VARCHAR(20)    NOT NULL,
    name    VARCHAR(200)   NOT NULL,
    size    VARCHAR(5)     NOT NULL,
    price   NUMERIC(12, 2) NOT NULL,
    color   VARCHAR(100)   NOT NULL,
    length  INTEGER,
    sleeve  VARCHAR(10),
    fit     VARCHAR(10),
    printed BOOLEAN
);
