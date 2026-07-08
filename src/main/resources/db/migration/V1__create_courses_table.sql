CREATE TABLE courses
(
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    instructor VARCHAR(255) NOT NULL,
    status VARCHAR(100) NOT NULL,
    price DECIMAL(16,2) NOT NULL,
    created_at TIMESTAMP(6) without TIME ZONE DEFAULT now(),
    updated_at TIMESTAMP(6) without TIME ZONE DEFAULT now()
);