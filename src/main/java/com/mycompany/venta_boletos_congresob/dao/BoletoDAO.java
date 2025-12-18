/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.dao;

import com.mycompany.venta_boletos_congresob.modelo.Boleto;
import com.mycompany.venta_boletos_congresob.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PC
 */
public class BoletoDAO {

    private final Connection conexion;

    public BoletoDAO() {
        this.conexion = ConexionBD.getInstance().getConexion();
    }

    // Crear - Guardar nuevo boleto
    public boolean guardar(Boleto boleto) {
        String sql = "INSERT INTO boleto (total, fecha_compra, id_alumno) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setDouble(1, boleto.getTotal());
            stmt.setDate(2, new java.sql.Date(boleto.getFechaCompra().getTime()));
            stmt.setInt(3, boleto.getIdAlumno());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Leer - Listar todos los boletos
    public List<Boleto> listar() {
        List<Boleto> lista = new ArrayList<>();
        String sql = "SELECT * FROM boleto";

        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Boleto b = new Boleto();
                b.setIdBoleto(rs.getInt("id_boleto"));
                b.setTotal(rs.getDouble("total"));
                b.setFechaCompra(rs.getDate("fecha_compra"));
                b.setIdAlumno(rs.getInt("id_alumno"));
                lista.add(b);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Buscar por ID - Para consultar boleto
    public Boleto buscarPorId(int idBoleto) {
        String sql = "SELECT * FROM boleto WHERE id_boleto = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idBoleto);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Boleto(
                    rs.getInt("id_boleto"),
                    rs.getDouble("total"),
                    rs.getDate("fecha_compra"),
                    rs.getInt("id_alumno")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Buscar por ID de alumno - Para saber si ya tiene boleto
    public Boleto buscarPorAlumno(int idAlumno) {
        String sql = "SELECT * FROM boleto WHERE id_alumno = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idAlumno);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Boleto(
                    rs.getInt("id_boleto"),
                    rs.getDouble("total"),
                    rs.getDate("fecha_compra"),
                    rs.getInt("id_alumno")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Actualizar - Modificar boleto existente
    public boolean actualizar(Boleto boleto) {
        String sql = "UPDATE boleto SET total=?, fecha_compra=? WHERE id_boleto=?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setDouble(1, boleto.getTotal());
            stmt.setDate(2, new java.sql.Date(boleto.getFechaCompra().getTime()));
            stmt.setInt(3, boleto.getIdBoleto());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar - Borrar boleto por ID
    public boolean eliminar(int idBoleto) {
        String sql = "DELETE FROM boleto WHERE id_boleto = ?";
        
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idBoleto);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}