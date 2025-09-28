-- Insert sample partners
INSERT INTO partners (partner_name, partner_code, partner_type, status, registration_number, tax_id, industry, website, description, created_by) VALUES
('TechCorp Solutions', 'TECH001', 'VENDOR', 'ACTIVE', 'REG123456', 'TAX001', 'Technology', 'https://techcorp.com', 'Leading technology solutions provider', 'system'),
('Global Insurance Ltd', 'INS001', 'CHANNEL_PARTNER', 'ACTIVE', 'REG789012', 'TAX002', 'Insurance', 'https://globalins.com', 'Insurance distribution partner', 'system'),
('Marketing Pro Agency', 'MKT001', 'VENDOR', 'ACTIVE', 'REG345678', 'TAX003', 'Marketing', 'https://marketingpro.com', 'Digital marketing services', 'system'),
('SecureIT Services', 'SEC001', 'VENDOR', 'INACTIVE', 'REG901234', 'TAX004', 'Cybersecurity', 'https://secureit.com', 'Cybersecurity consulting', 'system');

-- Insert sample contacts
INSERT INTO partner_contacts (partner_id, contact_type, contact_name, email, phone, designation, is_primary) VALUES
(1, 'PRIMARY', 'John Smith', 'john.smith@techcorp.com', '+1-555-0101', 'CEO', true),
(1, 'TECHNICAL', 'Alice Johnson', 'alice.johnson@techcorp.com', '+1-555-0102', 'CTO', false),
(2, 'PRIMARY', 'Robert Brown', 'robert.brown@globalins.com', '+1-555-0201', 'Partner Manager', true),
(2, 'BILLING', 'Sarah Wilson', 'sarah.wilson@globalins.com', '+1-555-0202', 'Finance Manager', false),
(3, 'PRIMARY', 'Michael Davis', 'michael.davis@marketingpro.com', '+1-555-0301', 'Account Director', true),
(4, 'PRIMARY', 'Jennifer Lee', 'jennifer.lee@secureit.com', '+1-555-0401', 'Business Development', true);

-- Insert sample addresses
INSERT INTO partner_addresses (partner_id, address_type, street_address, city, state, postal_code, country, is_primary) VALUES
(1, 'HEADQUARTERS', '123 Tech Street, Suite 100', 'San Francisco', 'California', '94105', 'USA', true),
(1, 'BRANCH', '456 Innovation Ave', 'Austin', 'Texas', '73301', 'USA', false),
(2, 'HEADQUARTERS', '789 Insurance Blvd', 'New York', 'New York', '10001', 'USA', true),
(3, 'HEADQUARTERS', '321 Marketing Lane', 'Chicago', 'Illinois', '60601', 'USA', true),
(4, 'HEADQUARTERS', '654 Security Drive', 'Seattle', 'Washington', '98101', 'USA', true);
