public class Mantenimiento {
    
    private String fecha;
    private String tipo;
    private String descripcion;

    public Mantenimiento(String fecha, String tipo, String descripcion) {
        this.fecha = fecha;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public void displayInfo() {
        System.out.println("Mantenimiento:");
        System.out.println("Fecha: " + fecha);
        System.out.println("Tipo: " + tipo);
        System.out.println("Descripción: " + descripcion);
        System.out.println("------------------------");
    }
}
