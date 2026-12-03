import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

/**
 * Eco UDP. No hay accept() ni conexión:
 * la dirección a la que responder viene dentro de cada datagrama.
 */
public class ServidorUdp {

    public static final int PUERTO = 6006;

    public static void main(String[] args) throws IOException {

        // Se crea una sola vez, fuera del bucle.
        try (DatagramSocket socket = new DatagramSocket(PUERTO)) {

            byte[] bufer = new byte[1024];

            while (true) {

                // 1. Esperamos un datagrama. receive() bloquea hasta que llega.
                DatagramPacket recibido = new DatagramPacket(bufer, bufer.length);
                socket.receive(recibido);

                // 2. Solo son válidos los getLength() primeros bytes del búfer.
                String texto = new String(recibido.getData(), 0, recibido.getLength(),
                        StandardCharsets.UTF_8);

                // 3. Averiguamos quién lo ha enviado.
                InetAddress direccionCliente = recibido.getAddress();
                int puertoCliente = recibido.getPort();

                // 4. Respondemos a esa dirección y a ese puerto.
                byte[] datos = ("Eco: " + texto).getBytes(StandardCharsets.UTF_8);

                DatagramPacket respuesta = new DatagramPacket(datos, datos.length,
                        direccionCliente, puertoCliente);

                socket.send(respuesta);
            }
        }
    }
}
