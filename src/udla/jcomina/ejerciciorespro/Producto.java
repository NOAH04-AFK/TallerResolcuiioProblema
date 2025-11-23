package udla.jcomina.ejerciciorespro;

public class Producto {
    private int ID;
    private String nombreProducto;
    private int cantidad;
    private double pvp;
    private double preciocompra;
    private int diaentrega;
    private int tiempoReabasteciemiento;

    public Producto() {
    }

    public Producto(int ID, String nombreProducto, int cantidad, double pvp, double preciocompra, int diaentrega, int tiempoReabasteciemiento) {
        this.ID = ID;
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
        this.pvp = pvp;
        this.preciocompra = preciocompra;
        this.diaentrega = diaentrega;
        this.tiempoReabasteciemiento = tiempoReabasteciemiento;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public int getID() {
        return ID;
    }

    public double getPvp() {
        return pvp;
    }

    public double getPreciocompra() {
        return preciocompra;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getDiaentrega() {
        return diaentrega;
    }

    public int getTiempoReabasteciemiento() {
        return tiempoReabasteciemiento;
    }

    public void aumentoCantidad(int cantidad){
        if (cantidad > 0){
            this.cantidad += cantidad;
        }
    }


    public void setID(int ID) {
        this.ID = ID;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public void setPvp(double pvp) {
        this.pvp = pvp;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public boolean disminucionCantidad(int cantidad){
        if (cantidad <= this.cantidad && cantidad > 0 ){
            this.cantidad -= cantidad;
            return true;
        }
        return false;
    }

    public void mostrarInfo(){
        System.out.println("ID del Producto: " + ID);
        System.out.println("Nombre del producto: " + nombreProducto);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio del producto: " + pvp);
        System.out.println("Tiempo de entrega: " + diaentrega + "dias");
    }
}
