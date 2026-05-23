import java.util.Scanner;

public class CalculadoraAvanzada {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        System.out.println("1. Sumar\n2. Restar\n3. Multiplicar\n4. Dividir\n5. Potencia");
        System.out.print("Operación: ");
        int op = sn.nextInt();

        System.out.print("Número 1: ");
        double n1 = sn.nextDouble();
        System.out.print("Número 2: ");
        double n2 = sn.nextDouble();

        switch (op) {
            case 1: System.out.println("Resultado: " + (n1 + n2)); break;
            case 2: System.out.println("Resultado: " + (n1 - n2)); break;
            case 3: System.out.println("Resultado: " + (n1 * n2)); break;
            case 4: 
                if (n2 == 0) {
                    System.out.println("Error: No se puede dividir por cero.");
                } else {
                    System.out.println("Resultado: " + (n1 / n2));
                }
                break;
            case 5: System.out.println("Resultado: " + Math.pow(n1, n2)); break;
            default: System.out.println("Entrada inválida.");
        }
        sn.close();
    }
}