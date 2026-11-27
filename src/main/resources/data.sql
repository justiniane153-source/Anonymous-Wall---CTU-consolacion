INSERT INTO users (username, email, password, student_id, role, approved) 
SELECT 'Warren Justiniane', 'Justiniane153@gmail.com', 'Ren', '12231887', 'ADMIN', TRUE
WHERE NOT EXISTS (SELECT * FROM users WHERE email = 'justiniane153@gmail.com');