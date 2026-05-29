-- Create the database
CREATE DATABASE studentdb;

-- Connect to the database
\c studentdb

-- Create the students table
CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    course VARCHAR(50),
    year_level VARCHAR(20)
);