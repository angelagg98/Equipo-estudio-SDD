# Arquitectura
- /backend: API REST en Spring Boot (Java 21), puerto 8080, rutas bajo /api
- /backend: datos guardados en MySQL; las tablas se crean con Flyway
- /frontend: app Angular con Angular Material, puerto 4200
- El frontend llama a http://localhost:8080/api (CORS habilitado) y envía el token JWT en cada petición
- /notifier-worker: Cloudflare Worker que envía los correos usando Brevo
- El backend avisa al Worker cuando hay que enviar un correo, usando una clave secreta compartida
- Una vez al día, el Worker le pregunta al backend qué tareas vencen mañana y envía los recordatorios
- En producción: backend, frontend y MySQL en Railway; el Worker en Cloudflare