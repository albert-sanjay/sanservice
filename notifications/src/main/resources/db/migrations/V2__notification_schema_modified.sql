-- 1. Rename existing columns
ALTER TABLE notification RENAME COLUMN subject TO sender;
ALTER TABLE notification RENAME COLUMN body TO message;

-- 2. Add new columns
ALTER TABLE notification ADD COLUMN to_customer_id BIGINT;
ALTER TABLE notification ADD COLUMN to_customer_email VARCHAR(255);
ALTER TABLE notification ADD COLUMN sent_at TIMESTAMP WITHOUT TIME ZONE;