package Principal;

import Entity.*;

import Pincel1.*;
import java.util.Scanner;

public class Main1 {

    public static final String azul = "\u001B[34m";
    public static final String reset = "\u001B[0m";

    public static void main(String[] args) {
        System.out.println("-/Menu 2======");
        
        Scanner SC = new Scanner(System.in);
        FachadaIngreso FI = new FachadaIngreso();
        FachadaSalida FS = new FachadaSalida();
        System.out.println(azul+"///////Reguistro de ventas de la cafeteria-libreria//////");
        int p1 = 0;

        String Escoger0 = azul+"----------0.Menu inicial ---------"
                + "\n- Ver alguna Tabla[1]"
                + "\n- Ingresar dato en alguna tabla[2]"
                + "\n- Salir[0]"
                + "-----------------";

        String Escoger1 = azul+"-------1. Tablas a ver------------"
                + "\n- 1.1 Cliente[1]"
                + "\n- 1.2 Libro[2]"
                + "\n- 1.3 Lista[3]"
                + "\n- 1.4 Venta[4]"
                + "\n- Salir[0]"
                + "-----------------";

        String Escoger2 = azul+"-------2.Ingresar Datos------------"
                + "\n- 2.1 Cliente[1]"
                + "\n- 2.2 Libro[2]"
                + "\n- 2.3 Lista[3]"
                + "\n- 2.4 Venta[4]"
                + "\n- Salir[0]"
                + "-----------------";

        int p2;
        int p3;

        do {
            System.out.println(azul+"¿Iniciar? [0]SI, [1]NO");
            p1 = SC.nextInt();
            if (p1 == 0) {
                do {

                    System.out.println(azul+"\n" + Escoger0);
                    p2 = SC.nextInt();
                    switch (p2) {
                        case 0:
                            System.out.println(azul+"Saliendo....");
                            break;
                        case 1:
                            do {
                                System.out.println(azul+"\n" + Escoger1);
                                p3 = SC.nextInt();
                                switch (p3) {
                                    case 0:
                                        System.out.println(azul+"Saliendo...");
                                        break;
                                    case 1:
                                        System.out.println(azul+"\n-Mostrar Cliente");
                                        FS.VerCliente();
                                        break;
                                    case 2:
                                        System.out.println(azul+"\n-Mostrar Libro");
                                        FS.VerLibro();
                                        break;
                                    case 3:
                                        System.out.println(azul+"\n-Mostrar Lista");
                                        FS.VerLista();
                                        break;
                                    case 4:
                                        System.out.println(azul+"\n-Mostrar Venta");
                                        FS.VerVenta();
                                        break;

                                    default:
                                        System.out.println(azul+"Error vuelve a intentarlo");
                                }
                            } while (p3 != 0);
                            break;
                        case 2:

                            do {
                                System.out.println(azul+"\n" + Escoger2);
                                p3 = SC.nextInt();
                                switch (p3) {
                                    case 0:
                                        System.out.println(azul+"Saliendo...");
                                        break;
                                    case 1:
                                        System.out.println(azul+"\n-Ingresar Cliente");
                                        System.out.println(azul+"-IDcliente:");
                                        int IDcliente = SC.nextInt();
                                        System.out.println(azul+"-Nombre: ");
                                        String nombre = SC.next();
                                        System.out.println(azul+"-DNI: ");
                                        int dni = SC.nextInt();
                                        System.out.println(azul+"-Edad: ");
                                        int edad = SC.nextInt();
                                        System.out.println(azul+"-Direccion: ");
                                        String direccion = SC.next();
                                         FI.IngresarEnCliente(IDcliente, nombre, dni, edad, direccion);
                                        

                                        break;
                                    case 2:
                                        System.out.println(azul+"\n-Ingresar Libro");
                                         System.out.println(azul+"-IDlibro: ");
                                        int IDlibro = SC.nextInt();
                                        System.out.println(azul+"-Nombre: ");
                                        String nombre2= SC.next();
                                        System.out.println(azul+"-Editorial");
                                        String editorial = SC.next();
                                        System.out.println(azul+"-Precio");
                                        double precio = SC.nextDouble();
                                        FI.IngresarEnLibro(IDlibro, nombre2, editorial, precio);
                                        break;
                                    case 3:
                                        System.out.println(azul+"\n-Ingresar Lista");
                                        System.out.println(azul+"-IDlista: ");
                                        int IDlista = SC.nextInt();
                                        System.out.println(azul+"-Precio: ");
                                        double precio2 = SC.nextDouble();
                                        System.out.println(azul+"-Total: ");
                                        double total = SC.nextDouble();
                                        System.out.println(azul+"-Fecha: ");
                                        String fecha = SC.next();
                                        System.out.println(azul+"-IDlibro: ");
                                        int IDlibro2 = SC.nextInt();
                                        
                                        FI.IngresarEnLista(IDlista, precio2, total, fecha, IDlibro2);
                                        break;
                                    case 4:
                                        System.out.println(azul+"\n-Ingresar Venta");
                                        System.out.println(azul+"-IDventa: ");
                                        int IDventa =  SC.nextInt();
                                        System.out.println(azul+"-Precio total: ");
                                        double preciototal = SC.nextDouble();
                                        System.out.println(azul+"-IDlista: ");
                                        int IDlista2 = SC.nextInt();
                                        System.out.println(azul+"-IDcliente: ");
                                        int IDcliente2 = SC.nextInt();
                                        System.out.println(azul+"-Fecha: ");
                                        String fecha2= SC.next();
                                        FI.IngresarEnVenta(IDventa, preciototal, IDlista2, IDcliente2, fecha2);
                                        break;

                                    default:
                                        System.out.println(azul+"Error vuelve a intentarlo");
                                }
                            } while (p3 != 0);

                            break;
                        default:
                            System.out.println(azul+"Error buelve a intentar"+reset);
                    }

                } while (p2 != 0);
            }

        } while (p1 != 1);

    }

}