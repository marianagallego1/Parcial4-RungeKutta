
package metodos;

import modelo.Resultado;
import utilidades.EvaluadorFuncion;

import java.util.ArrayList;

public class RungeKutta4 {

    public static ArrayList<Resultado> calcular(
            String ecuacion,
            double x,
            double y,
            double h,
            double xf) {

        ArrayList<Resultado> resultados = new ArrayList<>();

        // Guardar los valores iniciales
        resultados.add(new Resultado(x, y));

        while (x < xf - 1e-12) {

            double paso = Math.min(h, xf - x);

            // Calcular k1
            double k1 = EvaluadorFuncion.evaluar(
                    ecuacion, x, y
            );

            // Calcular k2
            double k2 = EvaluadorFuncion.evaluar(
                    ecuacion,
                    x + paso / 2,
                    y + (paso / 2) * k1
            );

            // Calcular k3
            double k3 = EvaluadorFuncion.evaluar(
                    ecuacion,
                    x + paso / 2,
                    y + (paso / 2) * k2
            );

            // Calcular k4
            double k4 = EvaluadorFuncion.evaluar(
                    ecuacion,
                    x + paso,
                    y + paso * k3
            );

            // Aplicar Runge-Kutta de orden 4
            y = y + (paso / 6) * (k1 + 2*k2 + 2*k3 + k4);

            // Actualizar x
            x = x + paso;

            // Guardar el resultado
            resultados.add(new Resultado(x, y));
        }

        return resultados;
    }
}

