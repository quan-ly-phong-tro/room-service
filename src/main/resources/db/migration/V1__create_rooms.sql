CREATE TABLE rooms (
    id UUID PRIMARY KEY,
    code VARCHAR(32) NOT NULL,
    name VARCHAR(120) NOT NULL,
    monthly_rent NUMERIC(15, 0) NOT NULL CHECK (monthly_rent >= 0),
    electricity_unit_price NUMERIC(15, 0) NOT NULL CHECK (electricity_unit_price >= 0),
    water_unit_price NUMERIC(15, 0) NOT NULL CHECK (water_unit_price >= 0)
);
