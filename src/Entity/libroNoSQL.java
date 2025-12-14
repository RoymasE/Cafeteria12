package Entity;

import ConexionNoSQL.ConexionM;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;

public class libroNoSQL {

    public static final String reset = "\u001B[0m";
    public static final String amarrillo = "\u001B[33m";
    public static final String rojo = "\u001B[31m";
    public static final String verde = "\u001B[32m";

    public void insertarLibroMongo(int IDlibro, String autor, String nombre, String editorial, double precio) {

        try {
            // 1. Obtener la conexión
            MongoDatabase db = ConexionM.getConexion();

            if (db == null) {
                System.out.println(rojo + "✘ No se pudo conectar a MongoDB." + reset);
                return;
            }

            // 2. Obtener la colección
            MongoCollection<Document> col = db.getCollection("libro");

            // 3. Crear el documento
            Document doc = new Document().append("IDlibro", IDlibro)
                    .append("autor", autor)
                    .append("nombre", nombre)
                    .append("editorial", editorial)
                    .append("precio", precio);

            // 4. Insertar
            col.insertOne(doc);

            System.out.println(verde + "✔ Libro insertado correctamente en MongoDB." + reset);

        } catch (Exception e) {
            System.out.println(rojo + "✘ Error MongoDB: " + e.getMessage() + reset);
        }
    }

    public void visualizarLibros() {
        try {
            MongoDatabase db = ConexionM.getConexion();
            MongoCollection<Document> col = db.getCollection("libro");

            for (Document doc : col.find()) {
                System.out.println(amarrillo + "---------------------------");
                System.out.println(amarrillo + "IDlibro:     " + doc.getInteger("IDlibro"));

                System.out.println(amarrillo + "Autor:  " + doc.getString("autor"));
                System.out.println(amarrillo + "Nombre: " + doc.getString("nombre"));
                System.out.println(amarrillo + "Editorial: " + doc.getString("editorial"));
                System.out.println(amarrillo + "Precio: " + doc.getDouble("precio") + reset);
            }

        } catch (Exception e) {
            System.out.println(rojo + "✘ Error listando libros: " + e.getMessage() + reset);
        }
    }

}
