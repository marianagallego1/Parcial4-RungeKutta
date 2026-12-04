package utilidades;

import java.util.Scanner;

public class EntradaDatos {

    private static Scanner teclado = new Scanner(System.in);

    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine();
    }

    public static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        return Integer.parseInt(teclado.nextLine());
    }

    public static double leerDecimal(String mensaje) {
        System.out.print(mensaje);

        String valor = teclado.nextLine().replace(',', '.');

        return Double.parseDouble(valor);
    }

}
