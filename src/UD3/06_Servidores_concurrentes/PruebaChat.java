import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Prueba del chat con tres clientes reales.
 * Cada uno envía un mensaje y todos deben recibir los tres en el mismo orden.
 */
public class PruebaChat {

    public static void main(String[] args) throws IOException, InterruptedException {

        final int CLIENTES = 3;

        Socket[] sockets = new Socket[CLIENTES];
        PrintWriter[] salidas = new PrintWriter[CLIENTES];
        BufferedReader[] entradas = new BufferedReader[CLIENTES];

        // -------------------------------------------------
        // 1. CONECTAMOS LOS TRES CLIENTES
        // -------------------------------------------------

        for (int i = 0; i < CLIENTES; i++) {

            sockets[i] = new Socket("localhost", ServidorChat.PUERTO);
            sockets[i].setSoTimeout(5000);

            salidas[i] = new PrintWriter(
                    sockets[i].getOutputStream(), true, StandardCharsets.UTF_8);

            entradas[i] = new BufferedReader(new InputStreamReader(
                    sockets[i].getInputStream(), StandardCharsets.UTF_8));
        }

        // Damos tiempo a que el servidor registre a los tres.
        Thread.sleep(300);

        // -------------------------------------------------
        // 2. CADA CLIENTE ENVÍA UN MENSAJE
        // -------------------------------------------------

        for (int i = 0; i < CLIENTES; i++) {
            salidas[i].println("mensaje " + i);
        }

        // -------------------------------------------------
        // 3. CADA CLIENTE LEE LOS TRES MENSAJES
        // -------------------------------------------------

        String[] recibidos = new String[CLIENTES];

        for (int i = 0; i < CLIENTES; i++) {

            String lista = "";

            for (int m = 0; m < CLIENTES; m++) {
                lista = lista + entradas[i].readLine() + " | ";
            }

            recibidos[i] = lista;
            System.out.println("Cliente " + i + " recibe 3 mensajes");
        }

        // -------------------------------------------------
        // 4. COMPROBAMOS QUE TODOS VEN EL MISMO ORDEN
        // -------------------------------------------------

        boolean mismoOrden = recibidos[0].equals(recibidos[1])
                && recibidos[1].equals(recibidos[2]);

        System.out.println("Todos ven el mismo orden: " + mismoOrden);

        for (Socket socket : sockets) {
            socket.close();
        }
    }
}
