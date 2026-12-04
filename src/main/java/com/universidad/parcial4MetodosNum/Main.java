package com.universidad.parcial4MetodosNum;

import metodos.*;
import modelo.Resultado;
import utilidades.EntradaDatos;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        boolean continuar = true;

        while (continuar) {
            System.out.println("METODOS RUNGE-KUTTA");
            System.out.println("\n1. Runge-Kutta orden 1 (Euler)");
            System.out.println("2. Runge-Kutta orden 2 (Heun)");
            System.out.println("3. Runge-Kutta orden 3");
            System.out.println("4. Runge-Kutta orden 4");

            int opcion = EntradaDatos.leerEntero(
                    "Seleccione un metodo: "
            );

            if (opcion >= 1 && opcion <= 4) {

                resolverEcuacion(opcion);

                String respuesta;

                do {

                    respuesta = EntradaDatos.leerTexto(
                            "\n¿Desea realizar otro calculo? (S/N): "
                    );

                    respuesta = respuesta.trim().toLowerCase();

                    if (!respuesta.equals("s") && !respuesta.equals("n")) {
                        System.out.println("Respuesta no valida. Escriba S o N.");
                    }

                } while (!respuesta.equals("s") && !respuesta.equals("n"));

                if (respuesta.equals("n")) {
                    continuar = false;
                    System.out.println("\nPrograma finalizado.");
                }

            } else {

                System.out.println("Opcion no valida. Seleccione un metodo del 1 al 4.");

            }
        }
    }

    public static void resolverEcuacion(int metodo) {

        System.out.println("\nINGRESO DE DATOS");

        String ecuacion = EntradaDatos.leerTexto(
                "\nIngrese la ecuacion diferencial (dy/dx = ): "
        );

        double x = EntradaDatos.leerDecimal("Valor inicial de x: ");
        double y = EntradaDatos.leerDecimal("Valor inicial de y: ");
        double h = EntradaDatos.leerDecimal("Tamano del paso (h): ");
        double xf = EntradaDatos.leerDecimal("Valor final de x: ");

        if (h <= 0 || xf <= x) {
            System.out.println("Error: h debe ser positivo y xf mayor que x inicial.");
            return;
        }

        ArrayList<Resultado> resultados = new ArrayList<>();

        switch (metodo) {

            case 1:
                resultados = RungeKutta1.calcular(ecuacion, x, y, h, xf);
                break;

            case 2:
                resultados = RungeKutta2.calcular(ecuacion, x, y, h, xf);
                break;

            case 3:
                resultados = RungeKutta3.calcular(ecuacion, x, y, h, xf);
                break;

            case 4:
                resultados = RungeKutta4.calcular(ecuacion, x, y, h, xf);
                break;
        }

        System.out.println("\nRESULTADOS");
        System.out.printf("%-15s %-15s %-15s%n",
                "Iteracion", "X", "Y");

        for (int i = 0; i < resultados.size(); i++) {

            Resultado resultado = resultados.get(i);

            System.out.printf("%-15d %-15.6f %-15.6f%n",
                    i,
                    resultado.getX(),
                    resultado.getY());
        }

    }

}
