/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.dao;

import com.mycompany.venta_boletos_congresob.modelo.Taller;
import com.mycompany.venta_boletos_congresob.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author PC
 */
public class TallerDAO {

    private final Connection conexion;

    public TallerDAO() {
        this.conexion = ConexionBD.getInstance().getConexion();
    }

    // Crear - Guardar nuevo taller
    public boolean guardar(Taller taller) {
        String sql = "INSERT INTO taller (nombre, cupo, id_ponente) VALUES (?, ?, ?)";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, taller.getNombre());
            stmt.setInt(2, taller.getCupo());
            stmt.setInt(3, taller.getIdPonente());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Leer - Listar todos los talleres
    public List<Taller> listar() {
        List<Taller> lista = new ArrayList<>();
        String sql = "SELECT * FROM taller";

        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Taller t = new Taller();
                t.setIdTaller(rs.getInt("id_taller"));
                t.setNombre(rs.getString("nombre"));
                t.setCupo(rs.getInt("cupo"));
                t.setIdPonente(rs.getInt("id_ponente"));
                lista.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Buscar por ID - Para editar/consultar
    public Taller buscarPorId(int idTaller) {
        String sql = "SELECT * FROM taller WHERE id_taller = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idTaller);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Taller(
                    rs.getInt("id_taller"),
                    rs.getString("nombre"),
                    rs.getInt("cupo"),
                    rs.getInt("id_ponente")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Actualizar - Modificar taller existente
    public boolean actualizar(Taller taller) {
        String sql = "UPDATE taller SET nombre=?, cupo=?, id_ponente=? WHERE id_taller=?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, taller.getNombre());
            stmt.setInt(2, taller.getCupo());
            stmt.setInt(3, taller.getIdPonente());
            stmt.setInt(4, taller.getIdTaller());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar - Borrar taller por ID
    public boolean eliminar(int idTaller) {
        String sql = "DELETE FROM taller WHERE id_taller = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idTaller);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
