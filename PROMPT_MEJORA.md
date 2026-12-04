# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/infrastructure/web/ReservationController.java` — La pieza p2 (Definición de contratos REST, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Junior L2

### Brecha de conocimiento
Construir un servicio REST con pruebas unitarias

### Reto
- Tema: API REST de reservas de salas
- Seniority: junior-l2
- Tipo: practical
- Título: Desarrollo de API REST para reservas de salas
- Tiempo estimado: 8 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Definición de endpoints y modelo de datos — objetivo: Definir los endpoints necesarios y el modelo de datos para las reservas de salas. — entregable (NO resolver): Archivo de modelo de dominio (Reservation.java) y archivo de contrato de API (ReservationController.java con anotaciones de endpoints)
- Fase 2: Implementación de la lógica de negocio — objetivo: Implementar la lógica de negocio para las reservas de salas, incluyendo validaciones y manejo de errores. — entregable (NO resolver): Código fuente que implementa la lógica de negocio para las reservas de salas, incluyendo validaciones y manejo de errores.
- Fase 3: Pruebas unitarias — objetivo: Escribir pruebas unitarias para la lógica de negocio implementada. — entregable (NO resolver): Código fuente que incluye pruebas unitarias para la lógica de negocio implementada.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
        </dependency>
        <dependency>
            <groupId>jakarta.persistence</groupId>
            <artifactId>jakarta.persistence-api</artifactId>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/domain/Reservation.java ===
package domain;

import java.time.LocalDateTime;
import java.util.Objects;

public record Reservation(
    Long id,
    String roomId,
    String userId,
    LocalDateTime startTime,
    LocalDateTime endTime,
    int attendeesCount
) {
    public Reservation {
        Objects.requireNonNull(roomId, "Room ID cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(startTime, "Start time cannot be null");
        Objects.requireNonNull(endTime, "End time cannot be null");

        if (attendeesCount <= 0 || attendeesCount > 10) {
            throw new IllegalArgumentException("Attendees count must be between 1 and 10");
        }

        if (startTime.isAfter(endTime) || startTime.isEqual(endTime)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }
    }

    public boolean overlapsWith(Reservation other) {
        return this.startTime.isBefore(other.endTime) && other.startTime.isBefore(this.endTime);
    }
}

// === ARCHIVO: src/main/java/domain/ConflictException.java ===
package domain;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Se lanza cuando una reserva de sala entra en conflicto: por solapamiento
 * de horario o por superar la capacidad maxima de la sala.
 */
public class ConflictException extends RuntimeException {

    private final String roomId;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;

    public ConflictException(String roomId, LocalDateTime startTime, LocalDateTime endTime) {
        super(String.format("Room %s is already reserved from %s to %s", roomId, startTime, endTime));
        this.roomId = Objects.requireNonNull(roomId, "Room ID cannot be null");
        this.startTime = Objects.requireNonNull(startTime, "Start time cannot be null");
        this.endTime = Objects.requireNonNull(endTime, "End time cannot be null");
    }

    public ConflictException(String roomId, int maxCapacity) {
        super(String.format("Room %s exceeds maximum capacity of %d attendees", roomId, maxCapacity));
        this.roomId = Objects.requireNonNull(roomId, "Room ID cannot be null");
        this.startTime = null;
        this.endTime = null;
    }

    public String getRoomId() {
        return roomId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    /** Indica si el conflicto fue por solapamiento de horario. */
    public boolean isTimeConflict() {
        return startTime != null && endTime != null;
    }

    /** Indica si el conflicto fue por superar la capacidad maxima. */
    public boolean isCapacityConflict() {
        return !isTimeConflict();
    }
}

// === ARCHIVO: src/main/java/application/ReservationService.java ===
package application;

import domain.ConflictException;
import domain.Reservation;
import infrastructure.persistence.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = Objects.requireNonNull(reservationRepository, "ReservationRepository cannot be null");
    }

    @Transactional
    public Reservation createReservation(Reservation reservation) {
        validateRoomCapacity(reservation);
        checkForConflicts(reservation);
        return reservationRepository.save(reservation);
    }

    private void validateRoomCapacity(Reservation reservation) {
        if (reservation.attendeesCount() > 10) {
            throw new ConflictException(reservation.roomId(), 10);
        }
    }

    private void checkForConflicts(Reservation newReservation) {
        List<Reservation> existingReservations = reservationRepository.findByRoomId(newReservation.roomId());

        existingReservations.forEach(existing -> {
            if (newReservation.overlapsWith(existing)) {
                throw new ConflictException(
                    newReservation.roomId(),
                    existing.startTime(),
                    existing.endTime()
                );
            }
        });
    }

    public List<Reservation> getReservationsByRoom(String roomId) {
        return reservationRepository.findByRoomId(roomId);
    }

    public List<Reservation> getReservationsByEmployee(String employeeId) {
        return reservationRepository.findByUserId(employeeId);
    }
}

// === ARCHIVO: src/main/java/infrastructure/persistence/ReservationRepository.java ===
package infrastructure.persistence;

import domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByRoomId(String roomId);
    List<Reservation> findByUserId(String userId);
}

// === ARCHIVO: src/main/java/infrastructure/persistence/JpaReservationRepository.java ===
package infrastructure.persistence;

import domain.Reservation;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia de reservas. Delega en el repositorio Spring Data
 * ({@link ReservationRepository}), que pertenece a la capa de infraestructura.
 */
@Component
public class JpaReservationRepository {

    private final ReservationRepository springDataRepository;

    public JpaReservationRepository(ReservationRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    public Reservation save(Reservation reservation) {
        return springDataRepository.save(reservation);
    }

    public List<Reservation> findByRoomId(String roomId) {
        return springDataRepository.findByRoomId(roomId);
    }

    public List<Reservation> findByUserId(String userId) {
        return springDataRepository.findByUserId(userId);
    }

    public List<Reservation> findAll() {
        return springDataRepository.findAll();
    }

    public Optional<Reservation> findById(Long id) {
        return springDataRepository.findById(id);
    }

    public boolean existsById(Long id) {
        return springDataRepository.existsById(id);
    }

    public void deleteById(Long id) {
        springDataRepository.deleteById(id);
    }
}

// === ARCHIVO: src/main/java/infrastructure/web/ReservationController.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import application.ReservationService;
import domain.Reservation;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public ResponseEntity<List<Reservation>> getAll() {
      throw new UnsupportedOperationException("TODO(reto): getAll");
    }

    @GetMapping("/room/{roomId}")
    public ResponseEntity<List<Reservation>> getByRoom(@PathVariable String roomId) {
      throw new UnsupportedOperationException("TODO(reto): GetMapping");
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Reservation>> getByEmployee(@PathVariable String employeeId) {
      throw new UnsupportedOperationException("TODO(reto): GetMapping");
    }

    @PostMapping
    public ResponseEntity<Reservation> create(@RequestBody Reservation reservation) {
      throw new UnsupportedOperationException("TODO(reto): create");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> update(@PathVariable Long id, @RequestBody Reservation reservation) {
      throw new UnsupportedOperationException("TODO(reto): PutMapping");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
      throw new UnsupportedOperationException("TODO(reto): DeleteMapping");
    }
}

// === ARCHIVO: src/main/java/application.yml ===
spring:
  application:
    name: reto
  datasource:
    url: jdbc:h2:mem:reservationsdb
    driver-class-name: org.h2.Driver
    username: sa
    password: 
  h2:
    console:
      enabled: true
      path: /h2-console
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.H2Dialect
        format_sql: true

server:
  port: 8080

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: when_authorized

logging:
  level:
    root: INFO
    com.example: DEBUG
    org.springframework.web: DEBUG
    org.hibernate.SQL: DEBUG
    org.hibernate.type.descriptor.sql.BasicBinder: TRACE

// === ARCHIVO: src/main/java/Application.java ===
package com.example.reto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/*
 * Arquitectura en capas estándar:
 *   domain          -> entidades y excepciones de negocio (sin persistencia ni transporte)
 *   application     -> servicios de caso de uso que orquestan el dominio
 *   infrastructure  -> adaptadores: persistencia (JPA) y web (REST)
 *
 * Los componentes viven fuera del paquete de esta clase, así que declaramos
 * explícitamente los paquetes a escanear, las entidades JPA y los repositorios.
 */
@SpringBootApplication(scanBasePackages = {"domain", "application", "infrastructure"})
@EntityScan(basePackages = "domain")
@EnableJpaRepositories(basePackages = "infrastructure.persistence")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```
