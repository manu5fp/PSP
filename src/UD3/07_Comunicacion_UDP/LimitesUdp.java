import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * Dos propiedades de UDP:
 * - los límites de cada mensaje se conservan;
 * - lo que no cabe en el búfer de recepción se descarta.
 */
public class LimitesUdp {

    public static void main(String[] args) throws IOException {

        InetAddress local = InetAddress.getLoopbackAddress();

        try (DatagramSocket receptor = new DatagramSocket(0, local);
             DatagramSocket emisor = new DatagramSocket()) {

            receptor.setSoTimeout(1000);
            SocketAddress destino = receptor.getLocalSocketAddress();

            // -------------------------------------------------
            // EMISOR: tres datagramas
            // -------------------------------------------------

            String[] mensajes = { "HOLA", "MUNDO", "DEMASIADO LARGO" };

            for (String mensaje : mensajes) {

                byte[] datos = mensaje.getBytes(StandardCharsets.UTF_8);
                DatagramPacket paquete = new DatagramPacket(datos, datos.length, destino);

                emisor.send(paquete);
            }

            // -------------------------------------------------
            // RECEPTOR: el último búfer solo tiene 5 bytes
            // -------------------------------------------------

            int[] capacidades = { 100, 100, 5 };

            for (int capacidad : capacidades) {

                DatagramPacket paquete = new DatagramPacket(new byte[capacidad], capacidad);
                receptor.receive(paquete);

                String texto = new String(paquete.getData(), 0, paquete.getLength(),
                        StandardCharsets.UTF_8);

                System.out.println("receive(): " + paquete.getLength() + " bytes -> " + texto);
            }
        }
    }
}
