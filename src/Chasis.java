public class Chasis {
    
    private String tipoChasis;
    private String dimensiones;
    private String peso;

    public Chasis(String tipoChasis, String dimensiones, String peso) {
        this.tipoChasis = tipoChasis;
        this.dimensiones = dimensiones;
        this.peso = peso;
    }

    public void displayInfo() {
        System.out.println("Chasis Information:");
        System.out.println("TipoChasis: " + tipoChasis);  // CORREGIDO
        System.out.println("Dimensiones: " + dimensiones);
        System.out.println("Peso: " + peso);
         System.out.println("------------------------");
    }
}
