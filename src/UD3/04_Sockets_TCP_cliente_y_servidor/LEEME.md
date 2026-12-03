# 4. Sockets TCP. Cliente y servidor

```bash
javac *.java
```

**Saludo**: el servidor atiende a un cliente y termina.

```bash
# Terminal 1
java ServidorSaludo
# Terminal 2
java ClienteSaludo
```

**Eco secuencial** (puerto 6001): atiende a los clientes de uno en uno. Termina la conversación con `FIN` o cerrando el cliente.

```bash
# Terminal 1
java ServidorEcoSecuencial
# Terminal 2
java ClientePrueba 6001 uno dos "tres palabras"
# o, de forma interactiva:
nc localhost 6001
```

**Pruébalo:** con el servidor en marcha, abre dos `nc localhost 6001`. El segundo no recibe respuesta hasta que cierras el primero.
