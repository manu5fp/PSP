import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Delimita los mensajes con un prefijo de longitud.
 * Así el contenido puede incluir saltos de línea.
 */
public class MensajesConLongitud {

    // Tamaño máximo que aceptamos: no confiamos en lo que llega por la red.
    private static final int MAXIMO = 1024 * 1024;

    /**
     * Envía primero la longitud (un int de 4 bytes) y después los bytes del texto.
     */
    static void enviar(DataOutputStream salida, String texto) throws IOException {

        byte[] datos = texto.getBytes(StandardCharsets.UTF_8);

        salida.writeInt(datos.length);
        salida.write(datos);
        salida.flush();
    }

    /**
     * Lee la longitud y después exactamente esa cantidad de bytes.
     */
    static String recibir(DataInputStream entrada) throws IOException {

        int longitud = entrada.readInt();

        // Comprobamos el valor antes de reservar memoria.
        if (longitud < 0 || longitud > MAXIMO) {
            throw new IOException("Longitud no válida: " + longitud);
        }

        byte[] datos = new byte[longitud];

        // readFully() repite read() hasta completar el mensaje.
        entrada.readFully(datos);

        return new String(datos, StandardCharsets.UTF_8);
    }

    public static void main(String[] args) throws IOException {

        try (ServerSocket servidor = new ServerSocket(0)) {

            int puerto = servidor.getLocalPort();

            try (Socket emisor = new Socket("localhost", puerto);
                 Socket receptor = servidor.accept()) {

                DataOutputStream salida = new DataOutputStream(emisor.getOutputStream());
                DataInputStream entrada = new DataInputStream(receptor.getInputStream());

                enviar(salida, "HOLA");
                enviar(salida, "línea uno\nlínea dos");

                System.out.println("Mensaje 1: " + recibir(entrada));
                System.out.println("Mensaje 2: " + recibir(entrada));
            }
        }
    }
}
