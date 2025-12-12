# Service Triaje - Sistema de Gestión de Turnos Hospitalarios

Sistema de triaje médico que permite buscar hospitales con turnos disponibles según la especialidad médica requerida y el nivel de urgencia del paciente.

## 📋 Descripción

Este proyecto usa Quarkus, Java Framework supersónico y subatómico, junto con PostgreSQL para gestionar la asignación inteligente de turnos médicos basándose en:

- **Especialidad médica** requerida
- **Nivel de urgencia** del paciente:
  - **GRAVE**: Turnos lo más pronto posible (hasta 24h)
  - **MEDIA**: Turnos hasta 24 horas
  - **BAJA**: Turnos mayores a 24 horas

## 🏗️ Arquitectura de Base de Datos

```
Hospital (1) ─────→ (N) Especialidad (1) ─────→ (N) Turno
```

### Modelo de Datos:

- **Hospital**: Información del centro médico (nombre, dirección, teléfono)
- **Especialidad**: Especialidades médicas ofrecidas por cada hospital
- **Turno**: Turnos disponibles para cada especialidad con fecha/hora y profesional asignado

## 🚀 Inicio Rápido

### Prerequisitos

- Java 21+
- Maven 3.8+
- Docker y Docker Compose

### Iniciar el proyecto (Windows)

```cmd
start.bat
```

Este script automáticamente:
1. Levanta la base de datos PostgreSQL en Docker
2. Espera a que PostgreSQL esté listo
3. Inicia la aplicación Quarkus en modo desarrollo

### Detener el proyecto

```cmd
stop.bat
```

## 📡 API Endpoints

### Buscar Hospitales Disponibles

**GET** `/api/triaje/hospitales-disponibles`

**Query Parameters:**
- `especialidad` (String, requerido): Nombre de la especialidad médica
  - Ejemplos: Cardiologia, Pediatria, Traumatologia, Neurologia, Dermatologia
- `nivelUrgencia` (String, requerido): Nivel de urgencia del paciente
  - Valores: `BAJA`, `MEDIA`, `GRAVE`

**Ejemplo de Request:**
```
GET http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Cardiologia&nivelUrgencia=GRAVE
```

**Ejemplo de Response:**
```json
[
  {
    "hospitalId": 3,
    "nombreHospital": "Clínica Santa María",
    "direccion": "Av. Libertador 890, Ciudad",
    "telefono": "+54 11 4567-8902",
    "especialidad": "Cardiologia",
    "turnosDisponibles": [
      {
        "id": 31,
        "fechaHora": "2025-12-11T15:30:00",
        "profesional": "Dr. Alberto Mendoza",
        "horasHastaDisponibilidad": 0
      },
      {
        "id": 32,
        "fechaHora": "2025-12-11T20:00:00",
        "profesional": "Dra. Gabriela Silva",
        "horasHastaDisponibilidad": 5
      }
    ]
  }
]
```

### Health Check

**GET** `/api/triaje/health`

Verifica que el servicio esté funcionando correctamente.

## 🧪 Ejemplos de Uso

### Urgencia Grave (Cardiología)
```bash
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Cardiologia&nivelUrgencia=GRAVE"
```

### Urgencia Media (Pediatría)
```bash
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Pediatria&nivelUrgencia=MEDIA"
```

### Urgencia Baja (Dermatología)
```bash
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Dermatologia&nivelUrgencia=BAJA"
```

## 🗄️ Base de Datos

### Conectarse a PostgreSQL

```bash
docker exec -it triaje-postgres psql -U triaje_user -d triaje_db
```

### Datos Pre-cargados

El sistema viene con datos de ejemplo:
- 4 Hospitales
- 10 Especialidades distribuidas entre los hospitales
- Múltiples turnos disponibles con diferentes horarios

## Running the application in dev mode

You can run your application in dev mode that enables live coding using:

```shell script
./mvnw quarkus:dev
```

> **_NOTE:_**  Quarkus now ships with a Dev UI, which is available in dev mode only at <http://localhost:8080/q/dev/>.

## Packaging and running the application

The application can be packaged using:

```shell script
./mvnw package
```

It produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory.
Be aware that it’s not an _über-jar_ as the dependencies are copied into the `target/quarkus-app/lib/` directory.

The application is now runnable using `java -jar target/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:

```shell script
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

The application, packaged as an _über-jar_, is now runnable using `java -jar target/*-runner.jar`.

## Creating a native executable

You can create a native executable using:

```shell script
./mvnw package -Dnative
```

Or, if you don't have GraalVM installed, you can run the native executable build in a container using:

```shell script
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

You can then execute your native executable with: `./target/service-triaje-1.0.0-SNAPSHOT-runner`

If you want to learn more about building native executables, please consult <https://quarkus.io/guides/maven-tooling>.

## Related Guides

- REST ([guide](https://quarkus.io/guides/rest)): A Jakarta REST implementation utilizing build time processing and Vert.x. This extension is not compatible with the quarkus-resteasy extension, or any of the extensions that depend on it.
- REST Jackson ([guide](https://quarkus.io/guides/rest#json-serialisation)): Jackson serialization support for Quarkus REST. This extension is not compatible with the quarkus-resteasy extension, or any of the extensions that depend on it
- Hibernate ORM with Panache ([guide](https://quarkus.io/guides/hibernate-orm-panache)): Simplify your persistence code for Hibernate ORM via the active record or the repository pattern
- JDBC Driver - PostgreSQL ([guide](https://quarkus.io/guides/datasource)): Connect to the PostgreSQL database via JDBC

## Provided Code

### Hibernate ORM

Create your first JPA entity

[Related guide section...](https://quarkus.io/guides/hibernate-orm)

[Related Hibernate with Panache section...](https://quarkus.io/guides/hibernate-orm-panache)


### REST

Easily start your REST Web Services

[Related guide section...](https://quarkus.io/guides/getting-started-reactive#reactive-jax-rs-resources)
