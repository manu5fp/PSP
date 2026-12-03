import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;

/**
 * Envía un datagrama y espera la respuesta con un plazo.
 * UDP no avisa si algo se pierde: si no hay respuesta, se reintenta.
 */
public class ClienteUdp {

    private static final int INTENTOS = 3;

    public static void main(String[] args) throws IOException {

        // Puerto del servidor: el indicado como argumento o el del ServidorUdp.
        int puerto = ServidorUdp.PUERTO;
        if (args.length > 0) {
            puerto = Integer.parseInt(args[0]);
        }

        byte[] datos = "hola UDP".getBytes(StandardCharsets.UTF_8);
        InetAddress servidor = InetAddress.getLoopbackAddress();

        // Sin indicar puerto: el sistema elige uno libre para el cliente.
        try (DatagramSocket socket = new DatagramSocket()) {

            // receive() esperará como mucho medio segundo.
            socket.setSoTimeout(500);

            DatagramPacket envio = new DatagramPacket(datos, datos.length, servidor, puerto);

            for (int intento = 1; intento <= INTENTOS; intento++) {

                socket.send(envio);

                try {
                    byte[] bufer = new byte[1024];
                    DatagramPacket respuesta = new DatagramPacket(bufer, bufer.length);

                    socket.receive(respuesta);

                    String texto = new String(respuesta.getData(), 0, respuesta.getLength(),
                            StandardCharsets.UTF_8);

                    System.out.println("Intento " + intento + ": " + texto);

                    // Ya tenemos respuesta: no hace falta reintentar.
                    return;

                } catch (SocketTimeoutException e) {
                    System.out.println("Intento " + intento + ": sin respuesta");
                }
            }

            System.out.println("El servidor no responde o los datagramas se pierden");
        }
    }
}
