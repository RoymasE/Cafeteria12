
package Entity;
import ConexionNoSQL.ConexionM;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;
public class listaNoSQL {
    
       public static final String reset = "\u001B[0m";
    public static final String amarrillo = "\u001B[33m";
    public static final String rojo = "\u001B[31m";
    public static final String verde = "\u001B[32m";

    public void insertarListaMongo(int IDlista, double descuento, double total, String fechar, int IDlibro) {

        try {
            // 1. Obtener la conexión
            MongoDatabase db = ConexionM.getConexion();

            if (db == null) {
                System.out.println(rojo + "✘ No se pudo conectar a MongoDB." + reset);
                return;
            }

            // 2. Obtener la colección
            MongoCollection<Document> col = db.getCollection("lista");

            // 3. Crear el documento
            Document doc = new Document().append("IDlista", IDlista)
                    .append("descuento", descuento)
                    .append("total", total)
                    .append("fechar", fechar)
                    .append("IDlibro", IDlibro);

            // 4. Insertar
            col.insertOne(doc);

            System.out.println(verde + "✔ Libro insertado correctamente en MongoDB." + reset);

        } catch (Exception e) {
            System.out.println(rojo + "✘ Error MongoDB: " + e.getMessage() + reset);
        }
    }

    public void visualizarLista() {
        try {
            MongoDatabase db = ConexionM.getConexion();
            MongoCollection<Document> col = db.getCollection("lista");

            for (Document doc : col.find()) {
                System.out.println(amarrillo + "---------------------------");
                System.out.println(amarrillo + "IDlista:     " + doc.getInteger("IDlista"));

                System.out.println(amarrillo + "Descuento:  " + doc.getDouble("descuento"));
                System.out.println(amarrillo + "Total: " + doc.getDouble("total"));
                System.out.println(amarrillo + "Fecha: " + doc.getString("fechar"));
                System.out.println(amarrillo + "IDlibro: " + doc.getInteger("IDlibro") + reset);
            }

        } catch (Exception e) {
            System.out.println(rojo + "✘ Error listando libros: " + e.getMessage() + reset);
        }
    }
}
