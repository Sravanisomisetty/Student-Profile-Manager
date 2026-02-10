-- Create database if it doesn't exist
CREATE DATABASE IF NOT EXISTS student_db;

-- Use the database
USE student_db;

-- Create students table if it doesn't exist
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15),
    course VARCHAR(100)
);

-- Clear existing records (optional, comment out to keep existing data)
-- TRUNCATE TABLE students;

-- Insert sample student records
INSERT INTO students (name, email, phone, course) VALUES
('Alice Johnson', 'alice.johnson@example.com', '9876543210', 'Computer Science'),
('Bob Smith', 'bob.smith@example.com', '9876543211', 'Information Technology'),
('Charlie Brown', 'charlie.brown@example.com', '9876543212', 'Software Engineering'),
('Diana Prince', 'diana.prince@example.com', '9876543213', 'Data Science'),
('Eve Wilson', 'eve.wilson@example.com', '9876543214', 'Artificial Intelligence');
