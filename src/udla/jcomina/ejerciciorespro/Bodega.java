package udla.jcomina.ejerciciorespro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bodega {
    private static final int CAPACIDAD_MAXIMA = 200;
    private static final double PRESUPUESTO_MAXIMO = 10000;
    private List<Producto> listaproductos;
    private double saldoactual;
    private int ocupacionactual;


    public Bodega() {
        this.listaproductos = new ArrayList<>();
        this.saldoactual = PRESUPUESTO_MAXIMO;
        this.ocupacionactual = 0;
    }

    public boolean agregarProducto(Producto producto){
        double costototalCompra = producto.getPreciocompra()*producto.getCantidad();
        if((this.ocupacionactual+producto.getCantidad())>CAPACIDAD_MAXIMA){
            System.out.println("Error: La bodega esta llena");
            System.out.println("Espacio disponible: " + (CAPACIDAD_MAXIMA-this.ocupacionactual));
            return false;
        }


        if (costototalCompra > this.saldoactual){
            System.out.println("Error financiero: Presupuesto Insuficiente");
            System.out.println("Costo lote: $" + costototalCompra + "Saldo actual: $" + this.saldoactual);
            return false;
        }

        this.saldoactual -= costototalCompra;
        this.ocupacionactual += producto.getCantidad();
        this.listaproductos.add(producto);

        System.out.println("Producto registrado correctamente");
        return true;
    }

    public void registroVentas(int idprodcucto, int cantidad){
        if (listaproductos.isEmpty()){
            System.out.println("Error: No hay productos en la bodega");
            return;
        }
        boolean encontrado = false;

        for (Producto p : listaproductos){
            if (p.getID() == idprodcucto){
                encontrado = true;
                if (p.disminucionCantidad(cantidad)){
                    double ganancia= p.getPvp()*cantidad;
                    this.saldoactual += ganancia;
                    this.ocupacionactual -= cantidad;
                    System.out.println("Venta realizada correctamente. Ingresaron: $" + ganancia);
                }
            }
        }
        if (!encontrado){
            System.out.println("Error: No se encontro el producto");
        }
    }


    public void reporte(){
        System.out.println("\n ===== ESTADO DE LA BODEGA =====");
        System.out.println("Saldo actual: $" + this.saldoactual + " Inicial: $" + PRESUPUESTO_MAXIMO);
        System.out.println("Ocupacion actual: " + this.ocupacionactual + "/" + CAPACIDAD_MAXIMA + "unidades");
        System.out.println("--------------------------");

        if (listaproductos.isEmpty()){
            System.out.println("No hay productos en la bodega");
        } else {
            for (Producto p : listaproductos){
                p.mostrarInfo();
            }
        }
        System.out.println("---------------------------------------------------\n");
    }

    public void eliminarproducto(int id){
        if (listaproductos.isEmpty()){
            System.out.println("Error: No hay productos en la bodega a elimnar");
            return;
        }

        boolean encontrado = false;
        for(int i = 0; i < listaproductos.size(); i++){
            if (listaproductos.get(i).getID() == id){
                Producto p = listaproductos.get(i);
                this.ocupacionactual -= p.getCantidad();
                listaproductos.remove(i);
                encontrado = true;
                System.out.println("Producto eliminado correctamente");
                break;
            }
        }
        if (!encontrado){
            System.out.println("Error: No se encontro el producto");
        }
    }

    public void modificarProducto(int idProducto){
        if (listaproductos.isEmpty()){
            System.out.println("Error: No hay productos en la bodega para modificar");
            return;
        }
        Scanner sc = new Scanner(System.in);
        boolean encontrado = false;

        for (Producto p : listaproductos){
            if (p.getID()==idProducto ){
                encontrado = true;
                System.out.println("¿Qué desea cambiar?");
                System.out.println("1. Nombre");
                System.out.println("2. Precio Venta (PVP)");
                System.out.println("3. Cantidad (Stock)");
                System.out.println("4. Cancelar");
                System.out.print("Opción: ");
                int opc = sc.nextInt();
                sc.nextLine();

                switch (opc){
                    case 1:
                        System.out.println("Ingrese Nuevo Nombre: ");
                        String nuevonombre = sc.nextLine();
                        p.setNombreProducto(nuevonombre);
                        System.out.println("Nombre modificado a: " + nuevonombre);
                        break;
                    case 2:
                        System.out.println("Ingrese Nuevo Precio de Venta: ");
                        double nuevoPVP = sc.nextDouble();
                        p.setPvp(nuevoPVP);
                        System.out.println("Precio Venta modificado a: $" + nuevoPVP);
                        break;
                    case 3:
                        System.out.println("Ingrese nueva cantidad de stock: ");
                        int nuevostock = sc.nextInt();
                        p.setCantidad(nuevostock);
                        System.out.println("Cantidad modificada a: " + nuevostock);
                        break;
                    case 4:
                        System.out.println("Modificacion Cancelada");
                        break;
                    default:
                        System.out.println("Opcion invalida, intente nuevamente");
                }
                break;
            }
        }
        if (!encontrado){
            System.out.println("Error: No se encontro el producto con el ID: " + idProducto);
        }
    }

    public void vertodo(){
        System.out.println("\n=========================================== ");
        System.out.println(" DESPLIEGUE COMPLETO DE PRODUCTOS DEL ALAMACEN ");
        System.out.println("=============================================    ");

        if (listaproductos.isEmpty()){
            System.out.println("No hay productos en la bodega");
            return;
        }

        for (Producto p : listaproductos){
            p.mostrarInfo();
        }
        System.out.println("=========================================== \n");
    }


    public void reabastecerStock(int idProducto,int cantidad){
        if (listaproductos.isEmpty()){
            System.out.println("Error: No hay productos en la bodega");
            return;
        }

        boolean encontrado = false;

        for (Producto p : listaproductos){
            if(p.getID() == idProducto){
                encontrado = true;

                double costototalCompra = p.getPreciocompra()*cantidad;
                if(costototalCompra > this.saldoactual){
                    System.out.println("Error financiero: Presupuesto Insuficiente");
                    System.out.println("Costo lote: $" + costototalCompra + "Saldo actual: $" + this.saldoactual);
                    return;
                }

                if (this.ocupacionactual+cantidad>CAPACIDAD_MAXIMA){
                    System.out.println("Error: La bodega esta llena");
                    System.out.println("Espacio disponible: " + (CAPACIDAD_MAXIMA-this.ocupacionactual));
                    return;
                }

                p.aumentoCantidad(cantidad);

                this.saldoactual -= costototalCompra;
                this.ocupacionactual += cantidad;
                System.out.println("Producto reabastecido correctamente");
                System.out.println("El precio del reabastecimiento es: $" + costototalCompra);
                System.out.println("Nuevo stock: " + p.getCantidad() + " unidades");
                System.out.println("Saldo actual: $" + this.saldoactual);
            }
        }
        if (!encontrado){
            System.out.println("Error: No se encontro el producto con el ID: " + idProducto);
        }
    }







}
