# Plan 001
## Base de datos
- MySQL instalado en el computador, con una base de datos llamada equipos_estudio.
- Dependencias nuevas en el backend: Spring Data JPA, MySQL Driver, Flyway (flyway-core y flyway-mysql) y Validation.
- Migración V1__crear_usuarios.sql: tabla usuarios (id, nombre, correo único, contraseña cifrada, fecha de creación).
- spring.jpa.hibernate.ddl-auto=validate (Hibernate solo revisa las tablas, no las cambia).
- Conexión por variables de entorno DB_URL, DB_USER y DB_PASSWORD, leídas desde el archivo backend/.env, que no se sube a git.
## Backend
- Spring Security con JWT. Contraseñas cifradas con BCrypt.
- POST /api/auth/registro: crea el usuario; valida que el correo no exista y que la contraseña tenga al menos 8 caracteres.
- POST /api/auth/login: revisa correo y contraseña y devuelve un token JWT que dura 24 horas.
- GET /api/usuarios/yo: devuelve el nombre del usuario que inició sesión (necesita el token).
- /api/health sigue siendo público.
- La clave para firmar el JWT viene de la variable JWT_SECRET.
- Errores con formato uniforme: { "error": "mensaje" }.
## Frontend
- Instalar Angular Material.
- Pantallas: /registro, /login e /inicio ("Hola, [nombre]" y botón "Cerrar sesión").
- Al iniciar sesión, el token se guarda en el navegador (localStorage); al cerrar sesión se borra.
- Interceptor: agrega el token a cada petición al backend.
- Guard: no deja entrar a /inicio sin sesión y redirige a /login.
## Pruebas
- Backend: registro correcto, correo repetido, contraseña corta, login correcto, login incorrecto, /api/usuarios/yo sin token devuelve 401, la contraseña se guarda cifrada y el token vence a las 24 horas.
- Frontend: el guard redirige a /login sin token y la pantalla de inicio muestra el nombre.
- Las pruebas usan una base de datos aparte llamada equipos_estudio_test.