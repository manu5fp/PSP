import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Servidor secuencial del protocolo de la calculadora.
 */
public class ServidorCalculadora {

    public static final int PUERTO = 6002;

    public static void main(String[] args) throws IOException {

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            while (true) {

                try (Socket cliente = servidor.accept()) {

                    BufferedReader entrada = new BufferedReader(new InputStreamReader(
                            cliente.getInputStream(), StandardCharsets.UTF_8));

                    PrintWriter salida = new PrintWriter(
                            cliente.getOutputStream(), true, StandardCharsets.UTF_8);

                    String peticion = entrada.readLine();

                    // Atendemos peticiones hasta que el cliente cierra la conexión.
                    while (peticion != null) {

                        // La lógica del protocolo está separada en su propia clase.
                        String respuesta = ProtocoloCalculadora.responder(peticion);
                        salida.println(respuesta);

                        peticion = entrada.readLine();
                    }

                } catch (IOException e) {
                    System.err.println("Error con un cliente: " + e.getMessage());
                }
            }
        }
    }
}
