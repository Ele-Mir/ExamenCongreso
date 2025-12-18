DROP DATABASE IF EXISTS congresoBachilleres;
CREATE DATABASE congresoBachilleres;
USE congresoBachilleres;

CREATE TABLE escuela (
    id_escuela INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE alumno (
    id_alumno INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    id_escuela INT NOT NULL,
    CONSTRAINT fk_alumno_escuela
        FOREIGN KEY (id_escuela)
        REFERENCES escuela(id_escuela)
);

CREATE TABLE ponente (
    id_ponente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    especialidad VARCHAR(100)
);

CREATE TABLE taller (
    id_taller INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    cupo INT NOT NULL,
    id_ponente INT NOT NULL,
    CONSTRAINT fk_taller_ponente
        FOREIGN KEY (id_ponente)
        REFERENCES ponente(id_ponente)
);

CREATE TABLE inscripciones (
    id_inscripcion INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE NOT NULL,
    id_alumno INT NOT NULL,
    id_taller INT NOT NULL,

    CONSTRAINT fk_inscripcion_alumno
        FOREIGN KEY (id_alumno)
        REFERENCES alumno(id_alumno),

    CONSTRAINT fk_inscripcion_taller
        FOREIGN KEY (id_taller)
        REFERENCES taller(id_taller),

    CONSTRAINT uq_inscripcion_alumno
        UNIQUE (id_alumno)
);

CREATE TABLE boleto (
    id_boleto INT AUTO_INCREMENT PRIMARY KEY,
    total DECIMAL(10,2) NOT NULL,
    fecha_compra DATE NOT NULL,
    id_alumno INT NOT NULL,

    CONSTRAINT fk_boleto_alumno
        FOREIGN KEY (id_alumno)
        REFERENCES alumno(id_alumno),

    CONSTRAINT uq_boleto_alumno
        UNIQUE (id_alumno)
);

INSERT INTO escuela (nombre) VALUES ('CBTis 123');
INSERT INTO alumno (nombre, apellidos, correo, telefono, id_escuela) 
VALUES ('Juan', 'Pérez García', 'juan@email.com', '5551234567', 1);

INSERT INTO ponente (nombre, especialidad) 
VALUES ('Dr. López', 'Inteligencia Artificial');

INSERT INTO taller (nombre, cupo, id_ponente) 
VALUES ('Introducción a la IA', 30, 1);

INSERT INTO inscripciones (fecha, id_alumno, id_taller) 
VALUES ('2025-01-15', 1, 1);

SELECT * FROM alumno;
SELECT * FROM escuela;