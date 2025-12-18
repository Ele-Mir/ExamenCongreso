/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.venta_boletos_congresob.util;

/**
 *
 * @author PC
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ConexionBD {
    
    private static ConexionBD instancia;
    private Connection conexion;
    private static final String DB_URL = "jdbc:mysql://localhost:3306/congresoBachilleres?serverTimezone=UTC";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    
    private ConexionBD(){
        try{
          Class.forName("com.mysql.cj.jdbc.Driver");  
          conexion = DriverManager.getConnection(DB_URL,USERNAME,PASSWORD);
        }
        catch(ClassNotFoundException|SQLException e){
            e.printStackTrace();
        }
    }
    //Este metodo nos ayuda o sirve para obtener la instancia unica 
        public static ConexionBD getInstance(){
            if(instancia==null){
                synchronized(ConexionBD.class){
                    if(instancia==null){
                        instancia = new ConexionBD();
                    }
                }
            }
            return instancia;
        }
        //Este metodo retorna la conexion como tal
        public Connection getConexion(){
            return conexion;
        }
}