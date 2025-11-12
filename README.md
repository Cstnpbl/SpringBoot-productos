# 📦 Productos API

## 📝 Descripción del Proyecto

**Productos API** es una aplicación REST desarrollada con Spring Boot que permite gestionar un catálogo de productos con diferentes categorías. La API proporciona operaciones completas de CRUD (Crear, Leer, Actualizar, Eliminar) con validación de datos, manejo de excepciones personalizadas y documentación interactiva mediante Swagger UI.

### Características principales:
- ✅ Gestión completa de productos (CRUD)
- ✅ Filtrado de productos por categoría
- ✅ Validación de datos robusta
- ✅ Manejo centralizado de excepciones
- ✅ Documentación automática con OpenAPI 3.0
- ✅ Base de datos H2 en memoria
- ✅ Inyección de dependencias con Spring
- ✅ Arquitectura en capas (Controller → Service → Repository)

---

## ⚙️ Tecnologías Utilizadas

| Tecnología | Versión | Descripción |
|---|---|---|
| **Java** | 21 | Lenguaje de programación |
| **Spring Boot** | 3.5.7 | Framework de aplicación |
| **Spring Data JPA** | 3.5.7 | Acceso a datos con JPA |
| **Spring Validation** | 3.5.7 | Validación de datos |
| **Spring Web** | 3.5.7 | Desarrollo de APIs REST |
| **H2 Database** | Runtime | Base de datos en memoria |
| **Springdoc OpenAPI** | 2.8.13 | Documentación Swagger UI |
| **Lombok** | Latest | Reducción de código boilerplate |
| **Maven** | 3.x | Gestor de dependencias |

---

## 🚀 Instrucciones para Clonar y Ejecutar

### Requisitos previos:
- Java 21 o superior instalado
- Maven 3.6+ instalado
- Git instalado

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/productos-api.git
cd productos-api
```

### 2. Instalar dependencias

```bash
mvn clean install
```

### 3. Ejecutar la aplicación

**Opción A - Desde Maven:**
```bash
mvn spring-boot:run
```

**Opción B - Desde IntelliJ IDEA:**
- Click en el botón verde de play (Run)
- O presiona `Shift + F10`

**Opción C - Ejecutar archivo JAR:**
```bash
java -jar target/productos-api-0.0.1-SNAPSHOT.jar
```

### 4. Acceder a la aplicación

- **API Base**: `http://localhost:8080`
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/v3/api-docs`
- **H2 Console**: `http://localhost:8080/h2-console`

---

## 🌐 Tabla de Endpoints

### Operaciones de Lectura

| Método | Ruta | Descripción |
|--------|------|-------------|
| **GET** | `/api/productos` | Listar todos los productos |
| **GET** | `/api/productos/{id}` | Obtener un producto específico por ID |
| **GET** | `/api/productos/categoria/{categoria}` | Filtrar productos por categoría |

### Operaciones de Creación

| Método | Ruta | Descripción |
|--------|------|-------------|
| **POST** | `/api/productos` | Crear un nuevo producto |

### Operaciones de Actualización

| Método | Ruta | Descripción |
|--------|------|-------------|
| **PUT** | `/api/productos/{id}` | Actualizar producto completo |
| **PATCH** | `/api/productos/{id}/stock` | Actualizar solo el stock |

### Operaciones de Eliminación

| Método | Ruta | Descripción |
|--------|------|-------------|
| **DELETE** | `/api/productos/{id}` | Eliminar un producto |

---

## 📸 Capturas de Pantalla

### 1. Documentación Completa de Endpoints en Swagger UI

<img width="1142" height="364" alt="Todos los endpoints" src="https://github.com/user-attachments/assets/c4b42dd2-1238-47d8-ab8d-a529f2fc0950" />

**Descripción**: Se visualiza la interfaz principal de Swagger UI con la documentación completa de todos los endpoints de la API. Se muestra la estructura de operaciones GET, POST, PUT, PATCH y DELETE con sus rutas, parámetros y esquemas de datos.

---

### 2. Prueba Exitosa de POST - Creación de Producto

<img width="1438" height="1436" alt="1 - Creacion exitosa" src="https://github.com/user-attachments/assets/24314571-a320-4d84-bc5c-bb7cbb50696a" />

**Descripción**: Demuestra la creación exitosa de un producto a través del endpoint **POST** `/api/productos`. La respuesta retorna:
- ✅ Código HTTP **201 Created**
- ✅ ID autogenerado del producto
- ✅ Todos los datos guardados correctamente (nombre, descripción, precio, stock, categoría)

---

### 3. Prueba GET - Listando Todos los Productos

<img width="1424" height="1192" alt="2 - Listar todos los productos" src="https://github.com/user-attachments/assets/cf07af73-625d-4147-a350-3ddad7e3f67f" />

**Descripción**: Muestra el resultado del endpoint **GET** `/api/productos`:
- ✅ Código HTTP **200 OK**
- ✅ Lista completa de todos los productos en la base de datos
- ✅ Cada producto incluye id, nombre, descripción, precio, stock y categoría

---

### 4. Prueba GET - Filtrar por Categoría

<img width="1420" height="1054" alt="2 - Listar por categoria" src="https://github.com/user-attachments/assets/211419f6-fa6d-4959-bf70-aceec6dc477f" />

**Descripción**: Demuestra el endpoint **GET** `/api/productos/categoria/{categoria}`:
- ✅ Código HTTP **200 OK**
- ✅ Filtra correctamente los productos por categoría específica
- ✅ Retorna solo los productos de la categoría solicitada

---

### 5. Error 404 - Producto No Encontrado

<img width="1416" height="872" alt="3 - Obtener producto ID inexistente error 404" src="https://github.com/user-attachments/assets/02f56da6-884d-451e-b102-f00f035a1f40" />

**Descripción**: Captura que demuestra el manejo de excepciones cuando se intenta obtener un producto con ID inexistente:
- ❌ Código HTTP **404 Not Found**
- ❌ Respuesta `ErrorResponse` personalizada con timestamp, statusCode, mensaje y ruta
- ✅ Validación correcta de la excepción `ProductoNotFoundException`

---

### 6. Error 400 - Validación Fallida

<img width="1148" height="1152" alt="7 - Error 400" src="https://github.com/user-attachments/assets/0464a852-b264-460c-9ba5-8e600653ddd7" />

**Descripción**: Muestra el manejo de errores de validación en POST o PUT:
- ❌ Código HTTP **400 Bad Request**
- ❌ Respuesta que indica los campos que fallaron la validación
- ✅ Validaciones aplicadas: nombre (3-100 caracteres), precio (>0.01), stock (≥0), categoría (no nula)

---

### 7. Actualizar Producto Completo (PUT)

<img width="1140" height="1218" alt="4 - Actualizar todo" src="https://github.com/user-attachments/assets/e130d05e-2e20-4ad2-9a66-14e670f6161c" />

**Descripción**: Demuestra la actualización completa de un producto usando **PUT** `/api/productos/{id}`:
- ✅ Código HTTP **200 OK**
- ✅ Se actualiza la totalidad del producto
- ✅ Retorna el producto actualizado con todos los cambios

---

### 8. Actualizar Solo el Stock (PATCH)

<img width="1430" height="1472" alt="4 - Actualizar solo stock" src="https://github.com/user-attachments/assets/2f2e2169-a573-45e2-a465-03657f8bacab" />

**Descripción**: Demuestra la actualización parcial usando **PATCH** `/api/productos/{id}/stock`:
- ✅ Código HTTP **200 OK**
- ✅ Solo se actualiza el campo stock
- ✅ Los demás campos permanecen sin cambios

---

### 9. Eliminación Exitosa (DELETE)

<img width="1144" height="830" alt="5 - eliminado exitoso" src="https://github.com/user-attachments/assets/ecf8e0cb-735b-4602-ad3b-568582978e12" />

**Descripción**: Muestra la eliminación exitosa de un producto:
- ✅ Código HTTP **204 No Content**
- ✅ El producto se elimina correctamente de la base de datos
- ✅ Comportamiento correcto sin retornar cuerpo en la respuesta

---

### 10. Error al Eliminar Producto Inexistente

<img width="1144" height="858" alt="5 - Intentar eliminar objeto eliminado (error)" src="https://github.com/user-attachments/assets/dbfca568-cb5b-42a2-87f0-409742241158" />

**Descripción**: Intento de eliminar un producto que no existe:
- ❌ Código HTTP **404 Not Found**
- ✅ Valida correctamente y retorna mensaje claro

---

### 11. Base de Datos H2 - Consola con Datos Persistidos

<img width="1578" height="884" alt="6 - Tabla Productos" src="https://github.com/user-attachments/assets/8d4831d9-5033-4ddb-b71a-5d3a86a84625" />

**Descripción**: Muestra la consola H2 con todos los datos persistidos:
- ✅ Acceso a `http://localhost:8080/h2-console`
- ✅ Tabla `productos` con estructura completa (id, nombre, descripción, precio, stock, categoria)
- ✅ Todos los registros creados y modificados durante las pruebas

---

## 🔗 Instrucciones para Acceder a Swagger UI y Consola H2

### 🔗 Acceso a Swagger UI

**Swagger UI** es una interfaz interactiva para probar todos los endpoints de la API.

**Pasos para acceder:**

1. **Asegúrate que la aplicación está corriendo**
   - Ejecuta: `mvn spring-boot:run` o presiona `Shift + F10` en IntelliJ IDEA

2. **Abre tu navegador web** y accede a:
   ```
   http://localhost:8080/swagger-ui.html
   ```

3. **Interfaz de Swagger UI:**
   - Verás todos los endpoints organizados por categorías
   - Cada endpoint muestra descripción, parámetros y códigos HTTP esperados

4. **Probar un endpoint:**
   - Click en el endpoint que deseas probar
   - Click en "Try it out"
   - Completa los parámetros o body requeridos
   - Click en "Execute"
   - Observa la respuesta en "Response body"

---

### 💾 Acceso a Consola H2

**H2 Console** permite visualizar y gestionar la base de datos en tiempo real.

**Pasos para acceder:**

1. **Asegúrate que la aplicación está corriendo**

2. **Abre tu navegador web** y accede a:
   ```
   http://localhost:8080/h2-console
   ```

3. **Credenciales de conexión:**
   - **JDBC URL**: `jdbc:h2:mem:productos`
   - **User Name**: `sa`
   - **Password**: (dejar vacío)

4. **Click en "Connect"**

5. **En la consola:**
   - Panel izquierdo: esquema de la base de datos
   - Panel superior: escribe consultas SQL
   - **Ejemplo**: `SELECT * FROM PRODUCTOS;`

6. **Verás los datos persistidos:**
   - ID, nombre, descripción, precio, stock y categoría
   - Todos los registros creados a través de la API

---

## 💭 Conclusiones Personales sobre lo Aprendido

Al trabajar en este proyecto, comprendí la importancia de la arquitectura en capas. Separar el controlador, el servicio y el repositorio hace el código mucho más fácil de mantener y entender. Al principio parecía excesivo, pero ahora veo cómo facilita agregar nuevas funcionalidades.

La validación de datos fue otro punto clave. Usar anotaciones como `@Valid` y `@NotNull` evita que lleguen datos inválidos a la base de datos. Implementar un manejador global de excepciones (`@ControllerAdvice`) fue útil para proporcionar errores consistentes al cliente.

Descubrí que Swagger UI es realmente poderoso. Documentar la API mientras desarrollas, en lugar de después, mantiene todo sincronizado. Las anotaciones `@Operation` y `@Schema` hacen que cualquiera pueda entender qué hace cada endpoint.

Lo que más me sorprendió fue lo sencillo que resulta todo cuando sigues estándares REST: usar GET, POST, PUT, PATCH y DELETE correctamente con códigos HTTP apropiados. Hace que la API sea intuitiva incluso para quienes no la conocen.

JPA y Hibernate me mostraron cómo la persistencia de datos es transparente cuando todo está bien mapeado. Ver los datos en H2 y saber que están correctamente guardados fue satisfactorio.

En conclusión, este proyecto me enseñó que desarrollar una buena API es más que hacer que funcione: se trata de hacerlo de forma profesional, documentada y mantenible.

---

## 👤 Autor del Proyecto

**Nombre**: Cristian Gonzalo Puebla  
**Legajo**: 48676
