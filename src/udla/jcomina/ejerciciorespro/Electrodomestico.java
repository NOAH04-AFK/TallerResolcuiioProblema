package udla.jcomina.ejerciciorespro;

public class Electrodomestico extends Producto{
    private String eficienciaenergetica;
    private int voltaje;
    private int garantia;

    public Electrodomestico(int ID, String nombreProducto, int cantidad, double pvp, double preciocompra, int diaentrega, int tiempoReabasteciemiento, String eficienciaenergetica, int voltaje, int garantia) {
        super(ID, nombreProducto, cantidad, pvp, preciocompra, diaentrega, tiempoReabasteciemiento);
        this.eficienciaenergetica = eficienciaenergetica;
        this.voltaje = voltaje;
        this.garantia = garantia;
    }

    public String getEficienciaenergetica() {
        return eficienciaenergetica;
    }

    public int getVoltaje() {
        return voltaje;
    }

    public int getGarantia() {
        return garantia;
    }




    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Eficiencia energetica: " + eficienciaenergetica);
        System.out.println("Voltaje: " + voltaje);
        System.out.println("Garantia: " + garantia);
    }




}
