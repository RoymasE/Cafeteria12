
package Entity;

import ConexionSQL.ConexionADB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import static ConexionNoSQL.ConexionM.getConexion;
import java.sql.PreparedStatement;

public class listaSQL {
    
    
    public static final String verde = "\u001B[32m";
    public static final String rojo = "\u001B[31m";
    public static final String reset = "\u001B[0m";

    public void insertarLibro(int IDlista, double descuento, double total, String fechar, int IDlibro) {
        listaNoSQL lns = new listaNoSQL();
        try (Connection cn = ConexionADB.conectar()) {

            String sql = "{call IngresarLista(?, ?, ?, ?, ?)}";

            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, IDlista);
            ps.setDouble(2, descuento);
            ps.setDouble(3, total);
            ps.setString(4, fechar);

            ps.setInt(5,IDlibro);

            ps.executeUpdate();
       
            System.out.println(verde+"✔ Lista insertado correctamente."+reset);
        } catch (Exception e) {
            System.out.println(rojo+"✘ Error: " + e.getMessage()+reset);
        }
    }
    
}
