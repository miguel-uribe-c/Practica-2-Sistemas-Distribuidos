package server;

// Interfaz que define las operaciones de la calculadora
public interface CalculadoraInt {
    double suma(double op1, double op2);
    double resta(double op1, double op2);
    double multiplicacion(double op1, double op2);
    double division(double op1, double op2) throws ArithmeticException;
}