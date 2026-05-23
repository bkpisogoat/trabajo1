import java.util.Scanner;

public class SistemaBancario {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        double saldo = 1000.0; // Saldo inicial
        int opcion;

        System.out.println("--- BANCO CENTRAL ---");
        System.out.println("1. Depositar\n2. Retirar\n3. Consultar Saldo\n4. Salir");
        System.out.print("Elija una opción: ");
        opcion = sn.nextInt();

        switch (opcion) {
            case 1:
                System.out.print("Monto a depositar: ");
                double deposito = sn.nextDouble();
                if (deposito > 0) {
                    saldo += deposito;
                    System.out.println("Depósito exitoso. Nuevo saldo: $" + saldo);
                } else {
                    System.out.println("Error: Monto inválido.");
                }
                break;
            case 2:
                System.out.print("Monto a retirar: ");
                double retiro = sn.nextDouble();
                if (retiro <= 0) {
                    System.out.println("Error: Monto inválido.");
                } else if (retiro > saldo) {
                    System.out.println("Error: Saldo insuficiente. Tu saldo es: $" + saldo);
                } else {
                    saldo -= retiro;
                    System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
                }
                break;
            case 3:
                System.out.println("Su saldo actual es: $" + saldo);
                break;
            case 4:
                System.out.println("Gracias por usar nuestro sistema.");
                break;
            default:
                System.out.println("Opción no válida.");
        }
        sn.close();
    }
}