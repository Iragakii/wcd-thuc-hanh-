CREATE DATABASE IF NOT EXISTS hr_manage
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE hr_manage;

CREATE TABLE IF NOT EXISTS employee (
    employee_id VARCHAR(20) NOT NULL,
    employee_name NVARCHAR(64) NOT NULL,
    birthday DATE NOT NULL,
    phone_number VARCHAR(11) NOT NULL,
    email VARCHAR(255) NOT NULL,
    PRIMARY KEY (employee_id)
);

INSERT INTO employee (employee_id, employee_name, birthday, phone_number, email) VALUES
('2024A1', 'Nguyen Thai Binh', '2002-01-01', '0987374656', 'binh@gmail.com'),
('2024A2', 'Tran Van Binh', '2002-01-01', '0987374656', 'binh@gmail.com'),
('2024A3', 'Nguyen Hoa Binh', '2002-01-01', '0987374656', 'binh@gmail.com'),
('2024A4', 'Le Thanh Binh', '2002-01-01', '0987374656', 'binh@gmail.com'),
('2024A5', 'Nguyen Thi Binh', '2002-01-01', '0987374656', 'binh@gmail.com'),
('2024A6', 'Nguyen Binh', '2002-01-01', '0987374656', 'binh@gmail.com'),
('2024A7', 'Nguyen Binh', '2002-01-01', '0987374656', 'binh@gmail.com'),
('2024A8', 'Le Thai Binh', '2002-01-01', '0987374656', 'binh@gmail.com'),
('2024A9', 'Hoang Thai Binh', '2002-01-01', '0987374656', 'binh@gmail.com'),
('2024A10', 'Nguyen Thai Binh', '2002-01-01', '0987374656', 'binh@gmail.com')
ON DUPLICATE KEY UPDATE employee_name = VALUES(employee_name);
