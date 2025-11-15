public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Motor myMotor = new Motor("1.6SCe", "1.598cm³", "115 CV");
        myMotor.displayInfo();


        Transmision myTransmision = new Transmision("automatica", 6, "delantera");
myTransmision.displayInfo();



        
    }
}
