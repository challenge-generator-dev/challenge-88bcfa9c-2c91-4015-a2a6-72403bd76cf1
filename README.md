# Desarrollo de API REST para reservas de salas

El servicio REST debe permitir a los usuarios reservar salas de reuniones en una empresa. Los usuarios pueden ser empleados de la empresa y las salas tienen una capacidad máxima de 10 personas. El servicio debe validar que no se supere la capacidad máxima de la sala y que la sala no esté ya reservada para el mismo horario. En caso de error, el servicio debe retornar un mensaje descriptivo del problema.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | API REST de reservas de salas |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Definición de endpoints y modelo de datos

**Objetivo:** Definir los endpoints necesarios y el modelo de datos para las reservas de salas.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Crear la clase Reservation en el paquete de dominio con los campos requeridos
- Crear la interfaz ReservationController con anotaciones @RestController y los endpoints CRUD
- Asegurar que los endpoints sigan el estándar REST y el modelo incluya todos los campos obligatorios

**Entregable:** Archivo de modelo de dominio (Reservation.java) y archivo de contrato de API (ReservationController.java con anotaciones de endpoints)

<details>
<summary>Pistas de conocimiento</summary>

- Considera los diferentes verbos HTTP y su uso en cada endpoint.
- Piensa en las relaciones entre las entidades y cómo se pueden modelar.

</details>

### Fase 2: Implementación de la lógica de negocio

**Objetivo:** Implementar la lógica de negocio para las reservas de salas, incluyendo validaciones y manejo de errores.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementar la lógica para crear, leer, actualizar y eliminar reservas de salas.
- Agregar validaciones para asegurar que no se supere la capacidad máxima de la sala y que la sala no esté ya reservada para el mismo horario.
- Manejar errores y retornar mensajes descriptivos en caso de problemas.

**Entregable:** Código fuente que implementa la lógica de negocio para las reservas de salas, incluyendo validaciones y manejo de errores.

<details>
<summary>Pistas de conocimiento</summary>

- Usa excepciones para manejar errores y retornar mensajes descriptivos.
- Considera el uso de patrones de diseño para organizar la lógica de negocio.

</details>

### Fase 3: Pruebas unitarias

**Objetivo:** Escribir pruebas unitarias para la lógica de negocio implementada.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Escribir pruebas unitarias para cada endpoint y cada operación CRUD.
- Asegurar que las pruebas cubren casos felices y casos borde, incluyendo validaciones y manejo de errores.

**Entregable:** Código fuente que incluye pruebas unitarias para la lógica de negocio implementada.

<details>
<summary>Pistas de conocimiento</summary>

- Usa un framework de pruebas como JUnit para escribir las pruebas unitarias.
- Considera el uso de mocks para simular dependencias externas.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un servicio REST y cuáles son sus características principales?
- **paraQueSirve**: ¿Para qué sirve un servicio REST en el contexto de las reservas de salas?
- **comoSeUsa**: ¿Cómo se usa un servicio REST para realizar reservas de salas?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar un servicio REST para reservas de salas y cómo se pueden evitar?

## Criterios de Evaluacion

- Definición correcta de endpoints y modelo de datos para las reservas de salas.
- Implementación de la lógica de negocio con validaciones y manejo de errores.
- Escrituras de pruebas unitarias que cubren casos felices y casos borde.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Definición de endpoints y modelo de datos | Modelado de dominio | — | El modelo de datos Reservation incluye los campos id, roomId, startTime, endTime y userId; Los endpoints definidos en ReservationController siguen el estándar REST para operaciones CRUD | — | — |
| f1 — Definición de endpoints y modelo de datos | Definición de contratos REST | `src/main/java/infrastructure/web/ReservationController.java:ReservationController` | El modelo de datos Reservation incluye los campos id, roomId, startTime, endTime y userId; Los endpoints definidos en ReservationController siguen el estándar REST para operaciones CRUD | — | — |
| f2 — Implementación de la lógica de negocio | Validación de reglas de negocio | — | La lógica de negocio valida que la sala esté disponible en el horario solicitado; La lógica de negocio maneja errores como conflictos de horario o salas inexistentes | — | — |
| f3 — Pruebas unitarias | Pruebas unitarias con aislamiento | — | Las pruebas unitarias cubren casos de éxito y error para la lógica de reserva; Las pruebas aíslan correctamente las dependencias usando puertos | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| El modelo de datos debe incluir al menos los campos id, roomId, startTime, endTime y userId | chequeo estatico (code): exige `id`, `roomId`, `startTime`, `endTime`, `userId` | Verificada |
| Los endpoints deben seguir el estándar REST para operaciones CRUD | chequeo estatico (code): exige `GET`, `POST`, `PUT`, `DELETE` | Verificada |

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
