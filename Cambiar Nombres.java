import java.util.Scanner;

public class ConvertirNombres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Ingresa el nombre completo (o escribe \"salir\" para terminar): ");
            String nombre = scanner.nextLine();

            if (nombre.equalsIgnoreCase("salir")) {
                break;
            }

            System.out.println("En mayúsculas: " + nombre.toUpperCase());
        }

        scanner.close();
    }
}