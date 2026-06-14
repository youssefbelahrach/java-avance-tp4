import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class ClientHandler implements Runnable {

    private final Socket clientSocket;


    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {

        String threadName = Thread.currentThread().getName();
        System.out.println("Thread " + threadName + " traite le client");

        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
        ) {
            // Message de bienvenue affiché dans la fenêtre Telnet du client
            out.println("Bienvenue sur le serveur ! (Liste des Règles de réponse : hello, time, bye)");

            String message;

            // Lecture en boucle des messages envoyés par le client
            while ((message = in.readLine()) != null) {

                // Affichage du message reçu
                message = message.trim();
                System.out.println("Message reçu : " + message);

                if ("hello".equalsIgnoreCase(message)) {
                    out.println("Bonjour client !");
                } else if ("time".equalsIgnoreCase(message)) {
                    String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
                    out.println("Date et heure actuelles: " + now);
                } else if ("bye".equalsIgnoreCase(message)) {
                    out.println("Connexion fermée");
                    break; // Sortie de la boucle pour fermer ce client
                } else {
                    out.println("Message reçu: " + message);
                }
            }

        } catch (IOException e) {
            System.err.println("Erreur de communication avec le client : " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture du socket client : " + e.getMessage());
            }
        }
    }
}
