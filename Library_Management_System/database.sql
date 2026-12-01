CREATE DATABASE IF NOT EXISTS library_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE library_db;

CREATE TABLE IF NOT EXISTS books (
 id INT AUTO_INCREMENT PRIMARY KEY,
 title VARCHAR(150) NOT NULL,
 author VARCHAR(100) NOT NULL,
 category VARCHAR(80),
 isbn VARCHAR(30) UNIQUE,
 quantity INT NOT NULL,
 available INT NOT NULL,
 CONSTRAINT chk_book_quantity CHECK (quantity >= 0),
 CONSTRAINT chk_book_available CHECK (available >= 0 AND available <= quantity)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS students (
 id INT AUTO_INCREMENT PRIMARY KEY,
 name VARCHAR(100) NOT NULL,
 roll_no VARCHAR(30) NOT NULL UNIQUE,
 email VARCHAR(120),
 phone VARCHAR(15)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS issue_records (
 id INT AUTO_INCREMENT PRIMARY KEY,
 book_id INT NOT NULL,
 student_id INT NOT NULL,
 issue_date DATE NOT NULL,
 due_date DATE NOT NULL,
 return_date DATE NULL,
 status ENUM('ISSUED','RETURNED') NOT NULL DEFAULT 'ISSUED',
 CONSTRAINT fk_issue_book FOREIGN KEY(book_id) REFERENCES books(id),
 CONSTRAINT fk_issue_student FOREIGN KEY(student_id) REFERENCES students(id)
) ENGINE=InnoDB;

INSERT IGNORE INTO books(title,author,category,isbn,quantity,available) VALUES
('The Alchemist','Paulo Coelho','Fiction','9780061122415',5,5),
('Wings of Fire','A. P. J. Abdul Kalam','Biography','9788173711466',4,4),
('Java: The Complete Reference','Herbert Schildt','Programming','9781260440232',3,3);

INSERT IGNORE INTO students(name,roll_no,email,phone) VALUES
('Aarav Sharma','BCA001','aarav@example.com','9876543210'),
('Meera Jain','BCA002','meera@example.com','9876501234');
