import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Tarea que atiende a un cliente: le devuelve cada línea que envía.
 *
 * Solo usa objetos propios (su socket y sus flujos), así que no
 * necesita sincronización aunque haya muchas tareas a la vez.
 */
public class AtencionEco implements Runnable {

    private final Socket socket;

    public AtencionEco(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(
                    socket.getInputStream(), StandardCharsets.UTF_8));

            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true, StandardCharsets.UTF_8);

            String linea = entrada.readLine();

            while (linea != null) {

                salida.println("Eco: " + linea);

                linea = entrada.readLine();
            }

        } catch (IOException e) {
            System.err.println("Error con un cliente: " + e.getMessage());

        } finally {
            // Cerramos la conexión siempre, también si ha habido un error.
            cerrar();
        }
    }

    private void cerrar() {

        try {
            socket.close();

        } catch (IOException e) {
            System.err.println("No se pudo cerrar la conexión: " + e.getMessage());
        }
    }
}
