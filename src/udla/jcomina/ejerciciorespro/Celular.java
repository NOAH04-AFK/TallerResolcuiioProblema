package udla.jcomina.ejerciciorespro;

public class Celular extends Producto{
    private int bateriaMah;
    private int alacenamietoGB;
    private int RAM;
    private String sistemaOperativo;

    public Celular(int ID, String nombreProducto, int cantidad, double pvp, double preciocompra, int diaentrega, int tiempoReabasteciemiento, int bateriaMah, int alacenamietoGB, int RAM, String sistemaOperativo) {
        super(ID, nombreProducto, cantidad, pvp, preciocompra, diaentrega, tiempoReabasteciemiento);
        this.bateriaMah = bateriaMah;
        this.alacenamietoGB = alacenamietoGB;
        this.RAM = RAM;
        this.sistemaOperativo = sistemaOperativo;
    }

    public int getBateriaMah() {
        return bateriaMah;
    }

    public int getAlacenamietoGB() {
        return alacenamietoGB;
    }

    public int getRAM() {
        return RAM;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Bateria: " + bateriaMah + "mah");
        System.out.println("Almacenamiento: " + alacenamietoGB + "GB");
        System.out.println("RAM: " + RAM + "GB");
        System.out.println("Sistema Operativo: " + sistemaOperativo);
    }







}
