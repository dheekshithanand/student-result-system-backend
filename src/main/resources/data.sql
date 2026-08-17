MERGE INTO student (student_id, name, marks) KEY(student_id) VALUES ('S101', 'Rahul Sharma', 85);
MERGE INTO student (student_id, name, marks) KEY(student_id) VALUES ('S102', 'Priya Patel', 92);
MERGE INTO student (student_id, name, marks) KEY(student_id) VALUES ('S103', 'Amit Kumar', 78);
DELETE FROM users WHERE username = 'admin';
MERGE INTO users (username, password) KEY(username) VALUES ('ammu_06', '$2b$10$6VrbL8WiLGvklEYcHYP7U.ANnccA8XSAsbOQQWQwm7AQDO4g.xAtu');