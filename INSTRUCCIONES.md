# 🏥 Sistema de Triaje - Instrucciones de Uso

## 📋 Descripción del Proyecto

Sistema de gestión de turnos hospitalarios con filtrado inteligente según especialidad médica y nivel de urgencia del paciente.

## 🚀 Inicio Rápido

### 1. Levantar la Base de Datos PostgreSQL

```cmd
docker-compose up -d
```

Esto levantará un contenedor de PostgreSQL con las siguientes credenciales:
- **Host**: localhost:5432
- **Base de datos**: triaje_db
- **Usuario**: triaje_user
- **Contraseña**: triaje_password

### 2. Iniciar la Aplicación

Ejecuta el script:
```cmd
start.bat
```

O manualmente con Maven:
```cmd
mvnw.cmd quarkus:dev
```

La aplicación estará disponible en: **http://localhost:8080**

### 3. Detener los Servicios

```cmd
stop.bat
```

## 📡 Uso de la API

### Endpoint Principal

**GET** `/api/triaje/hospitales-disponibles`

**Parámetros Query:**
- `especialidad` (requerido): Nombre de la especialidad médica
- `nivelUrgencia` (requerido): BAJA | MEDIA | GRAVE

### Lógica de Filtrado por Urgencia

- **GRAVE**: Muestra turnos disponibles lo más pronto posible (hasta 24 horas)
- **MEDIA**: Muestra turnos hasta 24 horas
- **BAJA**: Muestra turnos mayores a 24 horas

### Ejemplos de Uso

#### Ejemplo 1: Urgencia Grave - Cardiología
```bash
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Cardiologia&nivelUrgencia=GRAVE"
```

**Respuesta:**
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
  },
  {
    "hospitalId": 2,
    "nombreHospital": "Hospital San José",
    "direccion": "Calle Secundaria 567, Ciudad",
    "telefono": "+54 11 4567-8901",
    "especialidad": "Cardiologia",
    "turnosDisponibles": [
      {
        "id": 15,
        "fechaHora": "2025-12-11T16:00:00",
        "profesional": "Dr. Miguel Sánchez",
        "horasHastaDisponibilidad": 1
      }
    ]
  }
]
```

#### Ejemplo 2: Urgencia Media - Pediatría
```bash
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Pediatria&nivelUrgencia=MEDIA"
```

#### Ejemplo 3: Urgencia Baja - Dermatología
```bash
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Dermatologia&nivelUrgencia=BAJA"
```

#### Ejemplo 4: Health Check
```bash
curl "http://localhost:8080/api/triaje/health"
```

**Respuesta:**
```json
{
  "status": "UP",
  "service": "Triaje Service"
}
```

## 🗄️ Especialidades Disponibles

El sistema viene precargado con las siguientes especialidades:

- **Cardiologia**: Hospital Central, Hospital San José, Clínica Santa María
- **Pediatria**: Hospital Central, Clínica Santa María
- **Traumatologia**: Hospital Central, Hospital Universitario
- **Neurologia**: Hospital San José, Hospital Universitario
- **Dermatologia**: Clínica Santa María

## 🏗️ Estructura de la Base de Datos

```
Hospital (1) ───→ (N) Especialidad (1) ───→ (N) Turno
```

### Tablas:

1. **hospitales**
   - id (PK)
   - nombre
   - direccion
   - telefono

2. **especialidades**
   - id (PK)
   - nombre
   - descripcion
   - hospital_id (FK)

3. **turnos**
   - id (PK)
   - fecha_hora
   - disponible
   - profesional
   - especialidad_id (FK)

## 🔧 Conectarse a PostgreSQL

### Desde la línea de comandos:
```bash
docker exec -it triaje-postgres psql -U triaje_user -d triaje_db
```

### Consultas útiles:
```sql
-- Ver todos los hospitales
SELECT * FROM hospitales;

-- Ver especialidades por hospital
SELECT h.nombre as hospital, e.nombre as especialidad
FROM hospitales h
JOIN especialidades e ON h.id = e.hospital_id;

-- Ver turnos disponibles de una especialidad
SELECT h.nombre as hospital, t.fecha_hora, t.profesional, t.disponible
FROM turnos t
JOIN especialidades e ON t.especialidad_id = e.id
JOIN hospitales h ON e.hospital_id = h.id
WHERE e.nombre = 'Cardiologia' AND t.disponible = true
ORDER BY t.fecha_hora;
```

## 🛠️ Tecnologías Utilizadas

- **Framework**: Quarkus 3.30.3
- **Java**: 21
- **Base de Datos**: PostgreSQL 15
- **ORM**: Hibernate ORM con Panache
- **Servidor Web**: RESTEasy Reactive
- **Serialización**: Jackson
- **Contenedores**: Docker y Docker Compose

## 📁 Estructura del Proyecto

```
service-triaje/
├── src/main/java/com/triaje/service/ia/
│   ├── dtos/
│   │   ├── HospitalDisponibleDTO.java
│   │   ├── TurnoDTO.java
│   │   └── NivelUrgencia.java
│   ├── entities/
│   │   ├── Hospital.java
│   │   ├── Especialidad.java
│   │   └── Turno.java
│   ├── repositories/
│   │   └── EspecialidadRepository.java
│   ├── service/
│   │   └── TriajeService.java
│   └── resources/
│       └── TriajeResource.java
├── src/main/resources/
│   ├── application.properties
│   └── import.sql
├── docker-compose.yml
├── start.bat
└── stop.bat
```

## 🧪 Pruebas

### Probar con diferentes niveles de urgencia:

1. **GRAVE** - Casos de emergencia (turnos inmediatos)
2. **MEDIA** - Casos urgentes (turnos en el día)
3. **BAJA** - Casos no urgentes (turnos programados)

### Comandos de prueba rápidos:

```cmd
# Cardiología - Urgencia Grave
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Cardiologia&nivelUrgencia=GRAVE"

# Pediatría - Urgencia Media
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Pediatria&nivelUrgencia=MEDIA"

# Traumatología - Urgencia Grave
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Traumatologia&nivelUrgencia=GRAVE"

# Neurología - Urgencia Media
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Neurologia&nivelUrgencia=MEDIA"

# Dermatología - Urgencia Baja
curl "http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Dermatologia&nivelUrgencia=BAJA"
```

## 📝 Notas Importantes

1. **Datos de Prueba**: La base de datos se recrea cada vez que se inicia la aplicación (drop-and-create)
2. **Fechas Dinámicas**: Los turnos se generan con fechas relativas a la hora actual
3. **Ordenamiento**: Los resultados se ordenan por fecha/hora más cercana
4. **Filtrado**: Solo se muestran turnos disponibles (disponible = true)

## 🐛 Troubleshooting

### La aplicación no inicia
- Verifica que PostgreSQL esté corriendo: `docker ps`
- Revisa los logs: `docker logs triaje-postgres`

### Error de conexión a la base de datos
- Verifica que el puerto 5432 no esté ocupado
- Reinicia el contenedor: `docker-compose restart`

### Puerto 8080 ocupado
- Cambia el puerto en `application.properties`: `quarkus.http.port=8081`

## 📞 Soporte

Para problemas o sugerencias, revisa los logs de la aplicación en la consola donde ejecutaste `start.bat`.

