-- Create partners table
CREATE TABLE IF NOT EXISTS partners (
    id BIGSERIAL PRIMARY KEY,
    partner_name VARCHAR(255) NOT NULL,
    partner_code VARCHAR(50) UNIQUE NOT NULL,
    partner_type VARCHAR(50) NOT NULL,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    registration_number VARCHAR(100),
    tax_id VARCHAR(50),
    industry VARCHAR(100),
    website VARCHAR(255),
    description TEXT,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(100),
    updated_by VARCHAR(100)
);

-- Create partner_contacts table
CREATE TABLE IF NOT EXISTS partner_contacts (
    id BIGSERIAL PRIMARY KEY,
    partner_id BIGINT NOT NULL,
    contact_type VARCHAR(20) NOT NULL,
    contact_name VARCHAR(255),
    email VARCHAR(255),
    phone VARCHAR(20),
    designation VARCHAR(100),
    is_primary BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (partner_id) REFERENCES partners(id) ON DELETE CASCADE
);

-- Create partner_addresses table
CREATE TABLE IF NOT EXISTS partner_addresses (
    id BIGSERIAL PRIMARY KEY,
    partner_id BIGINT NOT NULL,
    address_type VARCHAR(20) NOT NULL,
    street_address VARCHAR(500),
    city VARCHAR(100),
    state VARCHAR(100),
    postal_code VARCHAR(20),
    country VARCHAR(100),
    is_primary BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (partner_id) REFERENCES partners(id) ON DELETE CASCADE
);
