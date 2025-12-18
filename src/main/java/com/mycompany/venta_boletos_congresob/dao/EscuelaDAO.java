/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.dao;
import com.mycompany.venta_boletos_congresob.modelo.Escuela;
import com.mycompany.venta_boletos_congresob.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PC
 */

public class EscuelaDAO {

    private final Connection conexion;

    public EscuelaDAO() {
        this.conexion = ConexionBD.getInstance().getConexion();
    }

    // Crear - Guardar nueva escuela
    public boolean guardar(Escuela escuela) {
        String sql = "INSERT INTO escuela (nombre) VALUES (?)";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, escuela.getNombre());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Leer - Listar todas las escuelas
    public List<Escuela> listar() {
        List<Escuela> lista = new ArrayList<>();
        String sql = "SELECT * FROM escuela";

        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Escuela e = new Escuela();
                e.setIdEscuela(rs.getInt("id_escuela"));
                e.setNombre(rs.getString("nombre"));
                lista.add(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Buscar por ID - Para editar/consultar
    public Escuela buscarPorId(int idEscuela) {
        String sql = "SELECT * FROM escuela WHERE id_escuela = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idEscuela);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Escuela(
                    rs.getInt("id_escuela"),
                    rs.getString("nombre")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Actualizar - Modificar escuela existente
    public boolean actualizar(Escuela escuela) {
        String sql = "UPDATE escuela SET nombre=? WHERE id_escuela=?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, escuela.getNombre());
            stmt.setInt(2, escuela.getIdEscuela());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar - Borrar escuela por ID
    public boolean eliminar(int idEscuela) {
        String sql = "DELETE FROM escuela WHERE id_escuela = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idEscuela);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}