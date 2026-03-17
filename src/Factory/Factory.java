package Factory;

import java.sql.*;
import DAO.DAO;
import Entity.Entity;

public class Factory {
    
    DAO conn = new DAO("examen");
    
    Statement st = null;
    ResultSet rs = null;
    Connection c;
    
    public boolean insert(Entity entity){
        
        boolean success = false;
        String query = "";
        
        try{
            
            c = conn.getConn();
            st = c.createStatement();
            
            query += "INSERT INTO tipoC (id, nombre, telefono, ciudad) VALUES(";
            query += "" + entity.getId() + ", ";
            query += "'" + entity.getNombre() + "', ";
            query += "'" + entity.getTelefono() + "', ";
            query += "'" + entity.getCiudad() + "')";
            
            st.execute(query);
            success = true;
            
        }catch(SQLException e){
            
        }
        
        return success;
    }
    
}
