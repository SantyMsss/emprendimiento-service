# 🔗 Guía de Integración Frontend - Emprendimientos por Usuario

## 📌 Problema Identificado

Cuando un usuario crea su cuenta y NO marca que tiene emprendimiento, pero luego agrega uno más tarde, el perfil no muestra el apartado de emprendimientos aunque en la base de datos el `emprendedor_id` se está guardando correctamente.

## ✅ Solución

El microservicio de emprendimientos **ya tiene** los endpoints necesarios para consultar si un usuario tiene emprendimientos. La relación se hace mediante el campo `emprendedor_id` en la tabla `emprendimientos`.

---

## 🎯 Endpoints Disponibles para el Frontend

### 1. **Verificar si un usuario tiene emprendimientos**

**Endpoint**: `GET /api/emprendimientos/emprendedor/{emprendedorId}/tiene-emprendimientos`

**Descripción**: Retorna `true` o `false` indicando si el usuario tiene al menos un emprendimiento.

**Ejemplo de Uso**:
```javascript
// Verificar si el usuario con ID 5 tiene emprendimientos
fetch('http://localhost:8081/api/emprendimientos/emprendedor/5/tiene-emprendimientos')
  .then(response => response.json())
  .then(tieneEmprendimientos => {
    if (tieneEmprendimientos) {
      // Mostrar sección de emprendimientos en el perfil
      mostrarSeccionEmprendimientos();
    } else {
      // Ocultar o mostrar botón "Agregar emprendimiento"
      mostrarBotonAgregarEmprendimiento();
    }
  });
```

**Response**:
```json
true
```

---

### 2. **Contar emprendimientos de un usuario**

**Endpoint**: `GET /api/emprendimientos/emprendedor/{emprendedorId}/contar`

**Descripción**: Retorna la cantidad de emprendimientos que tiene un usuario.

**Ejemplo de Uso**:
```javascript
// Contar cuántos emprendimientos tiene el usuario con ID 5
fetch('http://localhost:8081/api/emprendimientos/emprendedor/5/contar')
  .then(response => response.json())
  .then(cantidad => {
    console.log(`El usuario tiene ${cantidad} emprendimiento(s)`);
    document.getElementById('contador-emprendimientos').textContent = cantidad;
  });
```

**Response**:
```json
2
```

---

### 3. **Obtener todos los emprendimientos de un usuario**

**Endpoint**: `GET /api/emprendimientos/emprendedor/{emprendedorId}`

**Descripción**: Retorna la lista completa de emprendimientos que pertenecen a un usuario.

**Ejemplo de Uso**:
```javascript
// Obtener todos los emprendimientos del usuario con ID 5
fetch('http://localhost:8081/api/emprendimientos/emprendedor/5')
  .then(response => response.json())
  .then(emprendimientos => {
    emprendimientos.forEach(emp => {
      console.log(`Emprendimiento: ${emp.nombreEmprendimiento}`);
      // Renderizar cada emprendimiento en la interfaz
      renderizarEmprendimiento(emp);
    });
  });
```

**Response**:
```json
[
  {
    "id": 1,
    "emprendedorId": 5,
    "logoEmprendimiento": "https://ejemplo.com/logos/moda-urbana.jpg",
    "nombreEmprendimiento": "Moda Urbana",
    "descripcion": "Tienda de ropa casual y deportiva...",
    "ciudad": "Bogotá",
    "categoria": "Moda",
    "correoElectronico": "contacto@modaurbana.com",
    "numeroTelefonico": "3001234567",
    "facebook": "https://facebook.com/modaurbana",
    "instagram": "https://instagram.com/modaurbana",
    "whatsapp": "573001234567",
    "website": "https://www.modaurbana.com",
    "etiquetas": ["#moda", "#ropa", "#urbano"],
    "fechaCreacion": "2026-01-08T10:30:00",
    "fechaActualizacion": "2026-01-08T10:30:00"
  },
  {
    "id": 3,
    "emprendedorId": 5,
    "nombreEmprendimiento": "Diseño Creativo",
    ...
  }
]
```

---

## 🛠️ Implementación Recomendada en el Frontend

### Opción 1: Al cargar el perfil del usuario

```javascript
async function cargarPerfilUsuario(usuarioId) {
  try {
    // 1. Verificar si tiene emprendimientos
    const tieneEmprendimientos = await fetch(
      `http://localhost:8081/api/emprendimientos/emprendedor/${usuarioId}/tiene-emprendimientos`
    ).then(res => res.json());

    if (tieneEmprendimientos) {
      // 2. Obtener los emprendimientos
      const emprendimientos = await fetch(
        `http://localhost:8081/api/emprendimientos/emprendedor/${usuarioId}`
      ).then(res => res.json());

      // 3. Mostrar sección de emprendimientos
      mostrarSeccionEmprendimientos(emprendimientos);
    } else {
      // Mostrar mensaje o botón para agregar emprendimiento
      mostrarMensajeSinEmprendimientos();
    }
  } catch (error) {
    console.error('Error al cargar emprendimientos:', error);
  }
}
```

### Opción 2: Componente React

```jsx
import React, { useState, useEffect } from 'react';

function PerfilEmprendimientos({ usuarioId }) {
  const [emprendimientos, setEmprendimientos] = useState([]);
  const [tieneEmprendimientos, setTieneEmprendimientos] = useState(false);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const cargarEmprendimientos = async () => {
      try {
        // Verificar si tiene emprendimientos
        const tiene = await fetch(
          `http://localhost:8081/api/emprendimientos/emprendedor/${usuarioId}/tiene-emprendimientos`
        ).then(res => res.json());

        setTieneEmprendimientos(tiene);

        if (tiene) {
          // Obtener los emprendimientos
          const data = await fetch(
            `http://localhost:8081/api/emprendimientos/emprendedor/${usuarioId}`
          ).then(res => res.json());
          
          setEmprendimientos(data);
        }
      } catch (error) {
        console.error('Error:', error);
      } finally {
        setLoading(false);
      }
    };

    cargarEmprendimientos();
  }, [usuarioId]);

  if (loading) return <div>Cargando...</div>;

  return (
    <div className="seccion-emprendimientos">
      {tieneEmprendimientos ? (
        <>
          <h2>Mis Emprendimientos ({emprendimientos.length})</h2>
          {emprendimientos.map(emp => (
            <div key={emp.id} className="emprendimiento-card">
              <img src={emp.logoEmprendimiento} alt={emp.nombreEmprendimiento} />
              <h3>{emp.nombreEmprendimiento}</h3>
              <p>{emp.descripcion}</p>
              <p>Ciudad: {emp.ciudad}</p>
              <p>Categoría: {emp.categoria}</p>
              {/* Más detalles... */}
            </div>
          ))}
          <button onClick={() => abrirFormularioNuevoEmprendimiento()}>
            + Agregar otro emprendimiento
          </button>
        </>
      ) : (
        <div className="sin-emprendimientos">
          <p>Aún no tienes emprendimientos registrados</p>
          <button onClick={() => abrirFormularioNuevoEmprendimiento()}>
            + Agregar mi primer emprendimiento
          </button>
        </div>
      )}
    </div>
  );
}

export default PerfilEmprendimientos;
```

---

## 🔄 Flujo Completo

```
┌─────────────────────────────────────────────────────────┐
│  1. Usuario inicia sesión                               │
│     - Obtiene su userId del servicio de usuarios       │
└─────────────────────────────────────────────────────────┘
                         ↓
┌─────────────────────────────────────────────────────────┐
│  2. Frontend carga el perfil                            │
│     - Llama a: GET /emprendedor/{userId}/tiene-...     │
└─────────────────────────────────────────────────────────┘
                         ↓
                    ┌────┴────┐
                    │ ¿Tiene? │
                    └────┬────┘
                         │
           ┌─────────────┴─────────────┐
           │                           │
        SÍ │                        NO │
           ↓                           ↓
┌──────────────────────┐    ┌──────────────────────┐
│ Llamar GET           │    │ Mostrar mensaje      │
│ /emprendedor/{id}    │    │ "Agregar primero"    │
│ y mostrar lista      │    │ + Botón agregar      │
└──────────────────────┘    └──────────────────────┘
```

---

## 📝 Ejemplo Completo: Crear Emprendimiento desde el Perfil

```javascript
async function agregarEmprendimiento(usuarioId, datosEmprendimiento) {
  try {
    const response = await fetch('http://localhost:8081/api/emprendimientos', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        emprendedorId: usuarioId,  // ← ID del usuario logueado
        nombreEmprendimiento: datosEmprendimiento.nombre,
        descripcion: datosEmprendimiento.descripcion,
        ciudad: datosEmprendimiento.ciudad,
        categoria: datosEmprendimiento.categoria,
        correoElectronico: datosEmprendimiento.correo || null,
        numeroTelefonico: datosEmprendimiento.telefono,
        facebook: datosEmprendimiento.facebook || null,
        instagram: datosEmprendimiento.instagram || null,
        whatsapp: datosEmprendimiento.whatsapp || null,
        website: datosEmprendimiento.website || null,
        etiquetas: datosEmprendimiento.etiquetas || []
      })
    });

    if (response.ok) {
      const nuevoEmprendimiento = await response.json();
      console.log('Emprendimiento creado:', nuevoEmprendimiento);
      
      // Recargar la vista del perfil
      cargarPerfilUsuario(usuarioId);
      
      alert('¡Emprendimiento creado exitosamente!');
    } else {
      alert('Error al crear emprendimiento');
    }
  } catch (error) {
    console.error('Error:', error);
    alert('Error de conexión');
  }
}
```

---

## ⚠️ Consideraciones Importantes

### 1. **CORS está habilitado**
El servicio tiene `@CrossOrigin(origins = "*")`, por lo que puedes hacer peticiones desde cualquier origen.

### 2. **El `emprendedorId` es la clave**
- En la tabla `emprendimientos`, el campo `emprendedor_id` es la foreign key que relaciona el emprendimiento con el usuario
- Al crear un emprendimiento, **SIEMPRE** debes enviar el `emprendedorId` del usuario logueado
- Para consultar emprendimientos de un usuario, usa su `userId` como `emprendedorId`

### 3. **Campos opcionales**
Los siguientes campos pueden ser `null`:
- `logoEmprendimiento`
- `descripcion`
- `ciudad`
- `categoria`
- `correoElectronico`
- `numeroTelefonico`
- `facebook`
- `instagram`
- `whatsapp`
- `website`
- `etiquetas`

### 4. **Validación en el backend**
El backend valida:
- `emprendedorId`: Obligatorio
- `nombreEmprendimiento`: Obligatorio, máximo 200 caracteres
- `correoElectronico`: Formato de email válido (si se proporciona)

---

## 🧪 Cómo Probar

### 1. Verificar que el servicio está corriendo
```bash
curl http://localhost:8081/api/emprendimientos
```

### 2. Ver si un usuario tiene emprendimientos
```bash
curl http://localhost:8081/api/emprendimientos/emprendedor/1/tiene-emprendimientos
```

### 3. Contar emprendimientos de un usuario
```bash
curl http://localhost:8081/api/emprendimientos/emprendedor/1/contar
```

### 4. Obtener emprendimientos de un usuario
```bash
curl http://localhost:8081/api/emprendimientos/emprendedor/1
```

### 5. Crear un emprendimiento para un usuario
```bash
curl -X POST http://localhost:8081/api/emprendimientos \
  -H "Content-Type: application/json" \
  -d '{
    "emprendedorId": 1,
    "nombreEmprendimiento": "Mi Nuevo Emprendimiento",
    "ciudad": "Bogotá",
    "categoria": "Tecnología"
  }'
```

---

## 🔍 Diagnóstico del Problema

Si después de implementar estos endpoints el problema persiste, verifica:

### ✅ En el Backend:
1. El servicio está corriendo en el puerto 8081
2. La base de datos PostgreSQL está activa
3. Los registros en la tabla `emprendimientos` tienen el `emprendedor_id` correcto

### ✅ En el Frontend:
1. Estás usando el `userId` correcto del usuario logueado
2. La petición HTTP se está haciendo correctamente
3. No hay errores de CORS
4. Estás consultando el endpoint correcto: `/api/emprendimientos/emprendedor/{userId}`

### ✅ En la Base de Datos:
```sql
-- Verificar emprendimientos de un usuario específico
SELECT * FROM emprendimientos WHERE emprendedor_id = 1;

-- Contar emprendimientos por usuario
SELECT emprendedor_id, COUNT(*) as cantidad 
FROM emprendimientos 
GROUP BY emprendedor_id;
```

---

## 📞 Soporte

Si el problema persiste después de implementar esta guía:
1. Verifica los logs del backend
2. Usa las herramientas de desarrollador del navegador para ver las peticiones HTTP
3. Confirma que el `emprendedorId` que envías coincide con el `userId` del usuario logueado

---

## 🎉 Resumen

**El microservicio YA está listo** para manejar la relación usuario-emprendimientos. Solo necesitas:

1. ✅ Llamar a `/emprendedor/{userId}/tiene-emprendimientos` al cargar el perfil
2. ✅ Si retorna `true`, llamar a `/emprendedor/{userId}` para obtener la lista
3. ✅ Mostrar la sección de emprendimientos o el botón de agregar según corresponda
4. ✅ Al crear un emprendimiento, enviar el `emprendedorId` del usuario logueado

¡Eso es todo! 🚀
