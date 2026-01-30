# Microservicio Izipay Usuarios

Microservicio RESTful para la gestión de usuarios, desarrollado con **Spring Boot 4**, **Java 21**, **PostgreSQL** y siguiendo principios de **Clean Architecture**.

El servicio permite **crear, listar, buscar, actualizar y eliminar usuarios**, aplicando buenas prácticas de ingeniería, validaciones, manejo de errores y pruebas unitarias.

---

## 📌 Características principales

- Java 21 + Spring Boot 4
- Arquitectura limpia / hexagonal (capas bien separadas)
- Persistencia con Spring Data JPA
- PostgreSQL (Dockerizado)
- Validaciones con `@Valid` y `jakarta.validation`
- Email único (restricción en base de datos y validación a nivel servicio)
- Manejo centralizado de errores con `@ControllerAdvice`
- Documentación de API con Swagger / OpenAPI
- Pruebas unitarias con JUnit 5 y Mockito

---

## 🏗️ Arquitectura

El proyecto sigue un enfoque de **Clean Architecture**:

```
┌─────────────────────────┐
│    Controller (Infra)   │  (REST / HTTP)
└───────────┬─────────────┘
            │
┌───────────▼─────────────┐
│        Application      │  (Use cases / services)
└───────────┬─────────────┘
            │
┌───────────▼─────────────┐
│          Domain         │  (Entidades, puertos)
└───────────┬─────────────┘
            │
┌───────────▼─────────────┐
│      Infrastructure     │  (JPA, DB, adapters)
└─────────────────────────┘
```

**Principios aplicados:**
- Separación de responsabilidades
- Inversión de dependencias
- Segregación de interfaces: código desacoplado
- Abierto/Cerrado

---

## 📦 Modelo de Usuario

Campos:

- `id`: UUID (generado por el sistema)
- `firstName`: string (obligatorio)
- `lastName`: string (obligatorio)
- `email`: string (obligatorio, único)
- `status`: enum (`ACTIVE`, `INACTIVE`)
- `createdAt`: datetime
- `updatedAt`: datetime

---

## 🗄️ Base de Datos

### Tabla

```sql
CREATE TABLE users (
  id UUID PRIMARY KEY,
  first_name VARCHAR(100) NOT NULL,
  last_name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  status VARCHAR(20) NOT NULL,
  created_at TIMESTAMP NOT NULL,
  updated_at TIMESTAMP NOT NULL
);
```

---

## 🐘 PostgreSQL con Docker

### docker-compose.yml

```yaml
version: '3.8'
services:
  postgres:
    image: postgres:17.2
    container_name: users-postgres
    restart: unless-stopped
    environment:
      POSTGRES_DB: usersdb
      POSTGRES_USER: useradmin
      POSTGRES_PASSWORD: VVzXD1ZXlHZ8j5RsTZ
    ports:
      - "5432:5432"
    volumes:
      - postgres-data:/var/lib/postgresql/data
      - ./init-db.sql:/docker-entrypoint-initdb.d/init.sql

volumes:
  postgres-data:
```

### Levantar la base de datos

Ubicarse en la carpeta donde se encuentra el scrip (raíz)

Ejecutar:
```bash
docker-compose up -d
```

---

## ▶️ Ejecución del proyecto

### Requisitos

- Java 21
- Maven 3.9+
- Docker & Docker Compose

### Ejecutar localmente

```bash
mvn clean spring-boot:run
```

La aplicación estará disponible en:

```
http://localhost:8080
```

---

## 📖 Documentación Swagger

Swagger UI:

```
http://localhost:8080/swagger-ui/index.html
```
### 📸 Vista previa de la API

![Swagger UI - Users API](doc-img/swagger-ui.png)


OpenAPI:

```
http://localhost:8080/v3/api-docs
```

---

## 🔌 Endpoints

### Crear usuario

```bash
curl --location 'http://localhost:8080/users' \
--header 'Content-Type: application/json' \
--data-raw '{"firstName":"Pedro","lastName":"Sanchez","email":"pedro@test.com"}'
```

---

### Listar usuarios

```bash
curl --location 'http://localhost:8080/users'
```

---

### Obtener usuario por ID

```bash
curl --location 'http://localhost:8080/users/{id}'
```

---

### Actualizar usuario

```bash
curl --location --request PUT 'http://localhost:8080/users/{id}' \
--header 'Content-Type: application/json' \
--data-raw '{"firstName":"Juan","lastName":"Perez","email":"juan@test.com","status":"ACTIVE"}'
```

---

### Eliminar usuario

```bash
curl --location --request DELETE 'http://localhost:8080/users/{id}'
```

---

### Buscar usuario por email

```bash
curl --location 'http://localhost:8080/users/search?email=juan%40test.com'
```

---

## ❌ Manejo de Errores

Ejemplos de respuestas:

- `400 Bad Request` → Validaciones fallidas
- `404 Not Found` → Usuario no encontrado
- `201 Created` → Usuario creado correctamente

Los errores se manejan de forma centralizada usando `@ControllerAdvice`.

---

## 🧪 Pruebas Unitarias

- JUnit 5
- Mockito
- Cobertura enfocada en:
    - Casos de uso / servicios
    - Validaciones de negocio
    - Comportamiento de repositorios (mockeados)

Ejecutar pruebas:

```bash
mvn test
```

---

## 📂 Estructura del proyecto (resumen)

```
com.example.user
├── application
│   └── service
├── domain
│   ├── model
│   └── exception
├── infrastructure
│   ├── web
│   └── persistence
└── UserApplication.java
```
---

## 🪵 Logging y observabilidad

El proyecto utiliza **Logback** como framework de logging, con una configuración orientada a facilitar el debugging en desarrollo y mantener claridad en los logs de aplicación.

### Archivo `logback.xml`

```xml
<configuration>

    <property name="LOG_PATTERN" value="%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"/>

    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder>
            <pattern>${LOG_PATTERN}</pattern>
        </encoder>
    </appender>

    <springProfile name="default">
        <root level="INFO">
            <appender-ref ref="CONSOLE"/>
        </root>

        <logger name="com.example.users" level="DEBUG"/>

        <logger name="org.hibernate.SQL" level="DEBUG"/>
        <logger name="org.hibernate.orm.jdbc.bind" level="TRACE"/>
    </springProfile>


    <springProfile name="prod">
        <root level="INFO">
            <appender-ref ref="CONSOLE"/>
        </root>

        <!-- Hibernate en prod: evitar DEBUG/TRACE -->
        <logger name="org.hibernate.SQL" level="WARN"/>
        <logger name="org.hibernate.orm.jdbc.bind" level="OFF"/>
    </springProfile>

</configuration>
```

### Explicación de la configuración

- **LOG_PATTERN**: Formato de log legible y estándar, incluyendo:
    - Fecha y hora
    - Hilo de ejecución
    - Nivel de log
    - Logger origen
    - Mensaje

- **Appender CONSOLE**: Todos los logs se envían a consola.

- **Root level INFO**: El nivel global del sistema es `INFO`.

- **Logger de la aplicación (`com.example.users`) en DEBUG**:
    - Permite mayor visibilidad en la lógica de negocio y casos de uso.
    - Facilita el debugging sin afectar librerías externas.

- **Hibernate SQL en DEBUG**:
    - Muestra las sentencias SQL generadas por JPA.

- **Binding de parámetros en TRACE**:
    - Permite ver los valores reales enviados a la base de datos.
    - Útil para análisis de errores de persistencia y validaciones.

> ⚠️ En ambientes productivos se recomienda desactivar los logs `DEBUG/TRACE` de Hibernate para evitar impacto en performance y exposición de datos sensibles.


---

