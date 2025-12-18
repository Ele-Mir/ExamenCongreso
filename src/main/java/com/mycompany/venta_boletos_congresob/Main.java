/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.venta_boletos_congresob;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;
import com.mycompany.venta_boletos_congresob.vistas.Frm_principal;

/**
 *
 * @author PC
 */
public class Main {
    public static void main(String[] args) {
        try{
           UIManager.setLookAndFeel(new FlatLightLaf());
         //UIManager.setLookAndFeel("com.sun.java.swing.plaf.nimbus.NimbusLookAndFeel");
         //UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
         //UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
         //UIManager.setLookAndFeel("com.sun.java.swing.plaf.motif.MotifLookAndFeel");
        }
        catch(Exception ex){
            System.out.println("No se pudo aplicar FlatLaf.");
        }
        new Frm_principal().setVisible(true);
    }
}
