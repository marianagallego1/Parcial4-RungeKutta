
package utilidades;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class EvaluadorFuncion {

    public static double evaluar(String ecuacion, double x, double y) {

        Expression expresion = new ExpressionBuilder(ecuacion)
                .variables("x", "y")
                .build();

        expresion.setVariable("x", x);
        expresion.setVariable("y", y);

        return expresion.evaluate();
    }
}
