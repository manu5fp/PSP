import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Cliente genérico para probar servidores de texto.
 *
 * Uso: java ClientePrueba puerto línea1 línea2 ...
 * Envía cada línea y muestra la respuesta que recibe.
 */
public class ClientePrueba {

    public static void main(String[] args) throws IOException {

        // El primer argumento es el puerto; el resto, las líneas que se envían.
        int puerto = Integer.parseInt(args[0]);

        try (Socket socket = new Socket("localhost", puerto)) {

            // Si una respuesta no llega en 5 segundos, readLine() lanza
            // SocketTimeoutException: el fallo se ve en lugar de quedarse colgado.
            socket.setSoTimeout(5000);

            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true, StandardCharsets.UTF_8);

            BufferedReader entrada = new BufferedReader(new InputStreamReader(
                    socket.getInputStream(), StandardCharsets.UTF_8));

            for (int i = 1; i < args.length; i++) {

                String peticion = args[i];
                salida.println(peticion);

                String respuesta = entrada.readLine();
                System.out.println(peticion + " -> " + respuesta);
            }
        }
    }
}
