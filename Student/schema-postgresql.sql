-- Schema para Student Service en PostgreSQL
-- Base de datos sugerida: studentdb

-- Tabla de estudiantes
CREATE TABLE IF NOT EXISTS students (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    course_id BIGINT,
    status VARCHAR(1) DEFAULT 'A' CHECK (status IN ('A', 'I')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Índices para mejorar performance
CREATE INDEX IF NOT EXISTS idx_students_email ON students(email);
CREATE INDEX IF NOT EXISTS idx_students_course_id ON students(course_id);
CREATE INDEX IF NOT EXISTS idx_students_status ON students(status);

-- Datos de ejemplo (opcional)
INSERT INTO students (first_name, last_name, email, course_id, status) VALUES
('Juan', 'Pérez', 'juan.perez@test.com', 1, 'A'),
('María', 'González', 'maria.gonzalez@test.com', 1, 'A'),
('Carlos', 'Rodríguez', 'carlos.rodriguez@test.com', 2, 'A'),
('Ana', 'Martínez', 'ana.martinez@test.com', 2, 'A'),
('Luis', 'López', 'luis.lopez@test.com', 3, 'I')
ON CONFLICT (email) DO NOTHING;

-- Comentarios en las tablas
COMMENT ON TABLE students IS 'Tabla de estudiantes del sistema';
COMMENT ON COLUMN students.id IS 'ID único del estudiante (autogenerado)';
COMMENT ON COLUMN students.first_name IS 'Nombre del estudiante';
COMMENT ON COLUMN students.last_name IS 'Apellido del estudiante';
COMMENT ON COLUMN students.email IS 'Email único del estudiante';
COMMENT ON COLUMN students.course_id IS 'ID del curso (relación con Course Service)';
COMMENT ON COLUMN students.status IS 'Estado: A=Activo, I=Inactivo';
