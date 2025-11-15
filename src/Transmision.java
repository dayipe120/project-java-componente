public class Transmision {

    private String tipoTrans;
    private int marchas;
    private String traccion;

    // Constructor
    public Transmision(String tipoTrans, int marchas, String traccion) {
        this.tipoTrans = tipoTrans;
        this.marchas = marchas;
        this.traccion = traccion;
    }

    // Method
    public void displayInfo() {
        System.out.println("Transmision Information:");
        System.out.println("tipoTrans: " + tipoTrans);
        System.out.println("marchas: " + marchas);
        System.out.println("traccion: " + traccion);
         System.out.println("------------------------");
    }
}
