CREATE TABLE pricing_policies (
    id BIGINT PRIMARY KEY,

    vehicle_type VARCHAR(50) NOT NULL, 
    slot_type VARCHAR(50) DEFAULT 'GENERAL',

    price_per_hour INT NOT NULL CHECK (price_per_hour >= 0),

    start_time TIME NULL,   -- optional (for peak hours)
    end_time TIME NULL,     -- optional

    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);