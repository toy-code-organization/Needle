ALTER TABLE backend.employee
    ADD CONSTRAINT employee_role_check
    CHECK (role IN ('EMPLOYEE', 'MANAGER', 'ADMIN'));

INSERT INTO backend.employee (name, email, password, role) VALUES
    ('테스트 관리자', 'manager@needle.com', '$2a$10$zfOM3cXddsL0GkM1BqQ2PuwezGYXX0Ga5.W9.EhinT8K9INqBI61W', 'MANAGER'),
    ('테스트 어드민', 'admin@needle.com', '$2a$10$pVsS/DsFu7zpqUsy10wubO4mxtnGvHRibJoZfDcbqvPdpJlxXppPa', 'ADMIN');
