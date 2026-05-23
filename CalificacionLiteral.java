import java.util.Scanner;

public class CalificacionLiteral {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        System.out.print("Ingrese la letra de calificación (A-F): ");
        char letra = sn.next().toUpperCase().charAt(0); 

        switch (letra) {
            case 'A': System.out.println("Excelente"); break;
            case 'B': System.out.println("Bueno"); break;
            case 'C': System.out.println("Regular"); break;
            case 'D': System.out.println("Deficiente"); break;
            case 'F': System.out.println("Reprobado"); break;
            default: System.out.println("Letra de calificación inválida.");
        }
        sn.close();
    }
}