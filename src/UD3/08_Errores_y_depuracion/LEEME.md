# 8. Errores, depuración y documentación

```bash
javac *.java
java ErroresRed
```

Provoca de verdad seis situaciones: puerto ocupado, nadie escucha, host desconocido, lectura sin datos, cierre del otro extremo y `accept()` con plazo.

Los avisos del compilador sobre recursos «nunca referenciados» son esperables: esos `try` existen solo para provocar el error.
