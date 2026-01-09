# 📚 Documentación API - Servicio de Emprendimientos

## 📋 Descripción General

Microservicio RESTful desarrollado con Spring Boot para la gestión de emprendimientos. Permite crear, consultar, actualizar y eliminar información de emprendimientos, incluyendo datos de contacto, redes sociales y etiquetas.

## ⚙️ Configuración

- **Puerto**: 8081
- **Base URL**: `http://localhost:8081/api/emprendimientos`
- **Base de datos**: PostgreSQL
- **Arquitectura**: Microservicios

## 📊 Modelo de Datos

### Emprendimiento

| Campo | Tipo | Descripción | Requerido | Ejemplo |
|-------|------|-------------|-----------|---------|
| `id` | Long | Identificador único (autogenerado) | No | 1 |
| `emprendedorId` | Long | ID del usuario emprendedor (FK) | Sí | 5 |
| `logoEmprendimiento` | String | URL del logo | No | "https://ejemplo.com/logo.jpg" |
| `nombreEmprendimiento` | String | Nombre del emprendimiento | Sí | "Moda Urbana" |
| `descripcion` | String | Descripción detallada | No | "Tienda de ropa casual..." |
| `ciudad` | String | Ciudad donde opera | No | "Bogotá" |
| `categoria` | String | Categoría del negocio | No | "Moda" |
| `correoElectronico` | String | Email de contacto | No | "contacto@empresa.com" |
| `numeroTelefonico` | String | Teléfono de contacto | No | "3001234567" |
| `facebook` | String | URL de Facebook | No | "https://facebook.com/empresa" |
| `instagram` | String | URL de Instagram | No | "https://instagram.com/empresa" |
| `whatsapp` | String | Número de WhatsApp | No | "573001234567" |
| `website` | String | Sitio web | No | "https://www.empresa.com" |
| `etiquetas` | List\<String\> | Lista de hashtags | No | ["#moda", "#ropa"] |
| `fechaCreacion` | LocalDateTime | Fecha de creación | Auto | "2026-01-05T10:30:00" |
| `fechaActualizacion` | LocalDateTime | Fecha de última actualización | Auto | "2026-01-05T15:20:00" |

---

## 🚀 Endpoints

### 1. Crear Emprendimiento

Crea un nuevo emprendimiento en el sistema.

**Endpoint**: `POST /api/emprendimientos`

**Request Body**:
```json
{
  "emprendedorId": 1,
  "logoEmprendimiento": "https://ejemplo.com/logos/mi-negocio.jpg",
  "nombreEmprendimiento": "Mi Nuevo Emprendimiento",
  "descripcion": "Descripción detallada del emprendimiento",
  "ciudad": "Bogotá",
  "categoria": "Tecnología",
  "correoElectronico": "contacto@minegocio.com",
  "numeroTelefonico": "3001234567",
  "facebook": "https://facebook.com/minegocio",
  "instagram": "https://instagram.com/minegocio",
  "whatsapp": "573001234567",
  "website": "https://www.minegocio.com",
  "etiquetas": ["#tecnología", "#innovación", "#startup"]
}
```

**Response**: `201 CREATED`
```json
{
  "id": 9,
  "emprendedorId": 1,
  "logoEmprendimiento": "https://ejemplo.com/logos/mi-negocio.jpg",
  "nombreEmprendimiento": "Mi Nuevo Emprendimiento",
  "descripcion": "Descripción detallada del emprendimiento",
  "ciudad": "Bogotá",
  "categoria": "Tecnología",
  "correoElectronico": "contacto@minegocio.com",
  "numeroTelefonico": "3001234567",
  "facebook": "https://facebook.com/minegocio",
  "instagram": "https://instagram.com/minegocio",
  "whatsapp": "573001234567",
  "website": "https://www.minegocio.com",
  "etiquetas": ["#tecnología", "#innovación", "#startup"],
  "fechaCreacion": "2026-01-05T19:30:00",
  "fechaActualizacion": "2026-01-05T19:30:00"
}
```

**Validaciones**:
- `emprendedorId`: Obligatorio
- `nombreEmprendimiento`: Obligatorio, máximo 200 caracteres
- `correoElectronico`: Formato de email válido (si se proporciona)

---

### 2. Obtener Emprendimiento por ID

Obtiene la información completa de un emprendimiento específico.

**Endpoint**: `GET /api/emprendimientos/{id}`

**Parámetros**:
- `id` (path): ID del emprendimiento

**Ejemplo**: `GET /api/emprendimientos/1`

**Response**: `200 OK`
```json
{
  "id": 1,
  "emprendedorId": 1,
  "logoEmprendimiento": "https://ejemplo.com/logos/moda-urbana.jpg",
  "nombreEmprendimiento": "Moda Urbana",
  "descripcion": "Tienda de ropa casual y deportiva para jóvenes...",
  "ciudad": "Bogotá",
  "categoria": "Moda",
  "correoElectronico": "contacto@modaurbana.com",
  "numeroTelefonico": "3001234567",
  "facebook": "https://facebook.com/modaurbana",
  "instagram": "https://instagram.com/modaurbana",
  "whatsapp": "573001234567",
  "website": "https://www.modaurbana.com",
  "etiquetas": ["#moda", "#ropa", "#urbano"],
  "fechaCreacion": "2026-01-05T18:30:00",
  "fechaActualizacion": "2026-01-05T18:30:00"
}
```

**Errores**:
- `404 NOT FOUND`: Si el emprendimiento no existe

---

### 2.1. Verificar Existencia de Emprendimiento

Verifica si un emprendimiento existe sin obtener todos sus datos. Útil para validaciones antes de crear productos.

**Endpoint**: `GET /api/emprendimientos/{id}/existe`

**Parámetros**:
- `id` (path): ID del emprendimiento a verificar

**Ejemplo**: `GET /api/emprendimientos/1/existe`

**Response**: `200 OK`
```json
true
```

**Uso**: Este endpoint es especialmente útil antes de crear productos asociados a un emprendimiento, para validar que el emprendimiento existe.

---

### 3. Listar Todos los Emprendimientos

Obtiene la lista completa de emprendimientos registrados.

**Endpoint**: `GET /api/emprendimientos`

**Response**: `200 OK`
```json
[
  {
    "id": 1,
    "emprendedorId": 1,
    "nombreEmprendimiento": "Moda Urbana",
    "ciudad": "Bogotá",
    "categoria": "Moda",
    "etiquetas": ["#moda", "#ropa", "#urbano"],
    ...
  },
  {
    "id": 2,
    "emprendedorId": 2,
    "nombreEmprendimiento": "Café Aroma",
    "ciudad": "Medellín",
    "categoria": "Alimentos y Bebidas",
    "etiquetas": ["#café", "#comida", "#artesanal"],
    ...
  }
]
```

---

### 4. Obtener Emprendimientos por Emprendedor

Obtiene todos los emprendimientos asociados a un emprendedor específico.

**Endpoint**: `GET /api/emprendimientos/emprendedor/{emprendedorId}`

**Parámetros**:
- `emprendedorId` (path): ID del emprendedor

**Ejemplo**: `GET /api/emprendimientos/emprendedor/1`

**Response**: `200 OK`
```json
[
  {
    "id": 1,
    "emprendedorId": 1,
    "nombreEmprendimiento": "Moda Urbana",
    ...
  },
  {
    "id": 3,
    "emprendedorId": 1,
    "nombreEmprendimiento": "Diseño Creativo",
    ...
  }
]
```

---

### 5. Buscar por Categoría

Busca emprendimientos por categoría específica.

**Endpoint**: `GET /api/emprendimientos/buscar/categoria`

**Query Parameters**:
- `categoria` (query): Nombre de la categoría

**Ejemplo**: `GET /api/emprendimientos/buscar/categoria?categoria=Moda`

**Response**: `200 OK`
```json
[
  {
    "id": 1,
    "nombreEmprendimiento": "Moda Urbana",
    "categoria": "Moda",
    ...
  }
]
```

---

### 6. Buscar por Ciudad

Busca emprendimientos por ciudad.

**Endpoint**: `GET /api/emprendimientos/buscar/ciudad`

**Query Parameters**:
- `ciudad` (query): Nombre de la ciudad

**Ejemplo**: `GET /api/emprendimientos/buscar/ciudad?ciudad=Bogotá`

**Response**: `200 OK`
```json
[
  {
    "id": 1,
    "nombreEmprendimiento": "Moda Urbana",
    "ciudad": "Bogotá",
    ...
  },
  {
    "id": 6,
    "nombreEmprendimiento": "Idiomas Plus",
    "ciudad": "Bogotá",
    ...
  }
]
```

---

### 7. Buscar por Nombre

Busca emprendimientos por nombre (búsqueda parcial, no sensible a mayúsculas).

**Endpoint**: `GET /api/emprendimientos/buscar/nombre`

**Query Parameters**:
- `nombre` (query): Texto a buscar en el nombre

**Ejemplo**: `GET /api/emprendimientos/buscar/nombre?nombre=cafe`

**Response**: `200 OK`
```json
[
  {
    "id": 2,
    "nombreEmprendimiento": "Café Aroma",
    ...
  }
]
```

---

### 8. Buscar por Etiqueta

Busca emprendimientos que contengan una etiqueta específica.

**Endpoint**: `GET /api/emprendimientos/buscar/etiqueta`

**Query Parameters**:
- `etiqueta` (query): Etiqueta a buscar (incluir #)

**Ejemplo**: `GET /api/emprendimientos/buscar/etiqueta?etiqueta=#moda`

**Response**: `200 OK`
```json
[
  {
    "id": 1,
    "nombreEmprendimiento": "Moda Urbana",
    "etiquetas": ["#moda", "#ropa", "#urbano"],
    ...
  }
]
```

---

### 9. Buscar por Ciudad y Categoría

Busca emprendimientos combinando filtros de ciudad y categoría.

**Endpoint**: `GET /api/emprendimientos/buscar/ciudad-categoria`

**Query Parameters**:
- `ciudad` (query): Nombre de la ciudad
- `categoria` (query): Nombre de la categoría

**Ejemplo**: `GET /api/emprendimientos/buscar/ciudad-categoria?ciudad=Medellín&categoria=Alimentos y Bebidas`

**Response**: `200 OK`
```json
[
  {
    "id": 2,
    "nombreEmprendimiento": "Café Aroma",
    "ciudad": "Medellín",
    "categoria": "Alimentos y Bebidas",
    ...
  }
]
```

---

### 10. Actualizar Emprendimiento

Actualiza la información de un emprendimiento existente.

**Endpoint**: `PUT /api/emprendimientos/{id}`

**Parámetros**:
- `id` (path): ID del emprendimiento a actualizar

**Request Body**:
```json
{
  "emprendedorId": 1,
  "logoEmprendimiento": "https://ejemplo.com/logos/nuevo-logo.jpg",
  "nombreEmprendimiento": "Moda Urbana Premium",
  "descripcion": "Nueva descripción actualizada",
  "ciudad": "Bogotá",
  "categoria": "Moda",
  "correoElectronico": "nuevo@modaurbana.com",
  "numeroTelefonico": "3009876543",
  "facebook": "https://facebook.com/modaurbana",
  "instagram": "https://instagram.com/modaurbanapremium",
  "whatsapp": "573009876543",
  "website": "https://www.modaurbanapremium.com",
  "etiquetas": ["#moda", "#premium", "#ropa"]
}
```

**Response**: `200 OK`
```json
{
  "id": 1,
  "emprendedorId": 1,
  "nombreEmprendimiento": "Moda Urbana Premium",
  "fechaActualizacion": "2026-01-05T20:15:00",
  ...
}
```

**Errores**:
- `404 NOT FOUND`: Si el emprendimiento no existe

---

### 11. Eliminar Emprendimiento

Elimina un emprendimiento del sistema.

**Endpoint**: `DELETE /api/emprendimientos/{id}`

**Parámetros**:
- `id` (path): ID del emprendimiento a eliminar

**Ejemplo**: `DELETE /api/emprendimientos/5`

**Response**: `204 NO CONTENT`

**Errores**:
- `404 NOT FOUND`: Si el emprendimiento no existe

---

## 📡 Códigos de Respuesta HTTP

| Código | Descripción |
|--------|-------------|
| 200 | OK - Solicitud exitosa |
| 201 | CREATED - Recurso creado exitosamente |
| 204 | NO CONTENT - Eliminación exitosa |
| 400 | BAD REQUEST - Datos de entrada inválidos |
| 404 | NOT FOUND - Recurso no encontrado |
| 500 | INTERNAL SERVER ERROR - Error del servidor |

---

## ❌ Manejo de Errores

### Error de Validación (400 BAD REQUEST)
```json
{
  "emprendedorId": "El ID del emprendedor es obligatorio",
  "nombreEmprendimiento": "El nombre del emprendimiento es obligatorio",
  "correoElectronico": "El correo electrónico debe ser válido"
}
```

### Recurso No Encontrado (404 NOT FOUND)
```json
{
  "status": 404,
  "message": "Emprendimiento no encontrado con ID: 999",
  "timestamp": "2026-01-05T20:30:00"
}
```

### Error Interno del Servidor (500)
```json
{
  "status": 500,
  "message": "Error interno del servidor: [detalle del error]",
  "timestamp": "2026-01-05T20:30:00"
}
```

---

## 🧪 Ejemplos de Uso con cURL

### Crear un emprendimiento
```bash
curl -X POST http://localhost:8081/api/emprendimientos \
  -H "Content-Type: application/json" \
  -d '{
    "emprendedorId": 1,
    "nombreEmprendimiento": "Mi Emprendimiento",
    "ciudad": "Cali",
    "categoria": "Servicios",
    "etiquetas": ["#servicios", "#digital"]
  }'
```

### Obtener todos los emprendimientos
```bash
curl http://localhost:8081/api/emprendimientos
```

### Obtener emprendimiento por ID
```bash
curl http://localhost:8081/api/emprendimientos/1
```

### Buscar por categoría
```bash
curl "http://localhost:8081/api/emprendimientos/buscar/categoria?categoria=Moda"
```

### Actualizar emprendimiento
```bash
curl -X PUT http://localhost:8081/api/emprendimientos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "emprendedorId": 1,
    "nombreEmprendimiento": "Nombre Actualizado",
    "ciudad": "Bogotá"
  }'
```

### Eliminar emprendimiento
```bash
curl -X DELETE http://localhost:8081/api/emprendimientos/1
```

---

## 📝 Datos de Ejemplo Precargados

El sistema incluye 8 emprendimientos de ejemplo:

1. **Moda Urbana** - Tienda de ropa (Bogotá) - `#moda #ropa #urbano`
2. **Café Aroma** - Cafetería artesanal (Medellín) - `#café #comida #artesanal`
3. **Diseño Creativo** - Servicios de diseño (Cali) - `#diseño #branding #marketing`
4. **Dulce Manjar** - Repostería (Barranquilla) - `#repostería #postres #casero`
5. **Arte en Manos** - Accesorios artesanales (Cartagena) - `#artesanía #accesorios #hechoamano`
6. **Idiomas Plus** - Academia virtual (Bogotá) - `#educación #idiomas #online`
7. **Eco Verde** - Productos sostenibles (Medellín) - `#ecológico #sostenible #verde`
8. **Fit Life** - Entrenamiento personal (Bucaramanga) - `#fitness #salud #entrenamiento`

---

## 🏗️ Arquitectura

El servicio sigue una arquitectura de capas:

```
Controller (REST API)
    ↓
Service (Lógica de negocio)
    ↓
Repository (Acceso a datos)
    ↓
Database (PostgreSQL)
```

### Componentes principales:

- **EmprendimientoController**: Maneja las peticiones HTTP
- **EmprendimientoService**: Contiene la lógica de negocio
- **EmprendimientoRepository**: Interfaz JPA para acceso a datos
- **EmprendimientoMapper**: Convierte entre entidades y DTOs
- **Emprendimiento** (Entity): Modelo de datos
- **EmprendimientoDTO**: Objeto de transferencia para requests
- **EmprendimientoResponseDTO**: Objeto de transferencia para responses

---

## 🔧 Tecnologías Utilizadas

- **Spring Boot 4.0.1**
- **Spring Data JPA**
- **PostgreSQL**
- **Lombok**
- **Hibernate Validator**
- **Maven**

---

## 📌 Notas Importantes

1. **CORS habilitado**: El servicio acepta peticiones de cualquier origen (`@CrossOrigin(origins = "*")`)
2. **Validación automática**: Los DTOs incluyen validaciones con Bean Validation
3. **Transaccionalidad**: Las operaciones de escritura están envueltas en transacciones
4. **Búsquedas flexibles**: La búsqueda por nombre no es sensible a mayúsculas y permite coincidencias parciales
5. **Campos opcionales**: Las redes sociales y correo electrónico pueden ser NULL
6. **Etiquetas**: Se almacenan en una tabla separada con relación uno-a-muchos
7. **Auditoría**: Fechas de creación y actualización se manejan automáticamente

---

## 🚀 Inicio Rápido

1. Asegúrate de tener PostgreSQL corriendo con una base de datos llamada `emprendimiento`
2. Configura las credenciales en `application.properties`
3. Ejecuta: `./mvnw spring-boot:run`
4. El servicio estará disponible en `http://localhost:8081`

---

## 📧 Contacto y Soporte

Para más información sobre el proyecto Comerciatek, contacta al equipo de desarrollo.
