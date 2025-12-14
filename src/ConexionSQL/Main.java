
package ConexionSQL;
import static ConexionSQL.ConexionADB.conectar;
import java.sql.Connection;
public class Main {
    public static final String VERDE= "\u001B[32m";
    public static final String RESET = "\u001B[0m";
    public static void main(String[] args) {
        Connection c =  conectar();
        if(c != null){
            System.out.println(VERDE+"Se conecto con exito (*u*)"+RESET);
        }
       
        
        
    }
    
}
