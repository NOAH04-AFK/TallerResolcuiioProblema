package udla.jcomina.ejerciciorespro;

import java.util.ArrayList;
import java.util.List;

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
        System.out.println("Saldo actual: $" + this.saldoactual + "Inicial: $" + PRESUPUESTO_MAXIMO);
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

    public void modificarProducto(int idProducto,String nuevoNombre, double nuevoPrecio){
        if (listaproductos.isEmpty()){
            System.out.println("Error: No hay productos en la bodega para modificar");
            return;
        }

        boolean encontrado = false;

        for (Producto p : listaproductos){
            if (p.getID()==idProducto ){

                p.setNombreProducto(nuevoNombre);
                p.setPvp(nuevoPrecio);

                System.out.println("Producto actulizado con exito");
                System.out.println("Nuevo nombre: " + nuevoNombre);
                System.out.println("Nuevo precio: $" + nuevoPrecio);

                encontrado = true;
                break;
            }
        }
        if (!encontrado){
            System.out.println("Error: No se encontro el producto con el ID: " + idProducto);
        }
    }

    public void vertodo(){
        System.out.println("\n=========================================== ");
        System.out.println(" DESPLIEGUE COMPLETO DE PRODUCTOS DEL ALAMCEN ");
        System.out.println(" =============================================    ");

        if (listaproductos.isEmpty()){
            System.out.println("No hay productos en la bodega");
            return;
        }

        for (Producto p : listaproductos){
            p.mostrarInfo();
        }
        System.out.println("=========================================== \n");

    }








}
