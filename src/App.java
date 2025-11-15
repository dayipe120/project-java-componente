public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Motor myMotor = new Motor("1.6SCe", "1.598cm³", "115 CV");
        myMotor.displayInfo();


        Transmision myTransmision = new Transmision("automatica", 6, "delantera");
myTransmision.displayInfo();


 Chasis myChasis = new Chasis("monocasco", "4.12 metros", "1,250kg");
myChasis.displayInfo();

Neumatico myNeumatico = new Neumatico("michelin", "205/55 R16", " 44 PSI");
myNeumatico.displayInfo();

SistemaElectrico mySistemaElectrico = new SistemaElectrico (" 12V", "LED completo", " parqueo, delanteros, traseros");
mySistemaElectrico.displayInfo();


SistemaFrenos mySistemaFrenos = new SistemaFrenos (" delanteros y traseros", "discos ventilados y solidos", "Si cuenta Sistema Antibloqueo de Frenos", "buen estado");
mySistemaFrenos.displayInfo();


RegistroVehicular myRegistroVehicular = new RegistroVehicular ("ABC123", "Juan Pérez", "12/02/2025");
myRegistroVehicular.displayInfo();

Mantenimiento myMantenimiento = new Mantenimiento ("12-11-2025", "mantenimiento preventivo", "cambio de aceite");
myMantenimiento.displayInfo();


Sensor mySensor = new Sensor ("crucero adaptativo (ACC)", "El tablero de instrumentos digital incluye medidor de temperatura del motor.", " Tiene alerta de presión de neumáticos (TPMS)");
mySensor.displayInfo();




        
    }
}
