#  Sistema de Gestión de Parqueadero

Aplicación web desarrollada con **Spring Boot 3**, **Spring Security**, **JPA/Hibernate** y **Thymeleaf** para la gestión de entradas y salidas de un parqueadero.

---

##  Roles y permisos

| Rol | Permisos |
|---|---|
| **ADMINISTRADOR** | Crear, editar, eliminar y ver todos los vehículos |
| **ACOMODADOR** | Ver vehículos activos y actualizar ubicaciones |
| **CLIENTE** | Solo visualización (lectura) |

---

##  Tecnologías

- Java 17
- Spring Boot 3.2.5
- Spring Security 6
- Spring Data JPA + Hibernate
- MySQL 8
- Thymeleaf + Thymeleaf Extras Spring Security 6
- SpringDoc OpenAPI (Swagger UI)
- Bootstrap 5.3 (CDN)
- Lombok

---

##  Cómo ejecutar

### 1. Crear la base de datos

```sql
-- En MySQL Workbench o consola MySQL:
source database.sql
```

O manualmente:
```sql
CREATE DATABASE parqueadero_db CHARACTER SET utf8mb4;
```

### 2. Configurar credenciales de MySQL

Editar `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/parqueadero_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD
```

### 3. Ejecutar el proyecto

En Eclipse:
- Click derecho en `ParqueaderoApplication.java`
- `Run As → Spring Boot App`

O con Maven:
```bash
mvn spring-boot:run
```

### 4. Acceder a la aplicación

| Recurso | URL |
|---|---|
| Login | http://localhost:8080/login |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| API Docs | http://localhost:8080/api-docs |

---

## Usuarios de prueba

| Usuario | Contraseña | Rol |
|---|---|---|
| `admin` | `admin123` | ADMINISTRADOR |
| `acomodador1` | `acomo123` | ACOMODADOR |
| `cliente1` | `cliente123` | CLIENTE |

> Los usuarios se crean automáticamente al iniciar la app (si la BD está vacía) gracias al `DataInitializer`.

---

## Estructura del proyecto

```
src/main/java/com/parqueadero/
├── ParqueaderoApplication.java
├── config/
│   ├── DataInitializer.java       ← Datos iniciales
│   ├── SecurityConfig.java        ← Spring Security
│   └── SwaggerConfig.java         ← OpenAPI
├── controller/
│   ├── AuthController.java        ← Login / Logout
│   ├── AdminController.java       ← CRUD completo
│   ├── AcomodadorController.java  ← Ver + editar ubicación
│   ├── ClienteController.java     ← Solo lectura
│   └── ApiController.java         ← REST API (Swagger)
├── entity/
│   ├── Rol.java
│   ├── Usuario.java
│   ├── TipoVehiculo.java
│   └── Vehiculo.java
├── repository/
│   ├── UsuarioRepository.java
│   ├── TipoVehiculoRepository.java
│   └── VehiculoRepository.java
├── security/
│   └── CustomUserDetailsService.java
└── service/
    ├── UsuarioService.java
    ├── TipoVehiculoService.java
    └── VehiculoService.java

src/main/resources/
├── application.properties
├── static/
│   ├── css/styles.css
│   └── js/app.js
└── templates/
    ├── auth/login.html
    ├── fragments/navbar.html
    ├── admin/
    │   ├── dashboard.html
    │   ├── vehiculos.html
    │   ├── vehiculo-form.html
    │   └── vehiculo-editar.html
    ├── acomodador/
    │   ├── dashboard.html
    │   ├── vehiculos.html
    │   └── editar-ubicacion.html
    ├── cliente/
    │   ├── dashboard.html
    │   └── vehiculos.html
    └── error/
        └── acceso-denegado.html
```

---

## 🔗 Endpoints REST (Swagger)

| Método | Endpoint | Descripción | Rol |
|---|---|---|---|
| GET | `/api/vehiculos` | Listar todos | Todos |
| GET | `/api/vehiculos/activos` | Solo en parqueadero | Todos |
| GET | `/api/vehiculos/{id}` | Detalle | Todos |
| POST | `/api/vehiculos` | Registrar entrada | ADMIN |
| POST | `/api/vehiculos/{id}/salida` | Registrar salida | ADMIN |
| PUT | `/api/vehiculos/{id}` | Actualizar completo | ADMIN |
| PATCH | `/api/vehiculos/{id}/ubicacion` | Solo ubicación | ADMIN, ACOMODADOR |
| DELETE | `/api/vehiculos/{id}` | Eliminar | ADMIN |
| GET | `/api/tipos-vehiculo` | Listar tipos | Todos |
| POST | `/api/tipos-vehiculo` | Crear tipo | ADMIN |
| DELETE | `/api/tipos-vehiculo/{id}` | Eliminar tipo | ADMIN |

---

## 📌 Notas importantes

- `spring.jpa.hibernate.ddl-auto=update` → Hibernate crea/actualiza las tablas automáticamente.
- Los datos iniciales (usuarios y tipos de vehículo) se insertan solo si las tablas están vacías.
- El acceso a rutas no autorizadas muestra la vista `/acceso-denegado` personalizada.
