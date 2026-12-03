# 5. Protocolos de aplicación

```bash
javac *.java
java FlujoSinMensajes        # dos write() llegan en un solo read()
java MensajesConLongitud     # mensajes con prefijo de longitud
```

**Calculadora** (puerto 6002). `ProtocoloCalculadora` contiene la lógica; `ServidorCalculadora`, la red.

```bash
# Terminal 1
java ServidorCalculadora
# Terminal 2
java ClientePrueba 6002 "SUMA 42 8" "DIV 7 2" "DIV 1 0" "POTENCIA 2 3" "SUMA dos 3"
```
