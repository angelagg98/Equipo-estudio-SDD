# Plan 000
## Backend
- Crear /backend con Spring Initializr: Maven, Java 21, dependencia Spring Web.
- HealthController con ruta GET /api/health que responde { "status": "ok" }.
- Permitir CORS desde http://localhost:4200.
- Puerto 8080 (el de Spring Boot por defecto).
- Comandos: "./mvnw spring-boot:run" para arrancar y "./mvnw test" para las pruebas.
## Frontend
- Crear /frontend con ng new (standalone, sin SSR).
- Configurar HttpClient en app.config.ts.
- AppComponent llama a http://localhost:8080/api/health y muestra el resultado.
## Pruebas
- Backend: HealthControllerTest → GET /api/health devuelve 200 y { status: "ok" } (con MockMvc).
- Frontend: app.spec.ts → el componente muestra "Equipos de Estudio" (HttpClient simulado).