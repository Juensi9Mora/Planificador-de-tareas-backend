# Synapse — Planificador de tareas

Aplicación web para organizar pendientes diarios con nombre, quien realiza la tarea, descripción, fecha de entrega y estado (`pending`, `progress`, `done`), pendiente, progreso, hecho 
se aceptan ambos idiomas por La función normalizeStatus y getStatusLabel están pensadas para recibir "pending", "progress" o "done" desde el backend/JSON y traducirlos visualmente a 
"Pendiente", "En progreso" y "Completada" en la tarjeta.. 
El frontend está modularizado en JavaScript y se conecta a una API REST en Spring Boot con persistencia en MySQL, manteniendo además un respaldo en `localStorage` 
cuando no hay conexión con el backend.

## Estructura del proyecto

- **Backend (Spring Boot + Gradle + MySQL):** expone los endpoints del recurso de tareas bajo `/api/tasks` y gestiona la persistencia en `task_planner_db`.
- **Frontend:**
  - `index_2.html` y `styles_2.css`: estructura de la página, tablero de tareas, formulario y estilos visuales.
  - `js/validators.js`: formato de fecha actual (`getTodayString`), escape de texto (`escapeHTML`) y validación de campos del formulario.
  - `js/api.js`: centraliza las peticiones `fetch` (`GET`, `POST`, `PUT`, `DELETE`) hacia `http://localhost:8080/api/tasks` y el manejo de errores HTTP.
  - `js/taskManager.js`: administra el arreglo de tareas en memoria, sincroniza con la API y guarda respaldo en `localStorage` si falla la red.
  - `js/ui.js`: crea las tarjetas de tareas, actualiza contadores y barra de progreso y controla el estado vacío.
  - `js/app.js`: conecta eventos del formulario, acciones de completar/eliminar, restricción de fecha mínima en el calendario y visibilidad de secciones.

## Cómo ejecutarlo en local

### 1. Base de datos
Asegúrate de tener MySQL corriendo en `localhost:3306` y crea la base de datos configurada en `application.properties`:

```sql
CREATE DATABASE IF NOT EXISTS task_planner_db;
