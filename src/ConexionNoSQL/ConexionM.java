
package ConexionNoSQL;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionM {
    
        public static final String RESET = "\u001B[0m";
    public static final String rojo = "\u001B[31m";
    
    
    
   public static MongoDatabase getConexion() {

        try {
            MongoClient cliente = MongoClients.create("mongodb://localhost:27017");

            MongoDatabase db = cliente.getDatabase("CafeLibreria11");

     

            return db;   // ← devolvemos la conexión

        } catch (Exception e) {
            System.out.println(rojo+"Error en la conexión: " + e.getMessage()+RESET);
            return null;
        }
    }
    
    
    
}
