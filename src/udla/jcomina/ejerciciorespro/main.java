package udla.jcomina.ejerciciorespro;

import java.util.Scanner;


public class main {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Bodega bodegaGeneral = new Bodega();

        int opc;
        do {
            menu();
            opc = sc.nextInt();
            switch (opc){
                case 1:
                    ingresoElectrodomesticos(bodegaGeneral);
                    break;
                case 2:
                    ingresoCelulares(bodegaGeneral);
                    break;
                case 3:
                    System.out.println("Ingrese el ID del producto a vender: ");
                    int id = sc.nextInt();
                    System.out.println("Cantidad a vender: ");
                    int cantidad = sc.nextInt();
                    bodegaGeneral.registroVentas(id,cantidad);
                    break;
                case 4:
                    System.out.println("-------- Reabastecer tu inventario --------");
                    System.out.println("Ingrese el ID del producto a reabastecer: ");
                    int idReabastecer = sc.nextInt();
                    System.out.println("Ingrese la cantidad a reabastecer: ");
                    int cantidadReabastecer = sc.nextInt();
                    bodegaGeneral.reabastecerStock(idReabastecer,cantidadReabastecer);
                    break;
                case 5:
                    System.out.println("Ingrese el ID del producto a eliminar: ");
                    int idEliminar = sc.nextInt();
                    bodegaGeneral.eliminarproducto(idEliminar);
                case 6:
                    System.out.println("Ingrese el ID del producto a modificar: ");
                    int idmodificar = sc.nextInt();
                    sc.nextLine();
                    bodegaGeneral.modificarProducto(idmodificar);
                    break;
                case 7:
                    bodegaGeneral.vertodo();
                    break;
                case 8:
                    bodegaGeneral.reporte();
                    break;
                case 9:
                    System.out.println("Gracias por usar nuestro sistema");
                    break;
                default:
                    System.out.println("Opcion invalida, intente nuevamente");
            }
        } while (opc!=9);
    }


    public static void menu(){
        System.out.println("\n===========================================");
        System.out.println("    SISTEMA DE GESTIÓN DEL ALMACENAMIENTO");
        System.out.println("===========================================");
        System.out.println("1. Registrar producto Electrodomestico");
        System.out.println("2. Registrar producto Celular");
        System.out.println("3. Vender producto");
        System.out.println("4. Reabastecer Stock");
        System.out.println("5. Eliminar producto");
        System.out.println("6. Modificar producto");
        System.out.println("7. Consultar producto");
        System.out.println("8. Reporte General de la bodega");
        System.out.println("9. Salir");
        System.out.println("Ingrese una opcion: ");
    }


    public static void ingresoElectrodomesticos(Bodega bodegaGeneral){
        System.out.println("------ INGRESE PRODUCTO ELECTRODOMESTICO ------");
        System.out.println("ID del producto: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Nombre del producto: ");
        String nombre = sc.nextLine();
        System.out.println("Cantidad: ");
        int cantidad = sc.nextInt();
        System.out.println("Precio de venta: ");
        double preciodeventa = sc.nextDouble();
        System.out.println("Precio de compra: ");
        double preciocompra = sc.nextDouble();
        System.out.println("Dias de entrega al Cliente: ");
        int diaentrega = sc.nextInt();
        System.out.println("Tiempo de reabastecimiento: ");
        int tiempoReabasteciemiento = sc.nextInt();
        sc.nextLine();
        System.out.print("Categoría (Linea Blanca / Climatizacion / Pequeños / Limpieza): ");
        String categoria = sc.nextLine();
        System.out.println("Voltaje: ");
        int voltaje = sc.nextInt();
        System.out.println("Garantia: ");
        int garanti = sc.nextInt();

        Electrodomestico nuevoElectrodomestico = new Electrodomestico(id,nombre,cantidad,preciodeventa,preciocompra,diaentrega,tiempoReabasteciemiento,categoria,voltaje,garanti);
        bodegaGeneral.agregarProducto(nuevoElectrodomestico);

    }

    static public void ingresoCelulares(Bodega bodegaGeneral){
        System.out.println("------ INGRESE PRODUCTO CELULAR ------");
        System.out.println("ID del producto: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Nombre del producto: ");
        String nombre = sc.nextLine();
        System.out.println("Cantidad: ");
        int cantidad = sc.nextInt();
        System.out.println("Precio de venta: ");
        double preciodeventa = sc.nextDouble();
        System.out.println("Precio de compra: ");
        double preciocompra = sc.nextDouble();
        System.out.println("Dias de entrega al Cliente: ");
        int diaentrega = sc.nextInt();
        System.out.println("Tiempo de reabastecimiento: ");
        int tiempoReabasteciemiento = sc.nextInt();
        System.out.println("Bateria: ");
        int bateria = sc.nextInt();
        System.out.println("Almacenamiento GB: ");
        int almacenamientoGB = sc.nextInt();
        System.out.println("RAM: ");
        int ram = sc.nextInt();
        sc.nextLine();
        System.out.println("Sistema Operativo: (IOS/ANDROID)");
        String sistemaOperativo = sc.nextLine();

        Celular nuevoCelular = new Celular(id,nombre,cantidad,preciodeventa,preciocompra,diaentrega,tiempoReabasteciemiento,bateria,almacenamientoGB,ram,sistemaOperativo);
        bodegaGeneral.agregarProducto(nuevoCelular);

    }

















}
