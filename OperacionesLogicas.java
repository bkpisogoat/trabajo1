import java.util.Scanner;

public class OperacionesLogicas {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        System.out.print("Ingrese operador lógico (AND, OR, XOR): ");
        String op = sn.next().toUpperCase();
        
        System.out.print("Primer valor booleano (true/false): ");
        boolean a = sn.nextBoolean();
        System.out.print("Segundo valor booleano (true/false): ");
        boolean b = sn.nextBoolean();

        switch (op) {
            case "AND":
                System.out.println("Resultado (A AND B): " + (a && b));
                break;
            case "OR":
                System.out.println("Resultado (A OR B): " + (a || b));
                break;
            case "XOR":
                System.out.println("Resultado (A XOR B): " + (a ^ b));
                break;
            default:
                System.out.println("Operador no reconocido.");
        }
        sn.close();
    }
}