import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Eco de varias líneas. Atiende a los clientes de uno en uno, sin terminar nunca.
 */
public class ServidorEcoSecuencial {

    public static final int PUERTO = 6001;

    public static void main(String[] args) throws IOException {

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            // El servidor no termina: atiende a un cliente detrás de otro.
            while (true) {

                try (Socket cliente = servidor.accept()) {

                    BufferedReader entrada = new BufferedReader(new InputStreamReader(
                            cliente.getInputStream(), StandardCharsets.UTF_8));

                    PrintWriter salida = new PrintWriter(
                            cliente.getOutputStream(), true, StandardCharsets.UTF_8);

                    String linea = entrada.readLine();

                    // null: el cliente ha cerrado la conexión.
                    // Así también se cubre al cliente que se va sin enviar FIN.
                    while (linea != null && !linea.equals("FIN")) {

                        salida.println("Eco: " + linea);

                        linea = entrada.readLine();
                    }

                } catch (IOException e) {

                    // Un fallo con un cliente no debe tumbar el servidor.
                    System.err.println("Error con un cliente: " + e.getMessage());
                }
            }
        }
    }
}
