public class RegistroVehicular {
    
 private String matricula;
    private String propietario;
    private String fechaRegistro;

    public RegistroVehicular(String matricula, String propietario, String fechaRegistro) {
        this.matricula = matricula;
        this.propietario = propietario;
        this.fechaRegistro = fechaRegistro;
    }

    public void displayInfo() {
        System.out.println("Registro Vehicular Information:");
        System.out.println("Matricula: " + matricula);
        System.out.println("Propietario: " + propietario);
        System.out.println("Fecha de registro: " + fechaRegistro);
         System.out.println("------------------------");
    }
}