import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.BindException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/**
 * Provoca de verdad los errores habituales de red y muestra cómo se detectan.
 */
public class ErroresRed {

    public static void main(String[] args) throws IOException {

        // =====================================================
        // 1. PUERTO OCUPADO
        // =====================================================

        try (ServerSocket primero = new ServerSocket(0)) {

            int puertoOcupado = primero.getLocalPort();

            // Intentamos enlazar otro servidor al mismo puerto.
            try (ServerSocket segundo = new ServerSocket(puertoOcupado)) {
                System.out.println("No debería llegar aquí");

            } catch (BindException e) {
                System.out.println("Puerto ocupado: BindException");
            }
        }

        // =====================================================
        // 2. NADIE ESCUCHA EN ESE PUERTO
        // =====================================================

        // Pedimos un puerto libre y cerramos el servidor antes de conectar.
        int puertoLibre;
        try (ServerSocket temporal = new ServerSocket(0)) {
            puertoLibre = temporal.getLocalPort();
        }

        try (Socket socket = new Socket("localhost", puertoLibre)) {
            System.out.println("No debería llegar aquí");

        } catch (ConnectException e) {
            System.out.println("Sin servidor: ConnectException");
        }

        // =====================================================
        // 3. NOMBRE DE HOST INEXISTENTE
        // =====================================================

        // El dominio .invalid está reservado y nunca se resuelve.
        try (Socket socket = new Socket("host.invalid", 80)) {
            System.out.println("No debería llegar aquí");

        } catch (UnknownHostException e) {
            System.out.println("Host desconocido: UnknownHostException");
        }

        // =====================================================
        // 4 Y 5. LECTURAS SIN DATOS Y CIERRE DEL OTRO EXTREMO
        // =====================================================

        try (ServerSocket servidor = new ServerSocket(0);
             Socket cliente = new Socket()) {

            // Conectar con plazo: como mucho, 2 segundos.
            InetSocketAddress direccion = new InetSocketAddress("localhost", servidor.getLocalPort());
            cliente.connect(direccion, 2000);

            try (Socket atendido = servidor.accept()) {

                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(cliente.getInputStream()));

                // 4. Nadie envía nada: sin plazo, readLine() se bloquearía para siempre.
                cliente.setSoTimeout(300);

                try {
                    entrada.readLine();

                } catch (SocketTimeoutException e) {
                    System.out.println("Sin datos a tiempo: SocketTimeoutException");
                }

                // 5. El otro extremo cierra: readLine() devuelve null, sin excepción.
                atendido.close();

                String linea = entrada.readLine();
                System.out.println("Cierre del otro extremo: readLine() = " + linea);
            }
        }

        // =====================================================
        // 6. ACCEPT() CON PLAZO
        // =====================================================

        try (ServerSocket servidor = new ServerSocket(0)) {

            servidor.setSoTimeout(200);

            try {
                servidor.accept();

            } catch (SocketTimeoutException e) {
                System.out.println("Nadie conecta a tiempo: SocketTimeoutException");
            }
        }
    }
}
