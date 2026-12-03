/**
 * Protocolo de texto: una petición por línea, en UTF-8.
 *
 * Petición:  OPERACION a b, con OPERACION = SUMA, RESTA, MULT o DIV y a, b enteros.
 * Respuesta: "OK resultado" o "ERR motivo".
 */
public final class ProtocoloCalculadora {

    // Solo tiene métodos estáticos: no se crean objetos de esta clase.
    private ProtocoloCalculadora() {
    }

    public static String responder(String peticion) {

        // 1. Separamos la petición en palabras.
        //    "\\s+" significa «uno o más espacios».
        String[] partes = peticion.trim().split("\\s+");

        if (partes.length != 3) {
            return "ERR formato: OPERACION a b";
        }

        String operacion = partes[0].toUpperCase();

        // 2. Convertimos los operandos a número.
        //    Usamos long para que MULT no se desborde con enteros grandes.
        long a;
        long b;

        try {
            a = Integer.parseInt(partes[1]);
            b = Integer.parseInt(partes[2]);

        } catch (NumberFormatException e) {
            return "ERR los operandos deben ser enteros";
        }

        // 3. Calculamos la respuesta según la operación.
        if (operacion.equals("SUMA")) {
            return "OK " + (a + b);

        } else if (operacion.equals("RESTA")) {
            return "OK " + (a - b);

        } else if (operacion.equals("MULT")) {
            return "OK " + (a * b);

        } else if (operacion.equals("DIV")) {

            if (b == 0) {
                return "ERR división por cero";
            }
            return "OK " + (a / b);

        } else {
            return "ERR operación desconocida";
        }
    }
}
