import java.time.LocalDate;
import java.util.Scanner;

public class ConversionFechas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa una fecha (YYYY-MM-DD): ");
        String entrada = scanner.nextLine();

        LocalDate fecha = LocalDate.parse(entrada);
        LocalDate unaSemanaDespues = fecha.plusWeeks(1);
        LocalDate unMesAntes = fecha.minusMonths(1);

        System.out.println("Una semana después: " + unaSemanaDespues);
        System.out.println("Un mes antes: " + unMesAntes);
        scanner.close();
    }
}