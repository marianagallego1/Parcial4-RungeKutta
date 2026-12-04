
package metodos;

import modelo.Resultado;
import utilidades.EvaluadorFuncion;

import java.util.ArrayList;

public class RungeKutta1 {

    public static ArrayList<Resultado> calcular(
            String ecuacion,
            double x,
            double y,
            double h,
            double xf) {

        ArrayList<Resultado> resultados = new ArrayList<>();

        // Guardar los valores iniciales
        resultados.add(new Resultado(x, y));

        // Repetir los cálculos hasta llegar al valor final
        while (x < xf - 1e-12) {

            double paso = Math.min(h, xf - x);

            // Evaluar la ecuación diferencial
            double f = EvaluadorFuncion.evaluar(ecuacion, x, y);

            // Aplicar el método de Euler
            y = y + paso * f;

            // Actualizar el valor de x
            x = x + paso;

            // Guardar el resultado de esta iteración
            resultados.add(new Resultado(x, y));
        }

        return resultados;
    }
}
