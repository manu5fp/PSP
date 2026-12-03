# 6. Servidores concurrentes

```bash
javac *.java
```

**Eco con un hilo por cliente** (6003) y **con un pool de 4 hilos** (6004). `AtencionEco` es la tarea que comparten.

```bash
# Terminal 1
java ServidorEcoHilos        # o: java ServidorEcoPool
# Terminales 2 y 3, a la vez
nc localhost 6003            # o 6004
```

A diferencia del eco secuencial, los dos clientes reciben respuesta a la vez.

**Chat** (6005):

```bash
# Terminal 1
java ServidorChat
# Terminales 2, 3...: escribe líneas; /salir para terminar
java ClienteChat
# Prueba automática: tres clientes, todos deben ver el mismo orden
java PruebaChat
```
