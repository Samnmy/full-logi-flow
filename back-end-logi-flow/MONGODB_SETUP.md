# Comandos para MongoDB

## Iniciar el contenedor MongoDB existente

```bash
sudo docker start mongo-logiflow
```

## Verificar que está corriendo

```bash
sudo docker ps | grep mongo
```

## Ver logs del contenedor

```bash
sudo docker logs mongo-logiflow
```

## Conectarse a MongoDB (opcional)

```bash
sudo docker exec -it mongo-logiflow mongosh
```

Una vez dentro de mongosh:

```javascript
// Ver bases de datos
show dbs

// Usar la base de datos logiflow
use logiflow

// Ver colecciones
show collections

// Ver documentos (cuando existan)
db.shipments.find()
```

## Configuración del Backend

La URI de MongoDB en `application.yaml`:

```yaml
spring:
  data:
    mongodb:
      uri: "mongodb://localhost:27017/logiflow"
```

## Reiniciar el backend después de iniciar MongoDB

1. Detener el servidor actual (Ctrl+C en la terminal donde corre)
2. Ejecutar nuevamente:

```bash
./gradlew bootRun
```
