import java.util.Scanner;

public class RestauranteAnidado {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        System.out.println("1. Desayuno\n2. Almuerzo\n3. Cena");
        System.out.print("Seleccione menú general: ");
        int menuGral = sn.nextInt();
        int subMenu;

        switch (menuGral) {
            case 1: // Desayuno
                System.out.println("--- SUBMENÚ DESAYUNOS ---");
                System.out.println("1. Panqueques\n2. Huevos Revueltos");
                subMenu = sn.nextInt();
                switch (subMenu) {
                    case 1: System.out.println("Panqueques - Precio: $5.50"); break;
                    case 2: System.out.println("Huevos Revueltos - Precio: $4.00"); break;
                    default: System.out.println("Opción no disponible.");
                }
                break;
            case 2: // Almuerzo
                System.out.println("--- SUBMENÚ ALMUERZOS ---");
                System.out.println("1. Arroz con Pollo\n2. Lomo Saltado");
                subMenu = sn.nextInt();
                switch (subMenu) {
                    case 1: System.out.println("Arroz con Pollo - Precio: $10.00"); break;
                    case 2: System.out.println("Lomo Saltado - Precio: $12.50"); break;
                    default: System.out.println("Opción no disponible.");
                }
                break;
            case 3: // Cena
                System.out.println("--- SUBMENÚ CENAS ---");
                System.out.println("1. Sopa de Verduras\n2. Tacos de Carne");
                subMenu = sn.nextInt();
                switch (subMenu) {
                    case 1: System.out.println("Sopa de Verduras - Precio: $7.00"); break;
                    case 2: System.out.println("Tacos de Carne - Precio: $8.50"); break;
                    default: System.out.println("Opción no disponible.");
                }
                break;
            default:
                System.out.println("Menú inexistente.");
        }
        sn.close();
    }
}