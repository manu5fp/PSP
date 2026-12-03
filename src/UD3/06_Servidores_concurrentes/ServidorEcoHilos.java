import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Un hilo por cliente. El hilo principal solo acepta conexiones.
 */
public class ServidorEcoHilos {

    public static final int PUERTO = 6003;

    public static void main(String[] args) throws IOException {

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            int numeroCliente = 0;

            while (true) {

                // 1. Esperamos a que se conecte un cliente.
                Socket cliente = servidor.accept();
                numeroCliente++;

                // 2. Creamos un hilo que lo atenderá.
                AtencionEco tarea = new AtencionEco(cliente);
                Thread hilo = new Thread(tarea, "cliente-" + numeroCliente);

                // 3. Lo iniciamos y volvemos enseguida a accept().
                hilo.start();
            }
        }
    }
}
