
package Entity;
import ConexionNoSQL.ConexionM;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;

public class clienteNoSQL {
        public static final String reset = "\u001B[0m";
    public static final String amarrillo = "\u001B[33m";
    public static final String rojo = "\u001B[31m";
    public static final String verde = "\u001B[32m";

    public void insertarClienteMongo(int IDcliente, String nombre, int dni, int edad, String direccion) {

        try {
            // 1. Obtener la conexión
            MongoDatabase db = ConexionM.getConexion();

            if (db == null) {
                System.out.println(rojo + "✘ No se pudo conectar a MongoDB." + reset);
                return;
            }

            // 2. Obtener la colección
            MongoCollection<Document> col = db.getCollection("cliente");

            // 3. Crear el documento
            Document doc = new Document().append("IDcliente", IDcliente)
                    .append("nombre", nombre)
                    .append("dni", dni)
                    .append("edad", edad)
                    .append("direccion", direccion);

            // 4. Insertar
            col.insertOne(doc);

            System.out.println(verde + "✔ Cliente insertado correctamente en MongoDB." + reset);

        } catch (Exception e) {
            System.out.println(rojo + "✘ Error MongoDB: " + e.getMessage() + reset);
        }
    }

    public void visualizarCliente() {
        try {
            MongoDatabase db = ConexionM.getConexion();
            MongoCollection<Document> col = db.getCollection("cliente");

            for (Document doc : col.find()) {
                System.out.println(amarrillo + "---------------------------");
                System.out.println(amarrillo + "IDcliente:     " + doc.getInteger("IDcliente"));

                System.out.println(amarrillo + "Nombre:  " + doc.getString("nombre"));
                System.out.println(amarrillo + "DNI: " + doc.getInteger("dni"));
                System.out.println(amarrillo + "Edad: " + doc.getInteger("edad"));
                System.out.println(amarrillo + "Direccion: " + doc.getString("direccion") + reset);
            }

        } catch (Exception e) {
            System.out.println(rojo + "✘ Error listando libros: " + e.getMessage() + reset);
        }
    }
    
    
}
