
package Entity;

import ConexionSQL.ConexionADB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import static ConexionNoSQL.ConexionM.getConexion;
import java.sql.PreparedStatement;

public class clienteSQL {
    
      public static final String verde = "\u001B[32m";
    public static final String rojo = "\u001B[31m";
    public static final String reset = "\u001B[0m";

    public void insertarCliente(int IDcliente, String nombre, int dni, int edad, String direccion) {
        clienteNoSQL lns = new clienteNoSQL();
        try (Connection cn = ConexionADB.conectar()) {

            String sql = "{call IngresarCliente(?, ?, ?, ?, ?)}";

            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, IDcliente);
            ps.setString(2, nombre);
            ps.setInt(3, dni);
            ps.setInt(4, edad);

            ps.setString(5,direccion);

            ps.executeUpdate();

            System.out.println(verde+"✔ Cliente insertado correctamente."+reset);
        } catch (Exception e) {
            System.out.println(rojo+"✘ Error: " + e.getMessage()+reset);
        }
    }
    
    
}
