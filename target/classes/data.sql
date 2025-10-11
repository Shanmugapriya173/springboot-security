-- Insert sample users (password = 'password')
INSERT INTO users (username, password, enabled)
VALUES 
('user', '{bcrypt}$2a$10$Q0JCPODA4qallCxZKExmr.XexzIJi0Uv7u8SDVwvjb58M4CtkLCP.', true),
('admin', '{bcrypt}$2a$10$Q0JCPODA4qallCxZKExmr.XexzIJi0Uv7u8SDVwvjb58M4CtkLCP.', true);

-- Assign roles
INSERT INTO authorities (username, authority)
VALUES 
('user', 'ROLE_USER'),
('admin', 'ROLE_ADMIN');