
package Entity;
import ConexionNoSQL.ConexionM;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;
public class ventaNoSQL {
          public static final String reset = "\u001B[0m";
    public static final String amarrillo = "\u001B[33m";
    public static final String rojo = "\u001B[31m";
    public static final String verde = "\u001B[32m";

    public void insertarVentaMongo(int IDventa, double preciototal, int IDlista, int IDcliente, String fecha) {

        try {
            // 1. Obtener la conexión
            MongoDatabase db = ConexionM.getConexion();

            if (db == null) {
                System.out.println(rojo + "✘ No se pudo conectar a MongoDB." + reset);
                return;
            }

            // 2. Obtener la colección
            MongoCollection<Document> col = db.getCollection("venta");

            // 3. Crear el documento
            Document doc = new Document().append("IDventa", IDventa)
                    .append("preciototal", preciototal)
                    .append("IDlista", IDlista)
                    .append("IDcliente", IDcliente)
                    .append("fecha", fecha);

            // 4. Insertar
            col.insertOne(doc);

            System.out.println(verde + "✔ Venta insertado correctamente en MongoDB." + reset);

        } catch (Exception e) {
            System.out.println(rojo + "✘ Error MongoDB: " + e.getMessage() + reset);
        }
    }

    public void visualizarVenta() {
        try {
            MongoDatabase db = ConexionM.getConexion();
            MongoCollection<Document> col = db.getCollection("venta");

            for (Document doc : col.find()) {
                System.out.println(amarrillo + "---------------------------");
                System.out.println(amarrillo + "IDcliente:     " + doc.getInteger("IDventa"));

                System.out.println(amarrillo + "Nombre:  " + doc.getDouble("preciototal"));
                System.out.println(amarrillo + "DNI: " + doc.getInteger("IDlista"));
                System.out.println(amarrillo + "Edad: " + doc.getInteger("IDcliente"));
                System.out.println(amarrillo + "Direccion: " + doc.getString("fecha") + reset);
            }

        } catch (Exception e) {
            System.out.println(rojo + "✘ Error listando libros: " + e.getMessage() + reset);
        }
    }
    
    
    
    
}
