import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * TCP entrega un flujo de bytes, no mensajes:
 * dos write() pueden llegar juntos en un solo read().
 */
public class FlujoSinMensajes {

    public static void main(String[] args) throws IOException, InterruptedException {

        // Puerto 0: el sistema elige un puerto libre.
        try (ServerSocket servidor = new ServerSocket(0)) {

            int puerto = servidor.getLocalPort();

            // El emisor y el receptor están en el mismo programa para simplificar.
            try (Socket emisor = new Socket("localhost", puerto);
                 Socket receptor = servidor.accept()) {

                // -------------------------------------------------
                // EMISOR: dos escrituras separadas
                // -------------------------------------------------
                OutputStream salida = emisor.getOutputStream();

                byte[] primerMensaje = "HOLA".getBytes(StandardCharsets.UTF_8);
                byte[] segundoMensaje = "MUNDO".getBytes(StandardCharsets.UTF_8);

                salida.write(primerMensaje);
                salida.write(segundoMensaje);

                // Damos tiempo a que los dos lleguen al receptor.
                Thread.sleep(300);

                // -------------------------------------------------
                // RECEPTOR: una sola lectura
                // -------------------------------------------------
                InputStream entrada = receptor.getInputStream();

                byte[] bufer = new byte[1024];
                int leidos = entrada.read(bufer);

                String texto = new String(bufer, 0, leidos, StandardCharsets.UTF_8);
                System.out.println("Primer read(): " + leidos + " bytes -> " + texto);
            }
        }
    }
}
