

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * Traduce nombres de host a direcciones IP con InetAddress.
 */
public class ConsultaHost {

    public static void main(String[] args) {

        // Nombres que vamos a consultar. El último no existe.
        String[] nombres = { "localhost", "127.0.0.1", "host.invalid" };

        for (String nombre : nombres) {

            try {
                // getByName() consulta el DNS si hace falta.
                InetAddress direccion = InetAddress.getByName(nombre);

                String ip = direccion.getHostAddress();
                boolean esBucleLocal = direccion.isLoopbackAddress();

                System.out.println(nombre + " -> " + ip
                        + " (bucle local: " + esBucleLocal + ")");

            } catch (UnknownHostException e) {

                // El nombre no se ha podido traducir a una dirección IP.
                System.out.println(nombre + " -> no se puede resolver");
            }
        }
    }
}
