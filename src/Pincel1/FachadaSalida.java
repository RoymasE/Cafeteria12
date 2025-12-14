package Pincel1;

import Entity.*;

import static Pincel1.FachadaIngreso.morado;
import static Pincel1.FachadaIngreso.reset;

public class FachadaSalida {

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

    public void VerCliente() {
        try {
            cNSQL.visualizarCliente();
        } catch (Exception e) {
            System.out.println(morado + "Error en dbs cliente" + e.getMessage() + reset);

        }
    }

    public void VerLibro() {
        try {
            lNSQL.visualizarLibros();
        } catch (Exception e) {
            System.out.println(morado + "Error en dbs libro" + e.getMessage() + reset);
        }

    }

    public void VerLista() {
        try {
            ltNSQL.visualizarLista();
        } catch (Exception e) {
            System.out.println(morado + "Error en dbs lista" + e.getMessage() + reset);
        }

    }

    public void VerVenta() {
        try {
            vNSQL.visualizarVenta();

        } catch (Exception e) {
            System.out.println(morado + "Error en dbs venta" + e.getMessage() + reset);

        }

    }

}
