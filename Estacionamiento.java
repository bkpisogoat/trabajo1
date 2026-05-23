import java.util.Scanner;

public class Estacionamiento {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        System.out.println("1. Moto\n2. Auto\n3. Camión");
        System.out.print("Tipo de vehículo: ");
        int tipo = sn.nextInt();
        System.out.print("Horas de estacionamiento: ");
        int horas = sn.nextInt();
        
        double tarifaBase = 0;
        boolean vehiculoValido = true;

        switch (tipo) {
            case 1: tarifaBase = 2.0; break;  // Moto
            case 2: tarifaBase = 5.0; break;  // Auto
            case 3: tarifaBase = 10.0; break; // Camión
            default: 
                System.out.println("Vehículo no reconocido.");
                vehiculoValido = false;
        }

        if (vehiculoValido) {
            double total = tarifaBase * horas;
            System.out.println("Tarifa por hora: $" + tarifaBase);
            System.out.println("Total a pagar por " + horas + " horas: $" + total);
        }
        sn.close();
    }
}