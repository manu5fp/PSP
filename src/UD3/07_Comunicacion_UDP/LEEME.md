# 7. Comunicación UDP

```bash
javac *.java
java LimitesUdp              # límites de los mensajes y datos descartados
```

**Eco UDP** (puerto 6006):

```bash
# Terminal 1
java ServidorUdp
# Terminal 2
java ClienteUdp
```

**Pruébalo:** ejecuta `java ClienteUdp` **sin** el servidor. Los tres intentos acaban sin respuesta: UDP no avisa de que nadie escucha.
