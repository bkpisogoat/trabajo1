import java.util.Scanner;

public class ControlAcceso {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        System.out.print("Ingrese su rol (ADMIN, USER, GUEST): ");
        String rol = sn.next().toUpperCase();

        switch (rol) {
            case "ADMIN":
                System.out.println("Permisos: [Acceso Total] Puedes crear, modificar y eliminar datos.");
                break;
            case "USER":
                System.out.println("Permisos: [Acceso Parcial] Puedes editar tu propio perfil y ver contenidos.");
                break;
            case "GUEST":
                System.out.println("Permisos: [Solo Lectura] Únicamente puedes visualizar la información.");
                break;
            default:
                System.out.println("Rol no autorizado o desconocido.");
        }
        sn.close();
    }
}