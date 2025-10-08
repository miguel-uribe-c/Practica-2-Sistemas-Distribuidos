package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CalculadoraClient {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Uso: java client.CalculadoraClient <host> <puerto>");
            return;
        }

        String host = args[0];
        int port = Integer.parseInt(args[1]);

        CalculadoraObjectStub stub = new CalculadoraObjectStub();
        try {
            stub.setHostAndPort(host, port);
            System.out.println("Conectado al servidor de calculadora en " + host + ":" + port);
            
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String line;

            while (true) {
                System.out.println("\nElija una operacion:");
                System.out.println("1. Suma");
                System.out.println("2. Resta");
                System.out.println("3. Multiplicacion");
                System.out.println("4. Division");
                System.out.println("5. Salir");
                System.out.print("Opcion: ");

                line = reader.readLine();
                if ("5".equals(line) || line == null) {
                    break;
                }

                System.out.print("Ingrese el primer numero: ");
                double op1 = Double.parseDouble(reader.readLine());
                System.out.print("Ingrese el segundo numero: ");
                double op2 = Double.parseDouble(reader.readLine());
                
                double resultado = 0;

                try {
                    switch (line) {
                        case "1":
                            resultado = stub.suma(op1, op2);
                            System.out.println("Resultado: " + resultado);
                            break;
                        case "2":
                            resultado = stub.resta(op1, op2);
                            System.out.println("Resultado: " + resultado);
                            break;
                        case "3":
                            resultado = stub.multiplicacion(op1, op2);
                            System.out.println("Resultado: " + resultado);
                            break;
                        case "4":
                            resultado = stub.division(op1, op2);
                            System.out.println("Resultado: " + resultado);
                            break;
                        default:
                            System.out.println("Opcion no valida.");
                            break;
                    }
                } catch (ArithmeticException e) {
                     System.out.println("Error del servidor: " + e.getMessage());
                }
            }
            stub.close();
            System.out.println("Conexion cerrada.");

        } catch (IOException | NumberFormatException e) {
            System.err.println("Error de comunicacion: " + e.getMessage());
        }
    }
}