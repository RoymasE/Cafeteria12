
package ConexionNoSQL;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.internal.event.EventListenerHelper;
import static ConexionNoSQL.ConexionM.getConexion;

public class Main {
  public static final String VERDE= "\u001B[32m";
    public static final String RESET = "\u001B[0m";
    public static void main(String[] args) {
    
        MongoDatabase Mc = getConexion();
    if(Mc != null){
        System.out.println(VERDE+"Conexion exitosa (*u*)"+RESET);
    }
        
        
        
    }

    
    
}
