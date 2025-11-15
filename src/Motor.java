public class Motor {
    
    private String tipo;
    private String cilindrada;
    private String potencia;

    public Motor(String tipo, String cilindrada, String potencia) {
        this.tipo = tipo;
        this.cilindrada = cilindrada;
        this.potencia = potencia;
    }

    public void displayInfo() {
        System.out.println("Motor Information:");
        System.out.println("Tipo: " + tipo);
        System.out.println("Cilindrada: " + cilindrada);
        System.out.println("Potencia: " + potencia);
         System.out.println("------------------------");
    }
}
