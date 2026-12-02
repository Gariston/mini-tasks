# Declaración de uso de IA

- **Actividad:** DWES — Mini Spring Boot Tasks (Sesiones 1, 2 y 3)
- **Herramienta utilizada:** Antigravity (asistente de IA integrado en el entorno de desarrollo).
- **Alcance real del uso:**
  - Revisión técnica del proyecto frente a los requisitos de las sesiones 1, 2 y 3.
  - Generación del Maven Wrapper (`mvnw`, `mvnw.cmd`, `.mvn/`) para garantizar la ejecución reproducible de `.\mvnw.cmd test`.
  - Refactorización del modelo `Task` a `SimpleTask` con el campo `done` y actualización de `TaskService` y pruebas unitarias.
  - Implementación y ajuste de los endpoints V1 y V2 en `TaskController` y de los tests MVC en `TaskControllerTest` siguiendo el ciclo TDD (Rojo 1 -> Verde 1 -> Rojo 2 -> Verde 2 para `GET /v1/tasks/{id}`).
  - Redacción y actualización de `aprendizaje.md`, `autoria.md` y este documento.
- **Verificación:** Todas las pruebas (`SimpleTaskTest`, `TaskServiceTest` y `TaskControllerTest`) fueron ejecutadas y verificadas tras los cambios mediante `.\mvnw.cmd test`.
