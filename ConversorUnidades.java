import java.util.Scanner;

public class ConversorUnidades {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        System.out.println("1. Metros a Kilómetros\n2. Kilómetros a Metros\n3. Celsius a Fahrenheit\n4. Fahrenheit a Celsius");
        System.out.print("Seleccione una conversión: ");
        int opcion = sn.nextInt();
        
        System.out.print("Ingrese el valor a convertir: ");
        double valor = sn.nextDouble();

        switch (opcion) {
            case 1:
                System.out.println(valor + " metros son " + (valor / 1000) + " km.");
                break;
            case 2:
                System.out.println(valor + " kilómetros son " + (valor * 1000) + " metros.");
                break;
            case 3:
                double f = (valor * 9 / 5) + 32;
                System.out.println(valor + " °C son " + f + " °F.");
                break;
            case 4:
                double c = (valor - 32) * 5 / 9;
                System.out.println(valor + " °F son " + c + " °C.");
                break;
            default:
                System.out.println("Opción inválida.");
        }
        sn.close();
    }
}