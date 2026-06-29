INSERT INTO courses (name, description, credits) VALUES 
('Java Spring', 'Framework para desarrollo de aplicaciones empresariales', 5),
('Docker', 'Contenerización de aplicaciones', 4),
('Kubernetes', 'Orquestación de contenedores', 4)
ON CONFLICT DO NOTHING;
