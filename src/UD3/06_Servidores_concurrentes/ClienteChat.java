import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Cliente del chat. Hace dos tareas a la vez:
 *
 * - Un hilo receptor muestra los mensajes que llegan del servidor.
 * - El hilo principal envía lo que se teclea, hasta escribir /salir.
 */
public class ClienteChat {

    // ---------------------------------------------------------
    // TAREA DEL HILO RECEPTOR
    // ---------------------------------------------------------

    static class ReceptorMensajes implements Runnable {

        private final Socket socket;

        public ReceptorMensajes(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {

            try {
                BufferedReader entrada = new BufferedReader(new InputStreamReader(
                        socket.getInputStream(), StandardCharsets.UTF_8));

                String linea = entrada.readLine();

                while (linea != null) {

                    System.out.println(linea);

                    linea = entrada.readLine();
                }

            } catch (IOException e) {
                // Al cerrar el socket desde main, readLine() lanza una excepción.
                System.out.println("Conexión cerrada");
            }
        }
    }

    // ---------------------------------------------------------
    // HILO PRINCIPAL: ENVÍA LO QUE SE TECLEA
    // ---------------------------------------------------------

    public static void main(String[] args) throws IOException {

        try (Socket socket = new Socket("localhost", ServidorChat.PUERTO)) {

            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true, StandardCharsets.UTF_8);

            BufferedReader teclado = new BufferedReader(
                    new InputStreamReader(System.in, StandardCharsets.UTF_8));

            // El receptor es un demonio: no impide que el programa termine.
            Thread receptor = new Thread(new ReceptorMensajes(socket));
            receptor.setDaemon(true);
            receptor.start();

            String texto = teclado.readLine();

            // null: se ha cerrado la entrada estándar (Ctrl+D).
            while (texto != null && !texto.equals("/salir")) {

                salida.println(texto);

                texto = teclado.readLine();
            }
        }
    }
}
