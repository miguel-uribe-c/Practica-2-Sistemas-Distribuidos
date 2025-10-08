package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class CalculadoraMultiServer {
    private static ServerSocket serverSocket = null;

    public static void main(String[] args) throws IOException {
        try {
            serverSocket = new ServerSocket(8888); // Usamos un puerto diferente
            System.out.println("Servidor de Calculadora iniciado en el puerto: 8888");
        } catch (IOException e) {
            System.out.println("No se pudo escuchar en el puerto: 8888, " + e.toString());
            System.exit(1);
        }

        boolean listening = true;
        while (listening) {
            Socket clientSocket = serverSocket.accept();
            // Crea un hilo para cada cliente que se conecta
            Runnable cliente = new CalculadoraMultiServerThread(clientSocket);
            Thread hilo = new Thread(cliente);
            hilo.start();
        }
        serverSocket.close();
    }
}