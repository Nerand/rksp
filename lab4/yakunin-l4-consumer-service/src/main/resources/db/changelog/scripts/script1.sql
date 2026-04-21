CREATE SCHEMA IF NOT EXISTS utmn;

CREATE TABLE IF NOT EXISTS utmn.student_message (
    id          BIGSERIAL PRIMARY KEY,
    full_name   VARCHAR(255) NOT NULL,
    passport    VARCHAR(50) NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL
);
