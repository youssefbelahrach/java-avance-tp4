import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class MultiThreadServer {

    private static final int PORT = 5000;
    private static final int POOL_SIZE = 5;

    public static void main(String[] args) {
        System.setProperty("java.net.preferIPv4Stack", "true");

        // Création du pool de threads fixe (5 threads maximum)
        ExecutorService pool = Executors.newFixedThreadPool(POOL_SIZE);

        // Ouverture du ServerSocket sur le port 5000
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("=================================================");
            System.out.println("Serveur démarré sur le port " + PORT);
            System.out.println("En attente de connexions clients...");
            System.out.println("=================================================");

            // Boucle infinie d'attente des connexions
            while (true) {
                Socket clientSocket = serverSocket.accept();

                // Affichage de l'adresse IP du client connecté
                System.out.println("Client connecté : "
                        + clientSocket.getInetAddress().getHostAddress());

                pool.execute(new ClientHandler(clientSocket));
            }

        } catch (IOException e) {
            System.err.println("Erreur du serveur : " + e.getMessage());
        } finally {
            pool.shutdown();
        }
    }
}
