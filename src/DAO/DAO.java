package DAO;

import java.sql.*;
import javax.swing.JOptionPane;

public class DAO {
    
    Connection conn;
    
    public DAO(String dbName){
        
        try{
    
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost/" + dbName;
            String user = "root";
            String password = "";
                
            conn = DriverManager.getConnection(url, user, password);
            
        }catch(Exception e){
        JOptionPane.showMessageDialog(null, "Ocurrio un error al conectarse con la base de datos: " + e.getMessage());
        }
    }
    
    public Connection getConn(){
        return conn;
    }
    
    public void pruebaConn(){
        try {
            if (conn != null){
                JOptionPane.showMessageDialog(null, "Conexion exitosa con la base de datos!");
            }else {
                JOptionPane.showMessageDialog(null, "No hay conexion con la base de datos.");
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error al verificar la conexion con la base de datos: " + e.getMessage());
        }
    }
    
}
