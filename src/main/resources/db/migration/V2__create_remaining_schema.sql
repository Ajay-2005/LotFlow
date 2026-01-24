CREATE TABLE violation (
    id BIGINT PRIMARY KEY,
    owner_id BIGINT NOT NULL,
    vehicle_id BIGINT NOT NULL,
    policy_id BIGINT NOT NULL,
    penalty_amount BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_violation_owner
        FOREIGN KEY (owner_id)
        REFERENCES users(id),
    CONSTRAINT fk_violation_vehicle
        FOREIGN KEY (vehicle_id)
        REFERENCES vehicle(id),
    CONSTRAINT fk_violation_policy
        FOREIGN KEY (policy_id)
        REFERENCES policies(id)
);

CREATE TABLE payment (
    id BIGINT PRIMARY KEY,
    booking_id BIGINT NULL,
    session_id BIGINT NULL,
    amount BIGINT NOT NULL,
    status VARCHAR(30) NOT NULL,
    payment_method VARCHAR(30),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_payment_booking
        FOREIGN KEY (booking_id)
        REFERENCES booking(id),
    CONSTRAINT fk_payment_session
        FOREIGN KEY (session_id)
        REFERENCES parking_session(id)
);



