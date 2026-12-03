import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Limita los hilos con un pool. Si los 4 hilos están ocupados,
 * los clientes nuevos esperan en la cola del pool.
 */
public class ServidorEcoPool {

    public static final int PUERTO = 6004;

    public static void main(String[] args) throws IOException {

        // Como máximo, 4 clientes atendidos a la vez.
        ExecutorService pool = Executors.newFixedThreadPool(4);

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            while (true) {

                Socket cliente = servidor.accept();

                // El pool ejecutará la tarea en cuanto tenga un hilo libre.
                AtencionEco tarea = new AtencionEco(cliente);
                pool.execute(tarea);
            }

        } finally {
            // Sin shutdown(), los hilos del pool mantendrían viva la JVM.
            pool.shutdown();
        }
    }
}
