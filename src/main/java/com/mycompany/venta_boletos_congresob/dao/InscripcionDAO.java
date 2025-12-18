/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.dao;

import com.mycompany.venta_boletos_congresob.modelo.Inscripcion;
import com.mycompany.venta_boletos_congresob.util.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;  
import java.util.ArrayList;
import java.util.List;     

/**
 *
 * @author PC
 */
public class InscripcionDAO {

    private final Connection conexion;

    public InscripcionDAO() {
        this.conexion = ConexionBD.getInstance().getConexion();
    }

    // Crear - Registrar inscripción
    public boolean guardar(Inscripcion inscripcion) {
        // Validar si el alumno ya está inscrito
        if (alumnoYaInscrito(inscripcion.getIdAlumno())) {
            System.out.println("El alumno ya tiene una inscripción");
            return false;
        }

        String sql = "INSERT INTO inscripciones (fecha, id_alumno, id_taller) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(inscripcion.getFecha().getTime()));
            stmt.setInt(2, inscripcion.getIdAlumno());
            stmt.setInt(3, inscripcion.getIdTaller());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al guardar inscripción: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Verificar si alumno ya está inscrito
    public boolean alumnoYaInscrito(int idAlumno) {
        String sql = "SELECT COUNT(*) FROM inscripciones WHERE id_alumno = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idAlumno);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar inscripción: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // Listar inscripciones con detalles (para JTable)
    public List<Object[]> listarConDetalle() {
        List<Object[]> lista = new ArrayList<>();

        String sql = "SELECT i.id_inscripcion, i.fecha, " +
                     "CONCAT(a.nombre, ' ', a.apellidos) AS alumno, " +
                     "t.nombre AS taller " +
                     "FROM inscripciones i " +
                     "INNER JOIN alumno a ON i.id_alumno = a.id_alumno " +
                     "INNER JOIN taller t ON i.id_taller = t.id_taller " +
                     "ORDER BY i.fecha DESC";

        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Object[] fila = new Object[4];
                fila[0] = rs.getInt("id_inscripcion");
                fila[1] = rs.getDate("fecha");
                fila[2] = rs.getString("alumno");
                fila[3] = rs.getString("taller");
                lista.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar inscripciones: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    // Buscar por ID
    public Inscripcion buscarPorId(int idInscripcion) {
        String sql = "SELECT * FROM inscripciones WHERE id_inscripcion = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idInscripcion);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Inscripcion ins = new Inscripcion();
                ins.setIdInscripcion(rs.getInt("id_inscripcion"));
                ins.setFecha(rs.getDate("fecha"));
                ins.setIdAlumno(rs.getInt("id_alumno"));
                ins.setIdTaller(rs.getInt("id_taller"));
                return ins;
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar inscripción por ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // Buscar inscripción por alumno
    public Inscripcion buscarPorAlumno(int idAlumno) {
        String sql = "SELECT * FROM inscripciones WHERE id_alumno = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idAlumno);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Inscripcion ins = new Inscripcion();
                ins.setIdInscripcion(rs.getInt("id_inscripcion"));
                ins.setFecha(rs.getDate("fecha"));
                ins.setIdAlumno(rs.getInt("id_alumno"));
                ins.setIdTaller(rs.getInt("id_taller"));
                return ins;
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar inscripción por alumno: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // Actualizar inscripción
    public boolean actualizar(Inscripcion inscripcion) {
        String sql = "UPDATE inscripciones SET fecha = ?, id_taller = ? WHERE id_inscripcion = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(inscripcion.getFecha().getTime()));
            stmt.setInt(2, inscripcion.getIdTaller());
            stmt.setInt(3, inscripcion.getIdInscripcion());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar inscripción: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar inscripción
    public boolean eliminar(int idInscripcion) {
        String sql = "DELETE FROM inscripciones WHERE id_inscripcion = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idInscripcion);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar inscripción: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Listar todas las inscripciones (sin JOIN)
    public List<Inscripcion> listar() {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM inscripciones ORDER BY fecha DESC";
        
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Inscripcion ins = new Inscripcion();
                ins.setIdInscripcion(rs.getInt("id_inscripcion"));
                ins.setFecha(rs.getDate("fecha"));
                ins.setIdAlumno(rs.getInt("id_alumno"));
                ins.setIdTaller(rs.getInt("id_taller"));
                lista.add(ins);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar inscripciones básicas: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    // Verificar cupo disponible en taller
    public boolean verificarCupoTaller(int idTaller) {
        // Consulta para obtener inscripciones por taller
        String sql = "SELECT COUNT(*) FROM inscripciones WHERE id_taller = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idTaller);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int inscritos = rs.getInt(1);
                
                // Obtener cupo del taller
                String sqlCupo = "SELECT cupo FROM taller WHERE id_taller = ?";
                try (PreparedStatement stmtCupo = conexion.prepareStatement(sqlCupo)) {
                    stmtCupo.setInt(1, idTaller);
                    ResultSet rsCupo = stmtCupo.executeQuery();
                    if (rsCupo.next()) {
                        int cupoTotal = rsCupo.getInt("cupo");
                        return inscritos < cupoTotal; // True si hay cupo disponible
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar cupo: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}