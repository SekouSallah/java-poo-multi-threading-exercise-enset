package dev.sekousow.multithreads;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author Sékou Sallah Sow <sowsekou@hotmail.com>
 */
public class MultiThreadServer {

    private static final int PORT = 3000;

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(5);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Serveur démarré sur le port " + PORT);

            while (true) {

                Socket clientSocket = serverSocket.accept();

                System.out.println("Client connecté : " +
                        clientSocket.getInetAddress().getHostAddress());

                pool.execute(new ClientHandler(clientSocket));
            }

        } catch (IOException e) {
            System.out.println("Erreur serveur : " + e.getMessage());
        }
    }
}
