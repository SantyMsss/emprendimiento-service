# 🔗 Integración: Emprendimientos → Productos

## 📌 Objetivo

Relacionar productos con sus emprendimientos correspondientes usando el `emprendimiento_id` como foreign key en el servicio de productos.

---

## 🎯 Flujo de Integración

```
┌──────────────────────────────────────────────────────────────┐
│  1. Usuario crea un emprendimiento                           │
│     POST /api/emprendimientos                                │
│     → Retorna objeto con ID del emprendimiento creado        │
└──────────────────────────────────────────────────────────────┘
                         ↓
┌──────────────────────────────────────────────────────────────┐
│  2. Frontend guarda el emprendimientoId                      │
│     const emprendimientoId = response.id                     │
└──────────────────────────────────────────────────────────────┘
                         ↓
┌──────────────────────────────────────────────────────────────┐
│  3. Usuario agrega productos a ese emprendimiento            │
│     POST /api/productos                                       │
│     Body: { emprendimientoId: X, ...producto }               │
└──────────────────────────────────────────────────────────────┘
                         ↓
┌──────────────────────────────────────────────────────────────┐
│  4. Para mostrar productos de un emprendimiento              │
│     GET /api/productos/emprendimiento/{emprendimientoId}     │
└──────────────────────────────────────────────────────────────┘
```

---

## 🆕 Crear Emprendimiento y Obtener su ID

### Endpoint: `POST /api/emprendimientos`

**Request**:
```json
{
  "emprendedorId": 5,
  "nombreEmprendimiento": "Tienda de Artesanías",
  "descripcion": "Productos hechos a mano",
  "ciudad": "Bogotá",
  "categoria": "Artesanías",
  "correoElectronico": "contacto@artesanias.com",
  "numeroTelefonico": "3001234567",
  "etiquetas": ["#artesanía", "#hechoamano"]
}
```

**Response**: `201 CREATED`
```json
{
  "id": 15,                           ← ¡Este es el ID que necesitas!
  "emprendedorId": 5,
  "logoEmprendimiento": null,
  "nombreEmprendimiento": "Tienda de Artesanías",
  "descripcion": "Productos hechos a mano",
  "ciudad": "Bogotá",
  "categoria": "Artesanías",
  "correoElectronico": "contacto@artesanias.com",
  "numeroTelefonico": "3001234567",
  "facebook": null,
  "instagram": null,
  "whatsapp": null,
  "website": null,
  "etiquetas": ["#artesanía", "#hechoamano"],
  "fechaCreacion": "2026-01-08T20:30:00",
  "fechaActualizacion": "2026-01-08T20:30:00"
}
```

---

## 💡 Ejemplo JavaScript Completo

### Escenario: Usuario crea emprendimiento y luego agrega productos

```javascript
// PASO 1: Crear el emprendimiento
async function crearEmprendimiento(datosEmprendimiento, usuarioId) {
  try {
    const response = await fetch('http://localhost:8081/api/emprendimientos', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        emprendedorId: usuarioId,
        nombreEmprendimiento: datosEmprendimiento.nombre,
        descripcion: datosEmprendimiento.descripcion,
        ciudad: datosEmprendimiento.ciudad,
        categoria: datosEmprendimiento.categoria,
        correoElectronico: datosEmprendimiento.correo,
        numeroTelefonico: datosEmprendimiento.telefono,
        etiquetas: datosEmprendimiento.etiquetas
      })
    });

    if (!response.ok) {
      throw new Error('Error al crear emprendimiento');
    }

    const emprendimiento = await response.json();
    
    // ¡IMPORTANTE! Guardar el ID del emprendimiento
    const emprendimientoId = emprendimiento.id;
    
    console.log('Emprendimiento creado con ID:', emprendimientoId);
    
    // Guardar en localStorage o estado para uso posterior
    localStorage.setItem('ultimoEmprendimientoId', emprendimientoId);
    
    return emprendimiento;
    
  } catch (error) {
    console.error('Error:', error);
    throw error;
  }
}

// PASO 2: Crear productos para ese emprendimiento
async function agregarProducto(emprendimientoId, datosProducto) {
  try {
    const response = await fetch('http://localhost:XXXX/api/productos', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        emprendimientoId: emprendimientoId,  // ← ID obtenido del paso 1
        nombreProducto: datosProducto.nombre,
        descripcion: datosProducto.descripcion,
        precio: datosProducto.precio,
        stock: datosProducto.stock,
        categoria: datosProducto.categoria,
        imagenes: datosProducto.imagenes
      })
    });

    if (!response.ok) {
      throw new Error('Error al crear producto');
    }

    const producto = await response.json();
    console.log('Producto creado:', producto);
    
    return producto;
    
  } catch (error) {
    console.error('Error:', error);
    throw error;
  }
}

// PASO 3: Uso completo
async function flujoCompletoCreacion() {
  const usuarioId = 5; // ID del usuario logueado
  
  // 1. Crear emprendimiento
  const emprendimiento = await crearEmprendimiento({
    nombre: 'Mi Tienda',
    descripcion: 'Venta de productos artesanales',
    ciudad: 'Bogotá',
    categoria: 'Artesanías',
    correo: 'contacto@mitienda.com',
    telefono: '3001234567',
    etiquetas: ['#artesanía', '#hechoamano']
  }, usuarioId);
  
  // 2. Usar el ID para crear productos
  await agregarProducto(emprendimiento.id, {
    nombre: 'Collar artesanal',
    descripcion: 'Collar hecho a mano con piedras naturales',
    precio: 25000,
    stock: 10,
    categoria: 'Accesorios',
    imagenes: ['url1.jpg', 'url2.jpg']
  });
  
  await agregarProducto(emprendimiento.id, {
    nombre: 'Pulsera tejida',
    descripcion: 'Pulsera tejida en hilo de algodón',
    precio: 15000,
    stock: 15,
    categoria: 'Accesorios',
    imagenes: ['url3.jpg']
  });
  
  console.log('¡Emprendimiento y productos creados exitosamente!');
}
```

---

## ⚛️ Ejemplo React

```jsx
import React, { useState } from 'react';

function CrearEmprendimientoYProductos({ usuarioId }) {
  const [emprendimientoId, setEmprendimientoId] = useState(null);
  const [paso, setPaso] = useState(1);

  // PASO 1: Formulario y creación de emprendimiento
  const handleCrearEmprendimiento = async (e) => {
    e.preventDefault();
    
    const formData = new FormData(e.target);
    const datos = {
      emprendedorId: usuarioId,
      nombreEmprendimiento: formData.get('nombre'),
      descripcion: formData.get('descripcion'),
      ciudad: formData.get('ciudad'),
      categoria: formData.get('categoria'),
      correoElectronico: formData.get('correo'),
      numeroTelefonico: formData.get('telefono'),
      etiquetas: formData.get('etiquetas').split(',').map(e => e.trim())
    };

    try {
      const response = await fetch('http://localhost:8081/api/emprendimientos', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(datos)
      });

      if (response.ok) {
        const emprendimiento = await response.json();
        
        // ¡GUARDAR EL ID!
        setEmprendimientoId(emprendimiento.id);
        
        alert(`¡Emprendimiento creado! ID: ${emprendimiento.id}`);
        
        // Pasar al siguiente paso
        setPaso(2);
      }
    } catch (error) {
      console.error('Error:', error);
      alert('Error al crear emprendimiento');
    }
  };

  // PASO 2: Formulario y creación de productos
  const handleAgregarProducto = async (e) => {
    e.preventDefault();
    
    const formData = new FormData(e.target);
    const producto = {
      emprendimientoId: emprendimientoId, // ← Usar el ID guardado
      nombreProducto: formData.get('nombreProducto'),
      descripcion: formData.get('descripcionProducto'),
      precio: parseFloat(formData.get('precio')),
      stock: parseInt(formData.get('stock')),
      categoria: formData.get('categoriaProducto')
    };

    try {
      const response = await fetch('http://localhost:XXXX/api/productos', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(producto)
      });

      if (response.ok) {
        alert('¡Producto agregado exitosamente!');
        e.target.reset();
      }
    } catch (error) {
      console.error('Error:', error);
      alert('Error al agregar producto');
    }
  };

  return (
    <div className="crear-emprendimiento-productos">
      {paso === 1 ? (
        <div>
          <h2>Paso 1: Crear Emprendimiento</h2>
          <form onSubmit={handleCrearEmprendimiento}>
            <input name="nombre" placeholder="Nombre del emprendimiento" required />
            <textarea name="descripcion" placeholder="Descripción" />
            <input name="ciudad" placeholder="Ciudad" />
            <input name="categoria" placeholder="Categoría" />
            <input name="correo" type="email" placeholder="Correo" />
            <input name="telefono" placeholder="Teléfono" />
            <input name="etiquetas" placeholder="Etiquetas (separadas por coma)" />
            <button type="submit">Crear Emprendimiento</button>
          </form>
        </div>
      ) : (
        <div>
          <h2>Paso 2: Agregar Productos</h2>
          <p>Emprendimiento ID: <strong>{emprendimientoId}</strong></p>
          
          <form onSubmit={handleAgregarProducto}>
            <input name="nombreProducto" placeholder="Nombre del producto" required />
            <textarea name="descripcionProducto" placeholder="Descripción" />
            <input name="precio" type="number" placeholder="Precio" required />
            <input name="stock" type="number" placeholder="Stock" required />
            <input name="categoriaProducto" placeholder="Categoría" />
            <button type="submit">Agregar Producto</button>
          </form>
          
          <button onClick={() => alert('Ver productos del emprendimiento')}>
            Ver Productos Agregados
          </button>
        </div>
      )}
    </div>
  );
}

export default CrearEmprendimientoYProductos;
```

---

## 🔍 Verificar Existencia de Emprendimiento

Antes de crear productos, puedes verificar que el emprendimiento existe:

### Endpoint: `GET /api/emprendimientos/{id}/existe`

**Ejemplo**:
```bash
curl http://localhost:8081/api/emprendimientos/15/existe
```

**Response**:
```json
true
```

**Uso en JavaScript**:
```javascript
async function verificarEmprendimiento(emprendimientoId) {
  const response = await fetch(
    `http://localhost:8081/api/emprendimientos/${emprendimientoId}/existe`
  );
  const existe = await response.json();
  
  if (!existe) {
    throw new Error('El emprendimiento no existe');
  }
  
  return existe;
}

// Antes de crear productos
await verificarEmprendimiento(emprendimientoId);
await agregarProducto(emprendimientoId, datosProducto);
```

---

## 📊 Modelo de Datos Sugerido para Productos

```sql
CREATE TABLE productos (
  id BIGSERIAL PRIMARY KEY,
  emprendimiento_id BIGINT NOT NULL,
  nombre_producto VARCHAR(200) NOT NULL,
  descripcion TEXT,
  precio DECIMAL(10,2) NOT NULL,
  stock INTEGER NOT NULL DEFAULT 0,
  categoria VARCHAR(100),
  imagenes TEXT[], -- array de URLs
  activo BOOLEAN DEFAULT true,
  fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  
  CONSTRAINT fk_emprendimiento 
    FOREIGN KEY (emprendimiento_id) 
    REFERENCES emprendimientos(id) 
    ON DELETE CASCADE
);
```

---

## 🔗 Endpoints Recomendados para el Servicio de Productos

### Para crear productos:
```
POST /api/productos
Body: {
  "emprendimientoId": 15,
  "nombreProducto": "Producto X",
  "descripcion": "...",
  "precio": 25000,
  "stock": 10
}
```

### Para listar productos de un emprendimiento:
```
GET /api/productos/emprendimiento/{emprendimientoId}
```

### Para actualizar un producto:
```
PUT /api/productos/{id}
```

### Para eliminar un producto:
```
DELETE /api/productos/{id}
```

---

## ✅ Checklist de Integración

### En el Servicio de Emprendimientos (YA HECHO ✅):
- ✅ Endpoint POST retorna el ID del emprendimiento creado
- ✅ Endpoint GET para verificar existencia
- ✅ DTO incluye el campo `id` en la respuesta

### En el Servicio de Productos (TODO):
- [ ] Crear entidad `Producto` con campo `emprendimientoId`
- [ ] Crear foreign key en la base de datos
- [ ] Endpoint POST para crear productos con `emprendimientoId`
- [ ] Endpoint GET para listar productos por `emprendimientoId`
- [ ] Validar que el `emprendimientoId` existe antes de crear productos

### En el Frontend (TODO):
- [ ] Al crear emprendimiento, guardar el `id` retornado
- [ ] Pasar el `emprendimientoId` al crear productos
- [ ] Mostrar productos agrupados por emprendimiento

---

## 🧪 Prueba Completa del Flujo

### 1. Crear emprendimiento
```bash
curl -X POST http://localhost:8081/api/emprendimientos \
  -H "Content-Type: application/json" \
  -d '{
    "emprendedorId": 5,
    "nombreEmprendimiento": "Tienda Test",
    "ciudad": "Bogotá",
    "categoria": "Test"
  }'
```

**Guardar el `id` de la respuesta**, ejemplo: `15`

### 2. Verificar que existe
```bash
curl http://localhost:8081/api/emprendimientos/15/existe
# Debe retornar: true
```

### 3. Crear producto (en el servicio de productos)
```bash
curl -X POST http://localhost:XXXX/api/productos \
  -H "Content-Type: application/json" \
  -d '{
    "emprendimientoId": 15,
    "nombreProducto": "Producto Test",
    "precio": 10000,
    "stock": 5
  }'
```

### 4. Listar productos del emprendimiento
```bash
curl http://localhost:XXXX/api/productos/emprendimiento/15
```

---

## 📝 Resumen

1. ✅ **El endpoint de creación YA retorna el ID** del emprendimiento
2. ✅ **Nuevo endpoint** para verificar existencia: `/api/emprendimientos/{id}/existe`
3. 📤 El frontend debe **guardar el `id`** al crear un emprendimiento
4. 🔗 El servicio de productos debe **recibir el `emprendimientoId`** al crear productos
5. 📊 Los productos se relacionan con emprendimientos mediante **foreign key**

¡La integración está lista desde el lado de emprendimientos! 🚀
