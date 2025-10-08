package server;

import java.io.*;
import java.net.Socket;

public class CalculadoraMultiServerThread implements Runnable {
    private static CalculadoraObject co = new CalculadoraObject();
    private Socket clientSocket = null;
    private BufferedReader is = null;
    private PrintWriter os = null;

    public CalculadoraMultiServerThread(Socket socket) {
        this.clientSocket = socket;
        try {
            is = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            os = new PrintWriter(clientSocket.getOutputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        try {
            String operacion;
            while ((operacion = is.readLine()) != null) {
                // Lee los dos números que envía el cliente
                double op1 = Double.parseDouble(is.readLine());
                double op2 = Double.parseDouble(is.readLine());
                double resultado = 0;

                try {
                    switch (operacion.toUpperCase()) {
                        case "SUMA":
                            resultado = co.suma(op1, op2);
                            os.println(resultado);
                            break;
                        case "RESTA":
                            resultado = co.resta(op1, op2);
                            os.println(resultado);
                            break;
                        case "MULTIPLICACION":
                            resultado = co.multiplicacion(op1, op2);
                            os.println(resultado);
                            break;
                        case "DIVISION":
                            resultado = co.division(op1, op2);
                            os.println(resultado);
                            break;
                        default:
                            os.println("Error: Operacion no valida.");
                            break;
                    }
                } catch (ArithmeticException e) {
                    os.println(e.getMessage()); // Envía el mensaje de error de división por cero
                }
                os.flush(); // Asegura que la respuesta se envíe
            }
            os.close();
            is.close();
            clientSocket.close();
        } catch (IOException | NumberFormatException e) {
             System.err.println("Conexion con el cliente terminada.");
        }
    }
}