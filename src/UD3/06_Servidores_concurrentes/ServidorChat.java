import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

/**
 * Chat: cada línea recibida se reenvía a todos los conectados.
 *
 * Dato compartido: salidas, el conjunto con la salida de cada cliente.
 * Todos los accesos se hacen dentro de synchronized (salidas). Un envío
 * se hace completo bajo el monitor, de modo que dos mensajes no se mezclan
 * y todos los clientes ven el mismo orden.
 */
public class ServidorChat {

    public static final int PUERTO = 6005;

    private final Set<PrintWriter> salidas = new HashSet<>();

    // ---------------------------------------------------------
    // ENVIAR UN MENSAJE A TODOS
    // ---------------------------------------------------------

    private void difundir(String mensaje) {

        synchronized (salidas) {

            for (PrintWriter salida : salidas) {
                salida.println(mensaje);
            }
        }
    }

    // ---------------------------------------------------------
    // ATENDER A UN CLIENTE (se ejecuta en su propio hilo)
    // ---------------------------------------------------------

    private void atender(Socket socket, String nombre) {

        PrintWriter salida = null;

        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(
                    socket.getInputStream(), StandardCharsets.UTF_8));

            salida = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8);

            // 1. Registramos al cliente para que reciba los mensajes.
            synchronized (salidas) {
                salidas.add(salida);
            }

            // 2. Reenviamos a todos cada línea que escriba.
            String linea = entrada.readLine();

            while (linea != null) {

                difundir(nombre + ": " + linea);

                linea = entrada.readLine();
            }

        } catch (IOException e) {
            System.err.println(nombre + ": " + e.getMessage());

        } finally {

            // 3. Lo quitamos al irse. Si no, se seguiría escribiendo
            //    a un cliente que ya no está.
            if (salida != null) {
                synchronized (salidas) {
                    salidas.remove(salida);
                }
            }

            cerrar(socket);
        }
    }

    private void cerrar(Socket socket) {

        try {
            socket.close();

        } catch (IOException e) {
            System.err.println("No se pudo cerrar la conexión: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------
    // ACEPTAR CONEXIONES
    // ---------------------------------------------------------

    private void iniciar() throws IOException {

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            int numeroCliente = 0;

            while (true) {

                Socket socket = servidor.accept();
                numeroCliente++;

                String nombre = "usuario" + numeroCliente;

                // Cada cliente se atiende en un hilo propio.
                Thread hilo = new Thread(() -> {
                    atender(socket, nombre);
                }, nombre);

                hilo.start();
            }
        }
    }

    public static void main(String[] args) throws IOException {

        ServidorChat chat = new ServidorChat();
        chat.iniciar();
    }
}
