-- 1️⃣ Create enum for slot categories
CREATE TYPE slot_category_enum AS ENUM ('STANDARD', 'BIKE', 'EV');

-- 2️⃣ Alter slots table
ALTER TABLE slots
ADD COLUMN category slot_category_enum NOT NULL DEFAULT 'STANDARD';

-- 3️⃣ Alter vehicle table to use enum
CREATE TYPE vehicle_type_enum AS ENUM ('BIKE', 'CAR', 'EV');

ALTER TABLE vehicle
ALTER COLUMN vehicle_type TYPE vehicle_type_enum
USING vehicle_type::vehicle_type_enum;

ALTER TABLE vehicle
ALTER COLUMN vehicle_type SET NOT NULL;