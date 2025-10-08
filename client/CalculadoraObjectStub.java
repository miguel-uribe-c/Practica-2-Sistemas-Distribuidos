package client;

import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;

public class CalculadoraObjectStub {
    private Socket socket;
    private PrintWriter os;
    private BufferedReader is;

    public void setHostAndPort(String host, int port) throws UnknownHostException, IOException {
        socket = new Socket(host, port);
        os = new PrintWriter(socket.getOutputStream());
        is = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    public double suma(double op1, double op2) throws IOException, NumberFormatException {
        os.println("SUMA");
        os.println(op1);
        os.println(op2);
        os.flush();
        String response = is.readLine();
        if (response.startsWith("Error:")) throw new ArithmeticException(response);
        return Double.parseDouble(response);
    }

    public double resta(double op1, double op2) throws IOException, NumberFormatException {
        os.println("RESTA");
        os.println(op1);
        os.println(op2);
        os.flush();
        String response = is.readLine();
        if (response.startsWith("Error:")) throw new ArithmeticException(response);
        return Double.parseDouble(response);
    }

    public double multiplicacion(double op1, double op2) throws IOException, NumberFormatException {
        os.println("MULTIPLICACION");
        os.println(op1);
        os.println(op2);
        os.flush();
        String response = is.readLine();
        if (response.startsWith("Error:")) throw new ArithmeticException(response);
        return Double.parseDouble(response);
    }
    
    public double division(double op1, double op2) throws IOException, NumberFormatException {
        os.println("DIVISION");
        os.println(op1);
        os.println(op2);
        os.flush();
        String response = is.readLine(); // Lee la respuesta del servidor
        if (response.startsWith("Error:")) {
            throw new ArithmeticException(response);
        }
        return Double.parseDouble(response);
    }

    public void close() throws IOException {
        socket.close();
    }
}