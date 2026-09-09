-- MySQL schema for Flight Booking Management System (FBMS)
-- Apply manually against your MySQL database, e.g.:
--   mysql -u root -p fbms < src/main/resources/schema.sql
-- Matches JPA entities: User, Flight, Booking, Payement
-- Enums stored as STRING (EnumType.STRING)

CREATE DATABASE IF NOT EXISTS fbms;
USE fbms;

CREATE TABLE IF NOT EXISTS users (
    user_id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    fullname     VARCHAR(120) NOT NULL,
    email        VARCHAR(160) NOT NULL UNIQUE,
    password     VARCHAR(255) NOT NULL,
    phone        VARCHAR(40),
    role         VARCHAR(10)  NOT NULL,
    created_at   TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
);

CREATE TABLE IF NOT EXISTS flights (
    flight_id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    airline          VARCHAR(80)    NOT NULL,
    origin           VARCHAR(3)     NOT NULL,
    destination      VARCHAR(3)     NOT NULL,
    departure_time   DATETIME(6)    NOT NULL,
    arrival_time     DATETIME(6)    NOT NULL,
    base_price       DECIMAL(10, 2) NOT NULL,
    seats_total      INT            NOT NULL,
    seats_available  INT            NOT NULL
);

CREATE TABLE IF NOT EXISTS bookings (
    booking_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id       BIGINT       NOT NULL,
    flight_id     BIGINT       NOT NULL,
    booking_date  DATETIME(6)  NOT NULL,
    seat_class    VARCHAR(10)  NOT NULL,
    status        VARCHAR(10)  NOT NULL,
    CONSTRAINT fk_bookings_user
        FOREIGN KEY (user_id) REFERENCES users (user_id),
    CONSTRAINT fk_bookings_flight
        FOREIGN KEY (flight_id) REFERENCES flights (flight_id),
    CONSTRAINT uq_user_flight_once
        UNIQUE (user_id, flight_id)
);

CREATE TABLE IF NOT EXISTS payments (
    payment_id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_id      BIGINT         NOT NULL UNIQUE,
    amount          DECIMAL(10, 2) NOT NULL,
    payment_method  VARCHAR(10),
    payment_date    DATETIME(6)    NOT NULL,
    status          VARCHAR(10)    NOT NULL,
    CONSTRAINT fk_payments_booking
        FOREIGN KEY (booking_id) REFERENCES bookings (booking_id)
);
