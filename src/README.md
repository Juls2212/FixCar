# FixCar API

Backend desarrollado con Java, Spring Boot y MongoDB Atlas.

## Base URL

```http
http://localhost:8080
```

---

# Endpoints disponibles

## 1. Usuario

### Crear usuario

```http
POST http://localhost:8080/api/usuarios/
```

Body:

```json
{
  "nombre": "Juan Perez",
  "correo": "juan@example.com",
  "password": "123456",
  "telefono": "3001234567"
}
```

### Listar usuarios

```http
GET http://localhost:8080/api/usuarios/
```

### Consultar usuario por ID

```http
GET http://localhost:8080/api/usuarios/{id}
```

### Actualizar usuario

```http
PUT http://localhost:8080/api/usuarios/{id}
```

Body:

```json
{
  "nombre": "Juan Actualizado",
  "correo": "juan@fixcar.com",
  "password": "123456",
  "telefono": "3111111111"
}
```

### Eliminar usuario

```http
DELETE http://localhost:8080/api/usuarios/{id}
```

---

## 2. Vehículo

### Crear vehículo

```http
POST http://localhost:8080/api/vehiculos/
```

Body:

```json
{
  "placa": "ABC123",
  "marca": "Toyota",
  "modelo": "Corolla",
  "anio": 2022,
  "color": "Blanco",
  "idUsuario": "ID_DEL_USUARIO"
}
```

### Listar vehículos

```http
GET http://localhost:8080/api/vehiculos/
```

### Consultar vehículo por ID

```http
GET http://localhost:8080/api/vehiculos/{id}
```

### Actualizar vehículo

```http
PUT http://localhost:8080/api/vehiculos/{id}
```

Body:

```json
{
  "placa": "XYZ999",
  "marca": "Mazda",
  "modelo": "CX-5",
  "anio": 2024,
  "color": "Negro",
  "idUsuario": "ID_DEL_USUARIO"
}
```

### Eliminar vehículo

```http
DELETE http://localhost:8080/api/vehiculos/{id}
```

---

## 3. Cita

### Crear cita

```http
POST http://localhost:8080/api/citas/
```

Body:

```json
{
  "fecha": "2026-06-15",
  "hora": "09:00",
  "descripcion": "Cambio de aceite y revisión general",
  "estado": "PROGRAMADA",
  "idUsuario": "ID_DEL_USUARIO",
  "idVehiculo": "ID_DEL_VEHICULO"
}
```

### Listar citas

```http
GET http://localhost:8080/api/citas/
```

### Consultar cita por ID

```http
GET http://localhost:8080/api/citas/{id}
```

### Actualizar cita

```http
PUT http://localhost:8080/api/citas/{id}
```

Body:

```json
{
  "fecha": "2026-06-16",
  "hora": "10:30",
  "descripcion": "Revisión de frenos",
  "estado": "REPROGRAMADA",
  "idUsuario": "ID_DEL_USUARIO",
  "idVehiculo": "ID_DEL_VEHICULO"
}
```

### Eliminar cita

```http
DELETE http://localhost:8080/api/citas/{id}
```

---

## 4. Servicio

### Crear servicio

```http
POST http://localhost:8080/api/servicios/
```

Body:

```json
{
  "nombre": "Cambio de Aceite",
  "descripcion": "Cambio completo de aceite y filtro",
  "precio": 120000,
  "duracionHoras": 2
}
```

### Listar servicios

```http
GET http://localhost:8080/api/servicios/
```

### Consultar servicio por ID

```http
GET http://localhost:8080/api/servicios/{id}
```

### Actualizar servicio

```http
PUT http://localhost:8080/api/servicios/{id}
```

Body:

```json
{
  "nombre": "Alineación y Balanceo",
  "descripcion": "Servicio de alineación y balanceo de llantas",
  "precio": 90000,
  "duracionHoras": 1
}
```

### Eliminar servicio

```http
DELETE http://localhost:8080/api/servicios/{id}
```

---

## 5. Historial Servicio

### Crear historial

```http
POST http://localhost:8080/api/historiales/
```

Body:

```json
{
  "idVehiculo": "ID_DEL_VEHICULO",
  "idCita": "ID_DE_LA_CITA",
  "idServicio": "ID_DEL_SERVICIO",
  "descripcion": "Se realizó cambio de aceite y filtro",
  "fechaRegistro": "2026-06-15",
  "observaciones": "Vehículo entregado en buen estado",
  "costoFinal": 120000
}
```

### Listar historiales

```http
GET http://localhost:8080/api/historiales/
```

### Consultar historial por ID

```http
GET http://localhost:8080/api/historiales/{id}
```

### Actualizar historial

```http
PUT http://localhost:8080/api/historiales/{id}
```

Body:

```json
{
  "idVehiculo": "ID_DEL_VEHICULO",
  "idCita": "ID_DE_LA_CITA",
  "idServicio": "ID_DEL_SERVICIO",
  "descripcion": "Se realizó mantenimiento general",
  "fechaRegistro": "2026-06-16",
  "observaciones": "Vehículo funcionando correctamente",
  "costoFinal": 150000
}
```

### Eliminar historial

```http
DELETE http://localhost:8080/api/historiales/{id}
```

---

## 6. Estado Servicio

### Crear estado de servicio

```http
POST http://localhost:8080/api/estados-servicio/
```

Body:

```json
{
  "idCita": "ID_DE_LA_CITA",
  "idVehiculo": "ID_DEL_VEHICULO",
  "estado": "EN_REVISION",
  "descripcion": "El vehículo ingresó al taller y está siendo revisado por el mecánico",
  "fechaActualizacion": "2026-06-15"
}
```

### Listar estados de servicio

```http
GET http://localhost:8080/api/estados-servicio/
```

### Consultar estado por ID

```http
GET http://localhost:8080/api/estados-servicio/{id}
```

### Actualizar estado

```http
PUT http://localhost:8080/api/estados-servicio/{id}
```

Body:

```json
{
  "idCita": "ID_DE_LA_CITA",
  "idVehiculo": "ID_DEL_VEHICULO",
  "estado": "FINALIZADO",
  "descripcion": "El servicio fue finalizado correctamente",
  "fechaActualizacion": "2026-06-16"
}
```

### Eliminar estado

```http
DELETE http://localhost:8080/api/estados-servicio/{id}
```

---

## 7. Notificación

### Crear notificación

```http
POST http://localhost:8080/api/notificaciones/
```

Body:

```json
{
  "idUsuario": "ID_DEL_USUARIO",
  "titulo": "Actualización del servicio",
  "mensaje": "Tu vehículo se encuentra en revisión mecánica",
  "fechaEnvio": "2026-06-15",
  "leida": false
}
```

### Listar notificaciones

```http
GET http://localhost:8080/api/notificaciones/
```

### Consultar notificación por ID

```http
GET http://localhost:8080/api/notificaciones/{id}
```

### Actualizar notificación

```http
PUT http://localhost:8080/api/notificaciones/{id}
```

Body:

```json
{
  "idUsuario": "ID_DEL_USUARIO",
  "titulo": "Servicio finalizado",
  "mensaje": "Tu vehículo ya está listo para entrega",
  "fechaEnvio": "2026-06-16",
  "leida": true
}
```

### Eliminar notificación

```http
DELETE http://localhost:8080/api/notificaciones/{id}
```

---

## 8. Cliente

### Crear cliente

```http
POST http://localhost:8080/api/clientes/
```

Body:

```json
{
  "nombre": "Carlos Ramirez",
  "correo": "carlos@example.com",
  "telefono": "3015557788",
  "direccion": "Calle 10 # 25-30"
}
```

### Listar clientes

```http
GET http://localhost:8080/api/clientes/
```

### Consultar cliente por ID

```http
GET http://localhost:8080/api/clientes/{id}
```

### Actualizar cliente

```http
PUT http://localhost:8080/api/clientes/{id}
```

Body:

```json
{
  "nombre": "Carlos Ramirez Actualizado",
  "correo": "carlos@fixcar.com",
  "telefono": "3015557788",
  "direccion": "Carrera 20 # 15-40"
}
```

### Eliminar cliente

```http
DELETE http://localhost:8080/api/clientes/{id}
```

---

## 9. Mecánico

### Crear mecánico

```http
POST http://localhost:8080/api/mecanicos/
```

Body:

```json
{
  "nombre": "Andres Gomez",
  "correo": "andres@example.com",
  "telefono": "3028884455",
  "especialidad": "Motor y transmisión"
}
```

### Listar mecánicos

```http
GET http://localhost:8080/api/mecanicos/
```

### Consultar mecánico por ID

```http
GET http://localhost:8080/api/mecanicos/{id}
```

### Actualizar mecánico

```http
PUT http://localhost:8080/api/mecanicos/{id}
```

Body:

```json
{
  "nombre": "Andres Gomez",
  "correo": "andres@fixcar.com",
  "telefono": "3028884455",
  "especialidad": "Sistema eléctrico"
}
```

### Eliminar mecánico

```http
DELETE http://localhost:8080/api/mecanicos/{id}
```

---

## 10. Administrador

### Crear administrador

```http
POST http://localhost:8080/api/administradores/
```

Body:

```json
{
  "nombre": "Laura Martinez",
  "correo": "laura@example.com",
  "telefono": "3107778899",
  "cargo": "Coordinadora de taller"
}
```

### Listar administradores

```http
GET http://localhost:8080/api/administradores/
```

### Consultar administrador por ID

```http
GET http://localhost:8080/api/administradores/{id}
```

### Actualizar administrador

```http
PUT http://localhost:8080/api/administradores/{id}
```

Body:

```json
{
  "nombre": "Laura Martinez",
  "correo": "laura@fixcar.com",
  "telefono": "3107778899",
  "cargo": "Administradora general"
}
```

### Eliminar administrador

```http
DELETE http://localhost:8080/api/administradores/{id}
```

---

# Orden recomendado para pruebas

1. Crear Usuario.
2. Crear Vehículo usando el ID del Usuario.
3. Crear Cita usando el ID del Usuario y el ID del Vehículo.
4. Crear Servicio.
5. Crear HistorialServicio usando ID de Vehículo, Cita y Servicio.
6. Crear EstadoServicio usando ID de Cita y Vehículo.
7. Crear Notificación usando ID de Usuario.
8. Probar Cliente.
9. Probar Mecánico.
10. Probar Administrador.

---

# Notas importantes

* Todos los endpoints usan formato JSON.
* En Postman se debe seleccionar Body → raw → JSON.
* Los campos que empiezan con `ID_` deben reemplazarse por IDs reales generados por MongoDB.
* Los IDs son generados automáticamente por MongoDB Atlas.
* El backend corre localmente en el puerto 8080.
