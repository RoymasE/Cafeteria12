
package Entity;


import ConexionSQL.ConexionADB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import static ConexionNoSQL.ConexionM.getConexion;
import java.sql.PreparedStatement;

public class ventaSQL {
   
     public static final String verde = "\u001B[32m";
    public static final String rojo = "\u001B[31m";
    public static final String reset = "\u001B[0m";

    public void insertarVenta(int IDventa, double preciototal, int IDlista, int IDcliente, String fecha) {
        ventaNoSQL lns = new ventaNoSQL();
        try (Connection cn = ConexionADB.conectar()) {

            String sql = "{call IngresarVenta(?, ?, ?, ?, ?)}";

            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, IDventa);
            ps.setDouble(2, preciototal);
            ps.setInt(3, IDlista);
            ps.setInt(4, IDcliente);

            ps.setString(5,fecha);

            ps.executeUpdate();
       
            System.out.println(verde+"✔ Cliente insertado correctamente."+reset);
        } catch (Exception e) {
            System.out.println(rojo+"✘ Error: " + e.getMessage()+reset);
        }
    }
    
    
    
    
}
