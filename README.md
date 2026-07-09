# Course Service - LMS Tecsup

## 📋 Descripción

**Course Service** es un microservicio desarrollado para el **Learning Management System (LMS)** de Tecsup. Este servicio es responsable de la gestión integral de cursos en la plataforma, implementando los principios de **Clean Architecture** para garantizar mantenibilidad, escalabilidad y testabilidad.

El servicio proporciona operaciones para crear, buscar y listar cursos, con integración a PostgreSQL y validaciones robustas en el dominio.

---

## 🚀 Características Principales

- ✅ **Crear Cursos**: Crear nuevos cursos con validación de campos requeridos
- ✅ **Buscar Cursos**: Obtener cursos por ID
- ✅ **Listar Cursos**: Obtener todos los cursos disponibles
- ✅ **Publicar Cursos**: Publicar cursos existentes
- ✅ **Validaciones de Negocio**: Validaciones en el dominio (name, instructor, status requeridos)
- ✅ **Clean Architecture**: Separación clara de responsabilidades (Domain, Application, Infrastructure)
- ✅ **Base de Datos PostgreSQL**: Persistencia robusta y escalable
- ✅ **Migraciones Flyway**: Control de versiones de esquema de base de datos
- ✅ **API RESTful**: Endpoints bien definidos
- ✅ **Manejo de Excepciones Centralizado**: GlobalExceptionHandler para gestión de errores
- ✅ **Proyecto Microservicios**: Diseñado para operar en arquitectura de microservicios

---

## 🛠️ Stack Tecnológico

| Componente | Versión | Descripción |
|-----------|---------|------------|
| **Java** | 17 | Lenguaje de programación |
| **Spring Boot** | 3.5.16 | Framework base para aplicaciones Java |
| **Spring Data JPA** | - | Abstracción para acceso a datos |
| **PostgreSQL** | 12+ | Sistema de gestión de base de datos |
| **Flyway** | Latest | Control de versiones de base de datos |
| **Lombok** | Latest | Generación automática de código boilerplate |
| **Maven** | 3.6+ | Gestor de dependencias y construcción |

---

## 🏗️ Arquitectura

El proyecto implementa **Clean Architecture** con tres capas principales:

```
src/main/java/pe/tecsup/project/lms/course_service/
├── domain/                          # Capa de Dominio (Lógica de Negocio)
│   ├── model/
│   │   └── Course.java              # Entidad de dominio con validaciones
│   └── repository/
│       └── CourseRepository.java     # Interfaz del repositorio (Contrato)
│
├── application/                     # Capa de Aplicación (Casos de Uso)
│   ├── usecases/
│   │   ├── CreateCourseUseCase.java       # Interfaz - Caso de uso crear
│   │   ├── FindCourseByIdUseCase.java     # Interfaz - Caso de uso buscar
│   │   └── GetAllCoursesUseCase.java      # Interfaz - Caso de uso listar todos
│   ├── CreateCourseUseCaseImpl.java        # Implementación - Crear
│   ├── FindCourseByIdUseCaseImpl.java      # Implementación - Buscar
│   └── GetAllCoursesUseCaseImpl.java       # Implementación - Listar todos
│
└── infrastructure/                  # Capa de Infraestructura
    ├── config/
    │   └── BeanConfiguration.java    # Configuración de Spring Beans
    ├── web/
    │   ├── controller/
    │   │   ├── CourseController.java  # Controlador REST
    │   │   ├── GlobalExceptionHandler.java # Manejador centralizado de excepciones
    │   │   └── exception/
    │   │       └── ErrorResponse.java  # Respuesta de error
    │   └── dto/
    │       ├── request/
    │       │   └── CourseRequest.java  # DTO para request (name, instructor, status, price)
    │       └── response/
    │           ├── CourseResponse.java # DTO para response (Crear, Buscar)
    │           └── PublishResponse.java # DTO para response (Publicar)
    └── persistence/
        ├── entity/
        │   └── CourseEntity.java      # Entidad JPA (modelo de BD)
        ├── repository/
        │   └── CourseJpaRepository.java # Repositorio JPA (Spring Data)
        ├── adapter/
        │   └── CourseRepositoryAdapter.java # Adaptador (implementa CourseRepository)
        └── mapper/
            └── CourseMapper.java      # Mapeo entre modelos (Entity ↔ Domain)
```

### Explicación de Capas

- **Domain (Dominio)**: Contiene la lógica de negocio pura, sin dependencias externas. Define la entidad `Course` con validaciones (name, instructor, status son requeridos) y reglas de negocio.

- **Application (Aplicación)**: Implementa los dos casos de uso: crear cursos y buscar cursos por ID. Coordina entre el dominio e infraestructura.

- **Infrastructure (Infraestructura)**: Maneja detalles técnicos: persistencia en PostgreSQL, APIs HTTP REST, configuración de Spring Beans, y manejo centralizado de excepciones.

---

## 📋 Requisitos Previos

- **Java 17** o superior
- **Maven 3.6** o superior
- **PostgreSQL 12** o superior
- **Git** (opcional, para control de versiones)

---

## ⚙️ Instalación y Configuración

### 1. Clonar el Repositorio

```bash
git clone https://github.com/LennCv93/course-service.git
cd course-service
```

### 2. Configurar Base de Datos PostgreSQL

Asegúrate de tener PostgreSQL en ejecución. Por defecto, el servicio espera:

- **Base de datos**: `course_service`
- **Usuario**: `homestead`
- **Contraseña**: `secret`
- **Host**: `localhost`
- **Puerto**: `5432`

Para cambiar estas credenciales, edita el archivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/course_service
spring.datasource.username=homestead
spring.datasource.password=secret
```

### 3. Compilar el Proyecto

```bash
./mvnw clean install
```

O en Windows:

```bash
mvnw.cmd clean install
```

---

## 🚀 Cómo Ejecutar

### Ejecución Local

```bash
./mvnw spring-boot:run
```

El servicio se iniciará en `http://localhost:8080`

### Construcción de JAR

```bash
./mvnw clean package
java -jar target/course-service-0.0.1-SNAPSHOT.jar
```

---

## 📡 API Endpoints

### Base URL
```
http://localhost:8080/api/courses
```

### 1. Crear Curso

**POST** `/api/courses`

**Request Body:**
```json
{
  "name": "Arquitectura de Software",
  "instructor": "Ing. Juan Pérez",
  "status": "ACTIVE",
  "price": 299.99
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "Arquitectura de Software",
  "instructor": "Ing. Juan Pérez",
  "status": "ACTIVE",
  "price": 299.99,
  "created_at": "2026-07-08T17:51:00",
  "updated_at": "2026-07-08T17:51:00"
}
```

**Posibles Errores:**
- `400 Bad Request`: Campo `name`, `instructor` o `status` vacío o nulo
  ```json
  {
    "status": 400,
    "message": "name is required",
    "timestamp": 1720000000000
  }
  ```
- `500 Internal Server Error`: Error del servidor

### 2. Obtener Curso por ID

**GET** `/api/courses/{id}`

**Parámetros:**
- `id` (path): ID del curso (número entero)

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "Arquitectura de Software",
  "instructor": "Ing. Juan Pérez",
  "status": "ACTIVE",
  "price": 299.99,
  "created_at": "2026-07-08T17:51:00",
  "updated_at": "2026-07-08T17:51:00"
}
```

**Posibles Errores:**
- `500 Internal Server Error`: Error al buscar el curso

### 3. Obtener Todos los Cursos

**GET** `/api/courses`

**Response (200 OK):**
```json
{
  "courses": [
    {
      "id": 1,
      "name": "Arquitectura de Software",
      "instructor": "Ing. Juan Pérez",
      "status": "ACTIVE",
      "price": 299.99,
      "created_at": "2026-07-08T17:51:00",
      "updated_at": "2026-07-08T17:51:00"
    },
    {
      "id": 2,
      "name": "Programación en Java",
      "instructor": "Ing. María García",
      "status": "ACTIVE",
      "price": 199.99,
      "created_at": "2026-07-08T17:52:00",
      "updated_at": "2026-07-08T17:52:00"
    }
  ]
}
```

**Posibles Errores:**
- `500 Internal Server Error`: Error al obtener los cursos

### 4. Publicar Curso

**POST** `/api/courses/{id}/publish`

**Parámetros:**
- `id` (path): ID del curso a publicar (número entero)

**Response (200 OK):**
```json
{
  "status": "Ok"
}
```

**Posibles Errores:**
- `500 Internal Server Error`: Error al buscar o publicar el curso

---

## 🗄️ Estructura de Base de Datos

### Tabla: `courses`

```sql
CREATE TABLE courses (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    instructor VARCHAR(255) NOT NULL,
    status VARCHAR(100) NOT NULL,
    price DECIMAL(16,2) NOT NULL,
    created_at TIMESTAMP(6) without TIME ZONE DEFAULT now(),
    updated_at TIMESTAMP(6) without TIME ZONE DEFAULT now()
);
```

**Columnas:**
- `id`: Identificador único (generado automáticamente)
- `name`: Nombre del curso (requerido)
- `instructor`: Nombre del instructor (requerido)
- `status`: Estado del curso - ACTIVE, INACTIVE, etc. (requerido)
- `price`: Precio del curso en formato DECIMAL(16,2) (requerido)
- `created_at`: Marca de tiempo de creación (por defecto ahora)
- `updated_at`: Marca de tiempo de última actualización (por defecto ahora)

### Migraciones de Base de Datos

Las migraciones se gestionan automáticamente con **Flyway**. Los archivos de migración se encuentran en:

```
src/main/resources/db/migration/
```

**Migraciones actuales:**
- `V1__create_courses_table.sql` - Crea la tabla courses

---

## 📦 Dependencias Principales

```xml
<!-- Spring Boot Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- Spring Data JPA -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- PostgreSQL Driver -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>

<!-- Flyway for Database Migrations -->
<dependency>
    <groupId>org.flywaydb</groupId>
    <artifactId>flyway-core</artifactId>
</dependency>

<!-- Flyway PostgreSQL Support -->
<dependency>
    <groupId>org.flywaydb</groupId>
    <artifactId>flyway-database-postgresql</artifactId>
</dependency>

<!-- Lombok for Boilerplate -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
</dependency>

<!-- SLF4J Logging (incluido en spring-boot-starter-web) -->
<!-- Proporciona logger mediante anotación @Slf4j de Lombok -->

<!-- Spring Boot Test -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-test</artifactId>
    <scope>test</scope>
</dependency>
```

---

## 🔄 Flujo de Operaciones - Crear Curso

```
HTTP POST /api/courses
    ↓
CourseController.createCourse()
    ↓
CourseRequest (DTO con nombre, instructor, status, price)
    ↓
CreateCourseUseCase.execute()
    ↓
Course.create() (Validaciones en el dominio)
    ↓
CourseRepositoryAdapter.save()
    ↓
CourseJpaRepository.save()
    ↓
CourseEntity
    ↓
PostgreSQL (Table: courses)
    ↓
Course Domain Model
    ↓
CourseResponse (DTO)
    ↓
HTTP 200 OK
```

---

## 🔄 Flujo de Operaciones - Obtener Todos los Cursos

```
HTTP GET /api/courses
    ↓
CourseController.getCourses()
    ↓
GetAllCoursesUseCase.getCourses()
    ↓
CourseRepositoryAdapter.getCourses()
    ↓
CourseJpaRepository.findAll()
    ↓
PostgreSQL (Query: SELECT * FROM courses)
    ↓
List<CourseEntity>
    ↓
CourseMapper.toDomain() (para cada entity)
    ↓
List<Course>
    ↓
AllCoursesResponse (DTO con lista de CourseResponse)
    ↓
HTTP 200 OK
```

---

## 🔄 Flujo de Operaciones - Buscar Curso

```
HTTP GET /api/courses/{id}
    ↓
CourseController.findCourse(id)
    ↓
FindCourseByIdUseCase.execute(id)
    ↓
CourseRepositoryAdapter.findById(id)
    ↓
CourseJpaRepository.findById(id)
    ↓
PostgreSQL (Query: SELECT * FROM courses WHERE id = ?)
    ↓
CourseEntity
    ↓
CourseMapper.toDomain()
    ↓
Course Domain Model
    ↓
CourseResponse (DTO)
    ↓
HTTP 200 OK
```

---

## 🔄 Flujo de Operaciones - Publicar Curso

```
HTTP POST /api/courses/{id}/publish
    ↓
CourseController.publish(id)
    ↓
log.info("Publish course: {}", course.name)  [Logger - Slf4j]
    ↓
FindCourseByIdUseCase.execute(id)
    ↓
CourseRepositoryAdapter.findById(id)
    ↓
CourseJpaRepository.findById(id)
    ↓
PostgreSQL (Query: SELECT * FROM courses WHERE id = ?)
    ↓
Course Domain Model
    ↓
PublishResponse (DTO - status: "Ok")
    ↓
HTTP 200 OK
```

---

## ✅ Testing

Para ejecutar los tests:

```bash
./mvnw test
```

---

## 📊 Logging

El proyecto utiliza **SLF4J con Logback** para logging centralizado.

**Configuración**: La anotación `@Slf4j` de Lombok proporciona un logger automático en las clases.

**Ejemplo de uso en CourseController**:
```java
log.info("Publish course: {}", course.name);
```

Esto genera logs en el formato:
```
INFO pe.tecsup.project.lms.course_service.infrastructure.web.controller.CourseController - Publish course: Arquitectura de Software
```

---

## 🤝 Integración con Microservicios

Este servicio está diseñado para ser parte de una arquitectura de microservicios. Para integrarlo:

1. **Service Discovery**: Registra el servicio en tu service discovery (Consul, Eureka, etc.)
2. **API Gateway**: Expón los endpoints a través de un API Gateway
3. **Communication**: Usa el puerto configurado (8080 por defecto)
4. **Health Check**: Implementa un endpoint `/actuator/health` (agregar actuator si es necesario)

---

## 📝 Variables de Entorno

Se pueden sobrescribir las propiedades mediante variables de entorno:

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://db-host:5432/course_service
export SPRING_DATASOURCE_USERNAME=user
export SPRING_DATASOURCE_PASSWORD=password
export SERVER_PORT=8080
```

---

## 🐛 Troubleshooting

### Error: `Connection refused` en PostgreSQL

**Solución**: Verifica que PostgreSQL esté en ejecución y que las credenciales en `application.properties` sean correctas.

### Error: `Database creation failed`

**Solución**: Asegúrate de que el usuario de PostgreSQL tiene permisos para crear bases de datos y que la base de datos `course_service` no existe (Flyway creará automáticamente si no existe).

### Error: `Table courses already exists`

**Solución**: Esto indica que Flyway intentó ejecutar una migración ya aplicada. Verifica el estado de la tabla `flyway_schema_history` en PostgreSQL.

### Error: `name is required` o `instructor is required` o `status is required`

**Solución**: Asegúrate de que los campos name, instructor y status tienen valores no vacíos en la solicitud POST al crear un curso.

---

## 📚 Documentación Adicional

Para más información sobre los componentes individuales, consulta:

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Flyway](https://flywaydb.org/)
- [PostgreSQL](https://www.postgresql.org/docs/)

---

## 📄 Licencia

Este proyecto es parte del programa de Tecsup. Todos los derechos reservados.

---

## 👨‍💻 Autor

- **Nombre**: Lennin Cubas
- **Repositorio**: [LennCv93/course-service](https://github.com/LennCv93/course-service)

---

## 🗺️ Roadmap Futuro

- [x] ✅ Agregar endpoint para publicar cursos (PublishCourseUseCase)
- [x] ✅ Agregar endpoint para listar todos los cursos (GetAllCoursesUseCase)
- [ ] Agregar endpoint para actualizar cursos (UpdateCourseUseCase)
- [ ] Agregar endpoint para eliminar cursos (DeleteCourseUseCase)
- [ ] Implementar búsqueda y filtrado avanzado
- [ ] Agregar autenticación y autorización
- [ ] Agregar validaciones más robustas (validar formato de email, longitud mínima)
- [ ] Implementar logging centralizado
- [ ] Agregar tests unitarios e integración
- [ ] Documentación con OpenAPI/Swagger
- [ ] Implementar circuit breaker para llamadas a otros servicios
- [ ] Agregar métricas y monitoreo
- [ ] Integración con otros microservicios (User Service, Enrollment Service)

---

## 📞 Soporte

Para reportar issues o sugerencias, abre un issue en el repositorio de GitHub.

---

**Última actualización**: Julio 2026
