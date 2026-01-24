-- Enable UUID support
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- USERS
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    role VARCHAR(50) NOT NULL CHECK (role IN ('USER', 'ADMIN')),
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- PARKING LOT
CREATE TABLE parking_lot (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    location VARCHAR(255) NOT NULL,
    total_slots INT NOT NULL CHECK (total_slots > 0),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- SLOTS
CREATE TABLE slots (
    id BIGSERIAL PRIMARY KEY,
    lot_id BIGINT NOT NULL,
    slot_number INT NOT NULL,
    status VARCHAR(30) NOT NULL CHECK (status IN ('FREE', 'RESERVED', 'OCCUPIED')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_slot_lot
        FOREIGN KEY (lot_id) REFERENCES parking_lot(id),
    CONSTRAINT uq_slot_per_lot
        UNIQUE (lot_id, slot_number)
);

-- VEHICLE
CREATE TABLE vehicle (
    id BIGSERIAL PRIMARY KEY,
    owner_id BIGINT NOT NULL,
    vehicle_number VARCHAR(100) NOT NULL,
    vehicle_type VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_vehicle_owner
        FOREIGN KEY (owner_id) REFERENCES users(id),
    CONSTRAINT uq_vehicle_number
        UNIQUE (vehicle_number)
);

-- OVERSTAY POLICIES
CREATE TABLE policies (
    id BIGSERIAL PRIMARY KEY,
    policy_name VARCHAR(100) NOT NULL,
    grace_period INT NOT NULL CHECK (grace_period >= 0),
    extra_charge_per_hour INT NOT NULL CHECK (extra_charge_per_hour >= 0),
    max_overstay INT NOT NULL CHECK (max_overstay > 0),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- BOOKING
CREATE TABLE booking (
    id BIGSERIAL PRIMARY KEY,
    booking_uuid UUID NOT NULL DEFAULT uuid_generate_v4(),
    user_id BIGINT NOT NULL,
    slot_id BIGINT NOT NULL,
    vehicle_id BIGINT NOT NULL,
    policy_id BIGINT NOT NULL,
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_booking_uuid
        UNIQUE (booking_uuid),
    CONSTRAINT fk_booking_user
        FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_booking_slot
        FOREIGN KEY (slot_id) REFERENCES slots(id),
    CONSTRAINT fk_booking_vehicle
        FOREIGN KEY (vehicle_id) REFERENCES vehicle(id),
    CONSTRAINT fk_booking_policy
        FOREIGN KEY (policy_id) REFERENCES policies(id),
    CONSTRAINT chk_booking_time
        CHECK (end_time > start_time)
);

-- PARKING SESSION
CREATE TABLE parking_session (
    id BIGSERIAL PRIMARY KEY,
    booking_id BIGINT NOT NULL,
    vehicle_id BIGINT NOT NULL,
    entry_time TIMESTAMP NOT NULL,
    exit_time TIMESTAMP NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_session_booking
        FOREIGN KEY (booking_id) REFERENCES booking(id),
    CONSTRAINT fk_session_vehicle
        FOREIGN KEY (vehicle_id) REFERENCES vehicle(id),
    CONSTRAINT chk_session_time
        CHECK (exit_time IS NULL OR exit_time > entry_time)
);

