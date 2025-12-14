package Pincel1;

import Entity.*;

public class FachadaIngreso {
    
    private clienteNoSQL cNSQL = new clienteNoSQL();
    private clienteSQL cSQL = new clienteSQL();
    private libroNoSQL lNSQL = new libroNoSQL();
    private libroSQL lSQL = new libroSQL();
    private ventaNoSQL vNSQL = new ventaNoSQL();
    private ventaSQL vSQL = new ventaSQL();
    private listaNoSQL ltNSQL = new listaNoSQL();
    private listaSQL ltSQL = new listaSQL();
    public static final String morado = "\u001B[35m";    
    public static final String reset = "\u001B[0m";
    
    public void IngresarEnCliente(int IDcliente, String nombre, int dni, int edad, String direccion) {
        try {
            cSQL.insertarCliente(IDcliente, nombre, dni, edad, direccion);
            cNSQL.insertarClienteMongo(IDcliente, nombre, dni, edad, direccion);
            
        } catch (Exception e) {
            System.out.println(morado + "Error en dbs cliente" + e.getMessage() + reset);
        }
        
    }
    
    public void IngresarEnLibro(int IDlibro, String nombre, String editorial, double precio) {
        try {
            lSQL.insertarLibro(IDlibro, nombre, nombre, editorial, precio);
            lNSQL.insertarLibroMongo(IDlibro, nombre, nombre, editorial, precio);
            
        } catch (Exception e) {
            System.out.println(morado + "Error en dbs libro" + e.getMessage() + reset);
        }
        
    }
    
    public void IngresarEnLista(int IDlista, double precio, double total, String fecha, int IDlibro) {
        try {
            
          ltSQL.insertarLibro(IDlista, precio, total, fecha, IDlibro);
            ltNSQL.insertarListaMongo(IDlista, precio, total, fecha, IDlibro);
        } catch (Exception e) {
            System.out.println(morado + "Error en dbs lista" + e.getMessage() + reset);
        }
        
    }
    
    
    
    public void IngresarEnVenta(int IDventa, double preciototal, int IDlista, int IDcliente, String fecha){
    try{
    vSQL.insertarVenta(IDventa, preciototal, IDlista, IDcliente, fecha);
        vNSQL.insertarVentaMongo(IDventa, preciototal, IDlista, IDcliente, fecha);
        
    }catch(Exception e){
    
          System.out.println(morado + "Error en dbs venta" + e.getMessage() + reset);
    }
    
    
    }
    
    
}
