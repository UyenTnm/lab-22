CREATE DATABASE students;
USE students;

CREATE TABLE student_lab (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    email VARCHAR(100) UNIQUE,
    address VARCHAR(255)
);

INSERT INTO student (name, phone, email, address) VALUES
('Nguyen Van A', '0123456789', 'vana@gmail.com', 'Ha Noi'),
('Tran Thi B', '0987654321', 'thib@gmail.com', 'Da Nang'),
('Le Van C', '0911222333', 'lec@gmail.com', 'Ho Chi Minh');