
package ConexionSQL;
 import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionADB {
    public static final String RESET = "\u001B[0m";
    public static final String rojo = "\u001B[31m";
    
    
    
     private static final String URL =
        "jdbc:sqlserver://localhost:1433;"
      + "databaseName=CafeLibreria12;"
      + "encrypt=false;";

    private static final String USER = "MewMew21";
    private static final String PASS = "admin";

    public static Connection conectar() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver"); // Driver explícito
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            System.out.println(rojo+"Error en la conexión: " + e.getMessage()+" (*n*)"+RESET);
            return null;
        }
    }
    
    
    
}
