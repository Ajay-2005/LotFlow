
ALTER TABLE pricing_policies
DROP COLUMN IF EXISTS slot_type;

ALTER TABLE pricing_policies
ADD COLUMN slot_category slot_category_enum NOT NULL DEFAULT 'STANDARD';

ALTER TABLE pricing_policies
DROP COLUMN IF EXISTS vehicle_type;

