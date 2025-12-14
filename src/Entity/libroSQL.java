package Entity;

import ConexionSQL.ConexionADB;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import static ConexionNoSQL.ConexionM.getConexion;
import java.sql.PreparedStatement;

public class libroSQL {

    public static final String verde = "\u001B[32m";
    public static final String rojo = "\u001B[31m";
    public static final String reset = "\u001B[0m";

    public void insertarLibro(int IDlibro, String autor, String nombre, String editorial, double precio) {
        libroNoSQL lns = new libroNoSQL();
        try (Connection cn = ConexionADB.conectar()) {

            String sql = "{call IngresarLibro(?, ?, ?, ?, ?)}";

            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, IDlibro);
            ps.setString(2, autor);
            ps.setString(3, nombre);
            ps.setString(4, editorial);

            ps.setDouble(5, precio);

            ps.executeUpdate();
   
            System.out.println(verde+"✔ Libro insertado correctamente."+reset);
        } catch (Exception e) {
            System.out.println(rojo+"✘ Error: " + e.getMessage()+reset);
        }
    }

}
