INSERT INTO students (first_name, last_name, email, course_id, status) VALUES
('Juan', 'Pérez', 'juan.perez@test.com', 1, 'A'),
('María', 'González', 'maria.gonzalez@test.com', 1, 'A'),
('Carlos', 'Rodríguez', 'carlos.rodriguez@test.com', 2, 'A'),
('Ana', 'Martínez', 'ana.martinez@test.com', 2, 'A'),
('Luis', 'López', 'luis.lopez@test.com', 3, 'I')
ON CONFLICT (email) DO NOTHING;
