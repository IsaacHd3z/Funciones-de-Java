import java.util.Scanner;

public class ManipulacionTexto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa un texto largo:");
        String texto = scanner.nextLine().toLowerCase();

        String palabraBuscada = "ingeniería";
        int contador = 0;
        int indice = 0;

        while ((indice = texto.indexOf(palabraBuscada, indice)) != -1) {
            contador++;
            indice += palabraBuscada.length();
        }

        System.out.println("La palabra \"ingeniería\" aparece " + contador + " veces.");
        scanner.close();
    }
}