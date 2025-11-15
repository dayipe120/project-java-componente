public class Neumatico {
    
 private String marca;
    private String tamaño;
    private String presion;

    public Neumatico(String marca, String tamaño, String presion) {
        this.marca = marca;
        this.tamaño = tamaño;
        this.presion = presion;
    }

    public void displayInfo() {
        System.out.println("Neumatico Information:");
        System.out.println("Marca: " + marca);
        System.out.println("Tamaño: " + tamaño);
        System.out.println("Presion: " + presion);
         System.out.println("------------------------");
    }
}
