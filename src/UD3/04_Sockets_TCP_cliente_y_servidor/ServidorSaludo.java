import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Servidor mínimo: atiende a un cliente, responde una vez y termina.
 */
public class ServidorSaludo {

    public static final int PUERTO = 6000;

    public static void main(String[] args) throws IOException {

        // 1. Enlazamos el puerto y nos ponemos a escuchar.
        //    try con recursos cierra el ServerSocket al terminar.
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            System.out.println("Esperando en el puerto " + PUERTO);

            // 2. accept() bloquea hasta que un cliente se conecta.
            //    Devuelve un socket nuevo para hablar con ese cliente.
            try (Socket cliente = servidor.accept()) {

                // 3. Preparamos los flujos de entrada y salida.
                //    Al cerrar el socket se cierran también sus flujos.
                BufferedReader entrada = new BufferedReader(new InputStreamReader(
                        cliente.getInputStream(), StandardCharsets.UTF_8));

                // true: autoflush. Cada println() se envía en el acto.
                PrintWriter salida = new PrintWriter(
                        cliente.getOutputStream(), true, StandardCharsets.UTF_8);

                // 4. Leemos una línea completa (hasta el salto de línea).
                String mensaje = entrada.readLine();
                System.out.println("Recibido: " + mensaje);

                // 5. Respondemos.
                salida.println("Hola, has dicho: " + mensaje);
            }
        }
    }
}
