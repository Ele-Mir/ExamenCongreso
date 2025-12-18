/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.dao;

/**
 *
 * @author PC
 */


import com.mycompany.venta_boletos_congresob.modelo.Alumno;
import com.mycompany.venta_boletos_congresob.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class AlumnoDAO {

    private final Connection conexion;

    public AlumnoDAO() {
        this.conexion = ConexionBD.getInstance().getConexion();
    }

    // Crear - Guardar nuevo alumno
    public boolean guardar(Alumno alumno) {
        String sql = "INSERT INTO alumno (nombre, apellidos, correo, telefono, id_escuela) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, alumno.getNombre());
            stmt.setString(2, alumno.getApellidos());
            stmt.setString(3, alumno.getCorreo());
            stmt.setString(4, alumno.getTelefono());
            stmt.setInt(5, alumno.getIdEscuela());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Leer - Listar todos los alumnos
    public List<Alumno> listar() {
        List<Alumno> lista = new ArrayList<>();
        String sql = "SELECT * FROM alumno";

        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Alumno a = new Alumno();
                a.setIdAlumno(rs.getInt("id_alumno"));
                a.setNombre(rs.getString("nombre"));
                a.setApellidos(rs.getString("apellidos"));
                a.setCorreo(rs.getString("correo"));
                a.setTelefono(rs.getString("telefono"));
                a.setIdEscuela(rs.getInt("id_escuela"));
                lista.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Buscar por ID - Para editar/consultar
    public Alumno buscarPorId(int idAlumno) {
        String sql = "SELECT * FROM alumno WHERE id_alumno = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idAlumno);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Alumno(
                    rs.getInt("id_alumno"),
                    rs.getString("nombre"),
                    rs.getString("apellidos"),
                    rs.getString("correo"),
                    rs.getString("telefono"),
                    rs.getInt("id_escuela")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Actualizar - Modificar alumno existente
    public boolean actualizar(Alumno alumno) {
        String sql = "UPDATE alumno SET nombre=?, apellidos=?, correo=?, telefono=?, id_escuela=? WHERE id_alumno=?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, alumno.getNombre());
            stmt.setString(2, alumno.getApellidos());
            stmt.setString(3, alumno.getCorreo());
            stmt.setString(4, alumno.getTelefono());
            stmt.setInt(5, alumno.getIdEscuela());
            stmt.setInt(6, alumno.getIdAlumno());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar - Borrar alumno por ID
    public boolean eliminar(int idAlumno) {
        String sql = "DELETE FROM alumno WHERE id_alumno = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idAlumno);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
