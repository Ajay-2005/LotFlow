-- V13: Cleanup tables for removed features (Payment, Violation, Policy, Booking, Parking Session)

DROP TABLE IF EXISTS payment CASCADE;
DROP TABLE IF EXISTS violation CASCADE;
DROP TABLE IF EXISTS pricing_policies CASCADE;
DROP TABLE IF EXISTS parking_session CASCADE;
DROP TABLE IF EXISTS booking CASCADE;
DROP TABLE IF EXISTS policies CASCADE;
