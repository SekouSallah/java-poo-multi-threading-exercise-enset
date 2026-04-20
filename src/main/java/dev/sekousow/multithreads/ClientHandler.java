package dev.sekousow.multithreads;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.time.LocalDateTime;

/**
 * @author Sékou Sallah Sow <sowsekou@hotmail.com>
 */
public class ClientHandler implements Runnable {

    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        String threadName = Thread.currentThread().getName();

        try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {

            String message;

            while ((message = in.readLine()) != null) {

                System.out.println(threadName + " traite le client");
                System.out.println("Message reçu : " + message);

                switch (message.toLowerCase()) {

                    case "hello":
                        out.println("Bonjour client !");
                        break;

                    case "time":
                        out.println("Date/heure : " + LocalDateTime.now());
                        break;

                    case "bye":
                        out.println("Connexion fermée");
                        socket.close();
                        return;

                    default:
                        out.println("Message reçu : " + message);
                        break;
                }
            }

        } catch (IOException e) {
            System.out.println("Erreur client : " + e.getMessage());
        } finally {
            try {
                if (!socket.isClosed()) {
                    socket.close();
                }
            } catch (IOException ignored) {
            }
        }
    }
}
