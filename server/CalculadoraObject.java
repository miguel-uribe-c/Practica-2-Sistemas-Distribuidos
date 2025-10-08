package server;

// Implementa la lógica de las operaciones
public class CalculadoraObject implements CalculadoraInt {

    @Override
    public double suma(double op1, double op2) {
        return op1 + op2;
    }

    @Override
    public double resta(double op1, double op2) {
        return op1 - op2;
    }

    @Override
    public double multiplicacion(double op1, double op2) {
        return op1 * op2;
    }

    @Override
    public double division(double op1, double op2) throws ArithmeticException {
        if (op2 == 0) {
            throw new ArithmeticException("Error: Division por cero.");
        }
        return op1 / op2;
    }
}