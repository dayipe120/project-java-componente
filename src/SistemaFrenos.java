public class SistemaFrenos {
    
    private String TipoSis;
    private String discos;
    private String ABS;
    private String estado;

    public SistemaFrenos(String TipoSis, String discos, String ABS, String estado) {
        this.TipoSis = TipoSis;
        this.discos = discos;
        this. ABS = ABS;
        this.estado = estado;
    }

    public void displayInfo() {
        System.out.println("Sistema de frenos Information:");
        System.out.println("TipoSis: " + TipoSis);
        System.out.println("Discos: " + discos);
        System.out.println("ABS: " + ABS);
        System.out.println("Estado: " + estado);
         System.out.println("------------------------");
    }

     }

