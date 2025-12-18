/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.dao;

import com.mycompany.venta_boletos_congresob.modelo.Ponente;
import com.mycompany.venta_boletos_congresob.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author PC
 */
public class PonenteDAO {

    private final Connection conexion;

    public PonenteDAO() {
        this.conexion = ConexionBD.getInstance().getConexion();
    }

    // Crear - Guardar nuevo ponente
    public boolean guardar(Ponente ponente) {
        String sql = "INSERT INTO ponente (nombre, especialidad) VALUES (?, ?)";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, ponente.getNombre());
            stmt.setString(2, ponente.getEspecialidad());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Leer - Listar todos los ponentes
    public List<Ponente> listar() {
        List<Ponente> lista = new ArrayList<>();
        String sql = "SELECT * FROM ponente";

        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Ponente p = new Ponente();
                p.setIdPonente(rs.getInt("id_ponente"));
                p.setNombre(rs.getString("nombre"));
                p.setEspecialidad(rs.getString("especialidad"));
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Buscar por ID - Para editar/consultar
    public Ponente buscarPorId(int idPonente) {
        String sql = "SELECT * FROM ponente WHERE id_ponente = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idPonente);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Ponente(
                    rs.getInt("id_ponente"),
                    rs.getString("nombre"),
                    rs.getString("especialidad")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Actualizar - Modificar ponente existente
    public boolean actualizar(Ponente ponente) {
        String sql = "UPDATE ponente SET nombre=?, especialidad=? WHERE id_ponente=?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, ponente.getNombre());
            stmt.setString(2, ponente.getEspecialidad());
            stmt.setInt(3, ponente.getIdPonente());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar - Borrar ponente por ID
    public boolean eliminar(int idPonente) {
        String sql = "DELETE FROM ponente WHERE id_ponente = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idPonente);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}