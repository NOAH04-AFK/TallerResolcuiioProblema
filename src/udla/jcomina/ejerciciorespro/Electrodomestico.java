package udla.jcomina.ejerciciorespro;

public class Electrodomestico extends Producto{
    private String categoria;
    private int voltaje;
    private int garantia;

    public Electrodomestico(int ID, String nombreProducto, int cantidad, double pvp, double preciocompra, int diaentrega, int tiempoReabasteciemiento, String categoria, int voltaje, int garantia) {
        super(ID, nombreProducto, cantidad, pvp, preciocompra, diaentrega, tiempoReabasteciemiento);
        this.categoria = categoria;
        this.voltaje = voltaje;
        this.garantia = garantia;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getVoltaje() {
        return voltaje;
    }

    public int getGarantia() {
        return garantia;
    }


    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Categoria: " + categoria);
        System.out.println("Voltaje: " + voltaje);
        System.out.println("Tiene una Garantia de: " + garantia + "meses");
    }




}
