# Bitácora de Aprendizaje — Mini Tasks (Sesiones 1, 2 y 3)

## Sesión 1: Proyecto Base, Maven Wrapper y Dominio
- **Setup:** Proyecto Spring Boot 3.3.4 (Java 17) con repositorio Git propio en `main` y Maven Wrapper (`mvnw`, `mvnw.cmd`, `.mvn/`) para ejecutar `.\mvnw.cmd test` de forma reproducible.
- **Test semilla (`SimpleTaskTest`):** `newTaskShouldNotBeDone` verifica que una nueva instancia de `SimpleTask` genera `id` no vacío, conserva `title` e inicializa `done = false`.

## Sesión 2: API V1 en memoria y Pruebas MVC
- Se implementó `CreateTaskDTO` y los endpoints V1 en `TaskController`:
  - `GET /v1/ping` -> `200 OK` con cuerpo `"pong"`.
  - `GET /v1/tasks` -> `200 OK` con la lista de `SimpleTask`.
  - `POST /v1/tasks` -> `201 Created` creando la tarea con `done = false`.
- Se añadieron pruebas MVC en `TaskControllerTest` (`pingV1ShouldReturnPong` y `createAndListTasksV1`) verificando listado y creación.

## Sesión 3: Contratos V2 con `ResponseEntity` y TDD de `GET /v1/tasks/{id}`
- **Endpoints V2:** Se añadieron `GET /v2/tasks`, `POST /v2/tasks` (devolviendo `201 Created` con cabecera `Location: /v2/tasks/{id}`) y `GET /v2/tasks/{id}` usando `ResponseEntity`, verificados en `shouldCreateListAndGetByIdV2WithLocation` y `shouldReturn404WithoutBodyWhenTaskDoesNotExistV2`.
- **Evidencia real de TDD para `GET /v1/tasks/{id}`:**
  1. **Rojo 1 (caso existente):** Se escribió `shouldCreateTaskAndGetByIdV1` (crea la tarea con `POST /v1/tasks` y la consulta en el mismo test con `GET /v1/tasks/{id}`). Al ejecutar `.\mvnw.cmd test`, falló con `Status expected:<200> but was:<404>` (`NoResourceFoundException: No static resource v1/tasks/{id}`) porque el endpoint aún no existía.
  2. **Verde 1:** Se añadió `@GetMapping("/v1/tasks/{id}")` devolviendo `taskService.getTaskById(id).orElse(null)`. El test del caso existente pasó a verde.
  3. **Rojo 2 (caso inexistente):** Se añadió `shouldReturn404WithoutBodyWhenTaskDoesNotExistV1` esperando `404` y cuerpo vacío. Al ejecutar `.\mvnw.cmd test`, falló con `Status expected:<404> but was:<200>`, porque devolver `null` en un método `@RestController` sin `ResponseEntity` produce `200 OK` vacío en lugar de `404 Not Found`.
  4. **Verde 2 (corrección):** Se cambió el retorno de `getTaskByIdV1` a `ResponseEntity<SimpleTask>` usando `.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build())`. Toda la suite pasó a verde.
- **Capa de servicio (`TaskService`):** `createStripsTitleEdges` en `TaskServiceTest` valida la limpieza de espacios exteriores con `String.strip()`.
