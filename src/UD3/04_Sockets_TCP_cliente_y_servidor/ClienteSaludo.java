import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Cliente mínimo: conecta, envía una línea y muestra la respuesta.
 */
public class ClienteSaludo {

    public static void main(String[] args) throws IOException {

        // 1. Conectamos con el servidor. Si nadie escucha, salta ConnectException.
        try (Socket socket = new Socket("localhost", ServidorSaludo.PUERTO)) {

            // 2. Preparamos los flujos.
            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true, StandardCharsets.UTF_8);

            BufferedReader entrada = new BufferedReader(new InputStreamReader(
                    socket.getInputStream(), StandardCharsets.UTF_8));

            // 3. Enviamos una línea y esperamos la respuesta.
            salida.println("Buenos días, soy un cliente");

            String respuesta = entrada.readLine();
            System.out.println("Respuesta: " + respuesta);
        }
    }
}
