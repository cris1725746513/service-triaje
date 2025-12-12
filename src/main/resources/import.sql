-- Script de inicialización de la base de datos
-- Se ejecuta automáticamente al iniciar la aplicación

-- ==============================================
-- INSERTAR HOSPITALES
-- ==============================================
INSERT INTO hospitales (nombre, direccion, telefono) VALUES
('Hospital Central', 'Av. Principal 1234, Ciudad', '+54 11 4567-8900'),
('Hospital San José', 'Calle Secundaria 567, Ciudad', '+54 11 4567-8901'),
('Clínica Santa María', 'Av. Libertador 890, Ciudad', '+54 11 4567-8902'),
('Hospital Universitario', 'Calle Universidad 345, Ciudad', '+54 11 4567-8903');

-- ==============================================
-- INSERTAR ESPECIALIDADES
-- ==============================================
-- Hospital Central
INSERT INTO especialidades (nombre, descripcion, hospital_id) VALUES
('Cardiologia', 'Especialidad en enfermedades del corazón', 1),
('Pediatria', 'Atención médica para niños', 1),
('Traumatologia', 'Tratamiento de lesiones y fracturas', 1);

-- Hospital San José
INSERT INTO especialidades (nombre, descripcion, hospital_id) VALUES
('Cardiologia', 'Especialidad en enfermedades cardiovasculares', 2),
('Neurologia', 'Especialidad en enfermedades del sistema nervioso', 2);

-- Clínica Santa María
INSERT INTO especialidades (nombre, descripcion, hospital_id) VALUES
('Pediatria', 'Atención integral para niños y adolescentes', 3),
('Dermatologia', 'Especialidad en enfermedades de la piel', 3),
('Cardiologia', 'Centro de excelencia cardiovascular', 3);

-- Hospital Universitario
INSERT INTO especialidades (nombre, descripcion, hospital_id) VALUES
('Traumatologia', 'Cirugía ortopédica y traumatología', 4),
('Neurologia', 'Neurología clínica y neurocirugía', 4);

-- ==============================================
-- INSERTAR TURNOS DISPONIBLES
-- ==============================================
-- Función para calcular fechas dinámicas (comentado porque H2/PostgreSQL usa sintaxis diferente)
-- Usaremos fechas relativas desde ahora

-- CARDIOLOGÍA - Hospital Central (id=1)
-- Turnos urgentes (próximas horas)
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP + INTERVAL '2 hours', true, 'Dr. Juan Pérez', 1),
(CURRENT_TIMESTAMP + INTERVAL '4 hours', true, 'Dra. María González', 1),
(CURRENT_TIMESTAMP + INTERVAL '8 hours', true, 'Dr. Juan Pérez', 1),
(CURRENT_TIMESTAMP + INTERVAL '12 hours', true, 'Dra. Ana Martínez', 1),
-- Turnos medianos (hasta 24 horas)
(CURRENT_TIMESTAMP + INTERVAL '18 hours', true, 'Dr. Juan Pérez', 1),
(CURRENT_TIMESTAMP + INTERVAL '20 hours', true, 'Dra. María González', 1),
-- Turnos no urgentes (más de 24 horas)
(CURRENT_TIMESTAMP + INTERVAL '2 days', true, 'Dr. Juan Pérez', 1),
(CURRENT_TIMESTAMP + INTERVAL '3 days', true, 'Dra. Ana Martínez', 1),
(CURRENT_TIMESTAMP + INTERVAL '5 days', true, 'Dr. Juan Pérez', 1);

-- PEDIATRÍA - Hospital Central (id=2)
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP + INTERVAL '3 hours', true, 'Dra. Laura Fernández', 2),
(CURRENT_TIMESTAMP + INTERVAL '6 hours', true, 'Dr. Carlos Ruiz', 2),
(CURRENT_TIMESTAMP + INTERVAL '1 day', true, 'Dra. Laura Fernández', 2),
(CURRENT_TIMESTAMP + INTERVAL '2 days', true, 'Dr. Carlos Ruiz', 2),
(CURRENT_TIMESTAMP + INTERVAL '4 days', true, 'Dra. Laura Fernández', 2);

-- TRAUMATOLOGÍA - Hospital Central (id=3)
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP + INTERVAL '1 hour', true, 'Dr. Roberto Díaz', 3),
(CURRENT_TIMESTAMP + INTERVAL '5 hours', true, 'Dra. Patricia López', 3),
(CURRENT_TIMESTAMP + INTERVAL '10 hours', true, 'Dr. Roberto Díaz', 3),
(CURRENT_TIMESTAMP + INTERVAL '3 days', true, 'Dra. Patricia López', 3);

-- CARDIOLOGÍA - Hospital San José (id=4)
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP + INTERVAL '1 hour', true, 'Dr. Miguel Sánchez', 4),
(CURRENT_TIMESTAMP + INTERVAL '3 hours', true, 'Dra. Elena Torres', 4),
(CURRENT_TIMESTAMP + INTERVAL '15 hours', true, 'Dr. Miguel Sánchez', 4),
(CURRENT_TIMESTAMP + INTERVAL '2 days', true, 'Dra. Elena Torres', 4),
(CURRENT_TIMESTAMP + INTERVAL '6 days', true, 'Dr. Miguel Sánchez', 4);

-- NEUROLOGÍA - Hospital San José (id=5)
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP + INTERVAL '4 hours', true, 'Dr. Fernando Castro', 5),
(CURRENT_TIMESTAMP + INTERVAL '9 hours', true, 'Dra. Lucía Morales', 5),
(CURRENT_TIMESTAMP + INTERVAL '1 day', true, 'Dr. Fernando Castro', 5),
(CURRENT_TIMESTAMP + INTERVAL '4 days', true, 'Dra. Lucía Morales', 5);

-- PEDIATRÍA - Clínica Santa María (id=6)
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP + INTERVAL '2 hours', true, 'Dra. Sandra Romero', 6),
(CURRENT_TIMESTAMP + INTERVAL '7 hours', true, 'Dr. Andrés Vargas', 6),
(CURRENT_TIMESTAMP + INTERVAL '22 hours', true, 'Dra. Sandra Romero', 6),
(CURRENT_TIMESTAMP + INTERVAL '3 days', true, 'Dr. Andrés Vargas', 6);

-- DERMATOLOGÍA - Clínica Santa María (id=7)
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP + INTERVAL '2 days', true, 'Dra. Mónica Herrera', 7),
(CURRENT_TIMESTAMP + INTERVAL '4 days', true, 'Dr. Pablo Jiménez', 7),
(CURRENT_TIMESTAMP + INTERVAL '7 days', true, 'Dra. Mónica Herrera', 7);

-- CARDIOLOGÍA - Clínica Santa María (id=8)
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP + INTERVAL '30 minutes', true, 'Dr. Alberto Mendoza', 8),
(CURRENT_TIMESTAMP + INTERVAL '5 hours', true, 'Dra. Gabriela Silva', 8),
(CURRENT_TIMESTAMP + INTERVAL '14 hours', true, 'Dr. Alberto Mendoza', 8),
(CURRENT_TIMESTAMP + INTERVAL '2 days', true, 'Dra. Gabriela Silva', 8);

-- TRAUMATOLOGÍA - Hospital Universitario (id=9)
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP + INTERVAL '2 hours', true, 'Dr. Javier Ortega', 9),
(CURRENT_TIMESTAMP + INTERVAL '6 hours', true, 'Dra. Cristina Paz', 9),
(CURRENT_TIMESTAMP + INTERVAL '1 day', true, 'Dr. Javier Ortega', 9),
(CURRENT_TIMESTAMP + INTERVAL '5 days', true, 'Dra. Cristina Paz', 9);

-- NEUROLOGÍA - Hospital Universitario (id=10)
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP + INTERVAL '3 hours', true, 'Dr. Ricardo Núñez', 10),
(CURRENT_TIMESTAMP + INTERVAL '11 hours', true, 'Dra. Valeria Campos', 10),
(CURRENT_TIMESTAMP + INTERVAL '1 day', true, 'Dr. Ricardo Núñez', 10),
(CURRENT_TIMESTAMP + INTERVAL '6 days', true, 'Dra. Valeria Campos', 10);

-- ==============================================
-- DATOS DE PRUEBA - Turnos ya ocupados
-- ==============================================
INSERT INTO turnos (fecha_hora, disponible, profesional, especialidad_id) VALUES
(CURRENT_TIMESTAMP - INTERVAL '1 hour', false, 'Dr. Juan Pérez', 1),
(CURRENT_TIMESTAMP + INTERVAL '1 hour', false, 'Dra. Laura Fernández', 2);

